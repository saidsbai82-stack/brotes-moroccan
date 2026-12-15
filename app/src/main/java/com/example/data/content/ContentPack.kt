package com.example.data.content

import android.content.Context
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import com.example.data.model.ComprehensionQuestion
import com.example.data.model.QuestionType
import com.example.data.model.Story
import com.example.data.model.StoryPage
import com.example.data.model.StoryTheme
import org.json.JSONArray
import org.json.JSONObject

/**
 * Read-only content shipped in `assets/content/` (imported from the 9iraaty app by
 * `tools/import_9iraaty.py`): recorded Arabic voice, vocabulary pictures and illustrated stories.
 *
 * Audio is looked up by the exact Arabic text (same rule the original app used), so any screen that
 * speaks a string present in `sounds/manifest.json` automatically plays the recorded voice and falls
 * back to Android TTS otherwise.
 */
class ContentPack private constructor(context: Context) {

    private val assets = context.applicationContext.assets

    /** normalised Arabic text -> asset path of the mp3 */
    private val soundIndex: Map<String, String> = runCatching {
        val json = JSONObject(readText("content/sounds/manifest.json"))
        buildMap { json.keys().forEach { k -> put(normalize(k), "content/sounds/${json.getString(k)}") } }
    }.getOrDefault(emptyMap())

    /** plain (no diacritics) word -> asset path of its picture */
    private val wordPictures: Map<String, String> = runCatching {
        (assets.list("content/pictures/words") ?: emptyArray())
            .associate { it.substringBeforeLast('.') to "content/pictures/words/$it" }
    }.getOrDefault(emptyMap())

    private val bitmapCache = object : LruCache<String, ImageBitmap>(48) {}

    /** Stories imported from 9iraaty, already mapped to the app's [Story] model. */
    val stories: List<Story> by lazy { runCatching { parseStories() }.getOrDefault(emptyList()) }

    private val frames: Map<String, List<List<String>>> by lazy {
        runCatching { parseFrames() }.getOrDefault(emptyMap())
    }
    private val covers: Map<String, String> by lazy {
        runCatching { parseCovers() }.getOrDefault(emptyMap())
    }

    fun audioAssetPath(text: String): String? = soundIndex[normalize(text)]

    fun hasRecordedAudio(text: String): Boolean = audioAssetPath(text) != null

    fun wordImagePath(arabicWord: String): String? = wordPictures[stripDiacritics(arabicWord)]

    fun storyCoverPath(storyId: String): String? = covers[storyId]

    /** Illustration frames of one page (1-based page number); empty when the story has none. */
    fun storyFrames(storyId: String, pageNumber: Int): List<String> =
        frames[storyId]?.getOrNull(pageNumber - 1).orEmpty()

    fun cachedBitmap(path: String): ImageBitmap? = bitmapCache.get(path)

    /** Decodes an image from assets (blocking: call from a background dispatcher). */
    fun loadBitmap(path: String): ImageBitmap? {
        bitmapCache.get(path)?.let { return it }
        return runCatching {
            assets.open(path).use { BitmapFactory.decodeStream(it)?.asImageBitmap() }
        }.getOrNull()?.also { bitmapCache.put(path, it) }
    }

    // ---- parsing -------------------------------------------------------------------------------

    private fun readText(path: String): String =
        assets.open(path).bufferedReader(Charsets.UTF_8).use { it.readText() }

    private fun parseStories(): List<Story> {
        val arr = JSONArray(readText("content/stories.json"))
        return (0 until arr.length()).map { i ->
            val s = arr.getJSONObject(i)
            val pages = s.getJSONArray("pages")
            Story(
                id = s.getString("id"),
                languageCode = "ar",
                theme = StoryTheme.valueOf(s.getString("theme")),
                lengthLabel = s.getString("lengthLabel"),
                title = s.getString("title"),
                coverEmoji = s.getString("cover"),
                pages = (0 until pages.length()).map { p ->
                    val page = pages.getJSONObject(p)
                    StoryPage(p + 1, page.getString("scene"), page.getString("text"))
                },
                moral = s.getString("moral"),
                questions = parseQuestions(s.getJSONArray("questions"))
            )
        }
    }

    private fun parseQuestions(arr: JSONArray): List<ComprehensionQuestion> =
        (0 until arr.length()).map { i ->
            val q = arr.getJSONObject(i)
            val opts = q.getJSONArray("options")
            ComprehensionQuestion(
                id = q.getString("id"),
                type = QuestionType.valueOf(q.getString("type")),
                prompt = q.getString("prompt"),
                options = (0 until opts.length()).map { opts.getString(it) },
                correctIndex = q.getInt("correctIndex"),
                explanation = q.getString("explanation")
            )
        }

    private fun parseFrames(): Map<String, List<List<String>>> {
        val arr = JSONArray(readText("content/stories.json"))
        return buildMap {
            for (i in 0 until arr.length()) {
                val s = arr.getJSONObject(i)
                val pages = s.getJSONArray("pages")
                put(s.getString("id"), (0 until pages.length()).map { p ->
                    val fr = pages.getJSONObject(p).getJSONArray("frames")
                    (0 until fr.length()).map { "content/" + fr.getString(it) }
                })
            }
        }
    }

    private fun parseCovers(): Map<String, String> {
        val arr = JSONArray(readText("content/stories.json"))
        return buildMap {
            for (i in 0 until arr.length()) {
                val s = arr.getJSONObject(i)
                put(s.getString("id"), "content/" + s.getString("coverImage"))
            }
        }
    }

    companion object {
        @Volatile private var instance: ContentPack? = null

        fun get(context: Context): ContentPack =
            instance ?: synchronized(this) {
                instance ?: ContentPack(context.applicationContext).also { instance = it }
            }

        private val edgePunctuation = Regex("^[«\"(]+|[.!؟?،,:»\")]+$")
        private val diacritics = Regex("[\u064B-\u065F\u0670]")

        /** Same normalisation the original app used for its audio manifest keys. */
        fun normalize(text: String): String =
            text.replace(Regex("\\s+"), " ").trim().replace(edgePunctuation, "")

        fun stripDiacritics(text: String): String = text.replace(diacritics, "")
    }
}
