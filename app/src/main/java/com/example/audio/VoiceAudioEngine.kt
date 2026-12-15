package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import com.example.data.content.ContentPack
import kotlin.coroutines.resume
import java.util.Locale
import kotlin.math.PI
import kotlin.math.sin

data class NarrationState(
    val isSpeaking: Boolean = false,
    val activeTag: String = "",
    val activeSentenceIndex: Int = -1
)

/**
 * Modular offline-first audio manager.
 * Supports:
 * 1) Recorded human voice assets via recordedAudioResolver (drop-in replacement for TTS).
 * 2) Multi-language Android TextToSpeech (ar, fr, es, en) with child-friendly speech rate.
 * 3) Timed sentence-by-sentence narration with live sentence highlighting.
 * 4) Synthesized gentle PCM sound effects (no external audio assets required).
 */
class VoiceAudioEngine(context: Context) {

    private val appContext = context.applicationContext
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var mediaPlayer: MediaPlayer? = null
    private var narrationJob: Job? = null

    /** Recorded Arabic voice + pictures shipped in assets/content (see ContentPack). */
    private val contentPack by lazy { ContentPack.get(appContext) }

    @Volatile
    var soundEffectsEnabled: Boolean = true

    /**
     * Registry mapping semantic audio keys (e.g. "ar_letter_alif") to raw resource IDs.
     * Recorded human voice MP3/OGG/WAV files added to res/raw can be registered here
     * without changing any UI code.
     */
    private val recordedRawAssets = mutableMapOf<String, Int>()

    private val _narrationState = MutableStateFlow(NarrationState())
    val narrationState: StateFlow<NarrationState> = _narrationState.asStateFlow()

    init {
        tts = TextToSpeech(appContext) { status ->
            ttsReady = (status == TextToSpeech.SUCCESS)
            if (ttsReady) {
                tts?.setSpeechRate(0.82f)
                tts?.setPitch(1.06f)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        if (utteranceId?.startsWith("single_") == true) {
                            _narrationState.value = NarrationState()
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _narrationState.value = NarrationState()
                    }
                })
            }
        }
    }

    fun registerRecordedAsset(audioKey: String, rawResId: Int) {
        recordedRawAssets[audioKey] = rawResId
    }

    fun speak(
        text: String,
        languageCode: String = "ar",
        audioKey: String? = null,
        tag: String = ""
    ) {
        stopNarration()

        // 1. Prefer recorded human voice if registered for audioKey
        val recordedRes = audioKey?.let { recordedRawAssets[it] }
        if (recordedRes != null) {
            playRawResource(recordedRes, tag)
            return
        }

        // 1b. Prefer the bundled recorded voice when the exact text exists in assets/content/sounds
        contentPack.audioAssetPath(text)?.let { path ->
            if (playAsset(path, tag)) return
        }

        // 2. Fallback to Android TextToSpeech with appropriate locale
        if (ttsReady && text.isNotBlank()) {
            val locale = localeFor(languageCode)
            tts?.language = locale
            _narrationState.value = NarrationState(
                isSpeaking = true,
                activeTag = tag,
                activeSentenceIndex = 0
            )
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "single_${System.currentTimeMillis()}")
            // Safety reset in case TTS engine on minimal emulator finishes silently
            narrationJob = scope.launch {
                val estimatedMs = (text.length * 85L).coerceIn(1200L, 6500L)
                delay(estimatedMs)
                if (_narrationState.value.activeTag == tag) {
                    _narrationState.value = NarrationState()
                }
            }
        } else {
            // Brief visual pulse fallback when TTS engine isn't installed on device
            _narrationState.value = NarrationState(isSpeaking = true, activeTag = tag, activeSentenceIndex = 0)
            narrationJob = scope.launch {
                delay(1200L)
                _narrationState.value = NarrationState()
            }
        }
    }

    fun narrateSentences(
        sentences: List<String>,
        languageCode: String,
        tag: String,
        startIndex: Int = 0,
        onComplete: () -> Unit = {}
    ) {
        stopNarration()
        if (sentences.isEmpty()) return

        narrationJob = scope.launch {
            val locale = localeFor(languageCode)
            if (ttsReady) {
                tts?.language = locale
            }
            for (idx in startIndex until sentences.size) {
                val sentence = sentences[idx]
                _narrationState.value = NarrationState(
                    isSpeaking = true,
                    activeTag = tag,
                    activeSentenceIndex = idx
                )
                val recorded = contentPack.audioAssetPath(sentence)
                if (recorded != null && playAssetAndAwait(recorded, tag, idx)) continue
                if (ttsReady && sentence.isNotBlank()) {
                    tts?.speak(sentence, TextToSpeech.QUEUE_FLUSH, null, "sent_${tag}_$idx")
                }
                val durationMs = (sentence.length * 95L).coerceIn(1900L, 7500L)
                delay(durationMs)
            }
            _narrationState.value = NarrationState()
            onComplete()
        }
    }

    fun stopNarration() {
        narrationJob?.cancel()
        narrationJob = null
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
        } catch (_: Exception) {
        }
        mediaPlayer = null
        _narrationState.value = NarrationState()
    }

    /** Plays one recorded mp3 from assets without blocking. Returns false if it cannot be played. */
    private fun playAsset(path: String, tag: String): Boolean {
        var player: MediaPlayer? = null
        return try {
            mediaPlayer?.release()
            val afd = appContext.assets.openFd(path)
            player = MediaPlayer().apply {
                setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()
                setOnCompletionListener {
                    _narrationState.value = NarrationState()
                    it.release()
                }
                prepare()
            }
            mediaPlayer = player
            _narrationState.value = NarrationState(isSpeaking = true, activeTag = tag, activeSentenceIndex = 0)
            player.start()
            true
        } catch (_: Exception) {
            runCatching { player?.release() }
            mediaPlayer = null
            false
        }
    }

    /** Plays one recorded mp3 and suspends until it ends. Returns false if it cannot be played. */
    private suspend fun playAssetAndAwait(path: String, tag: String, sentenceIndex: Int): Boolean =
        suspendCancellableCoroutine { cont ->
            val mp = MediaPlayer()
            try {
                mediaPlayer?.release()
                val afd = appContext.assets.openFd(path)
                mp.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()
                mp.setOnCompletionListener {
                    runCatching { it.release() }
                    if (mediaPlayer === it) mediaPlayer = null
                    if (cont.isActive) cont.resume(true)
                }
                mp.setOnErrorListener { _, _, _ -> if (cont.isActive) cont.resume(false); true }
                mp.prepare()
                mediaPlayer = mp
                cont.invokeOnCancellation { runCatching { mp.release() } }
                _narrationState.value = NarrationState(isSpeaking = true, activeTag = tag, activeSentenceIndex = sentenceIndex)
                mp.start()
            } catch (_: Exception) {
                runCatching { mp.release() }
                if (cont.isActive) cont.resume(false)
            }
        }

    private fun playRawResource(rawResId: Int, tag: String) {
        try {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer.create(appContext, rawResId)?.apply {
                _narrationState.value = NarrationState(isSpeaking = true, activeTag = tag, activeSentenceIndex = 0)
                setOnCompletionListener {
                    _narrationState.value = NarrationState()
                    it.release()
                }
                start()
            }
        } catch (_: Exception) {
            _narrationState.value = NarrationState()
        }
    }

    private fun localeFor(code: String): Locale = when (code.lowercase()) {
        "ar" -> Locale("ar", "SA")
        "fr" -> Locale.FRENCH
        "es" -> Locale("es", "ES")
        "en" -> Locale.US
        else -> Locale.US
    }

    fun playSuccessChime() {
        if (!soundEffectsEnabled) return
        playNotes(listOf(523.25 to 90, 659.25 to 90, 783.99 to 150))
    }

    fun playStarFanfare() {
        if (!soundEffectsEnabled) return
        playNotes(listOf(523.25 to 80, 659.25 to 80, 783.99 to 80, 1046.50 to 200))
    }

    fun playTryAgainTone() {
        if (!soundEffectsEnabled) return
        playNotes(listOf(330.0 to 110, 261.63 to 160))
    }

    fun playTapPop() {
        if (!soundEffectsEnabled) return
        playNotes(listOf(620.0 to 40))
    }

    private fun playNotes(notes: List<Pair<Double, Int>>) {
        scope.launch(Dispatchers.IO) {
            try {
                val sampleRate = 22050
                val totalSamples = notes.sumOf { (sampleRate * it.second) / 1000 }
                val pcm = ShortArray(totalSamples)
                var offset = 0
                for ((freq, durationMs) in notes) {
                    val count = (sampleRate * durationMs) / 1000
                    for (i in 0 until count) {
                        val t = i.toDouble() / sampleRate
                        val envelope = when {
                            i < count / 10 -> i.toDouble() / (count / 10.0)
                            i > count * 7 / 10 -> (count - i).toDouble() / (count * 3.0 / 10.0)
                            else -> 1.0
                        }.coerceIn(0.0, 1.0)
                        val sample = sin(2.0 * PI * freq * t) * envelope * 0.25
                        pcm[offset + i] = (sample * Short.MAX_VALUE).toInt().toShort()
                    }
                    offset += count
                }
                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(pcm.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()
                track.write(pcm, 0, pcm.size)
                track.play()
                delay(notes.sumOf { it.second.toLong() } + 80L)
                track.release()
            } catch (_: Exception) {
            }
        }
    }

    fun shutdown() {
        stopNarration()
        try {
            tts?.shutdown()
        } catch (_: Exception) {
        }
    }
}
