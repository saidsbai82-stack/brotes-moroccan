package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.audio.NarrationState
import com.example.audio.VoiceAudioEngine
import com.example.data.curriculum.ArabicReadingAndStoriesData
import com.example.data.curriculum.EnglishCurriculumData
import com.example.data.curriculum.FrenchCurriculumData
import com.example.data.curriculum.PrintablesCatalog
import com.example.data.curriculum.SpanishCurriculumData
import com.example.data.local.ActivityLogEntity
import com.example.data.local.AssignmentEntity
import com.example.data.local.BrotesDatabase
import com.example.data.local.BrotesRepository
import com.example.data.local.ChildProfileEntity
import com.example.data.local.CustomContentEntity
import com.example.data.local.PreferencesManager
import com.example.data.local.ProgressRecordEntity
import com.example.data.local.SyncState
import com.example.data.local.WritingProgressEntity
import com.example.data.model.ChildLevel
import com.example.data.model.ComprehensionQuestion
import com.example.data.model.DifficultyLevel
import com.example.data.model.LanguageVocabItem
import com.example.data.model.PrintableCategory
import com.example.data.model.PrintableRow
import com.example.data.model.PrintableWorksheet
import com.example.data.model.QuestionType
import com.example.data.model.ReadingText
import com.example.data.model.Story
import com.example.data.model.StoryPage
import com.example.data.model.StoryTheme
import com.example.data.model.VocabCategory
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.example.data.content.ContentPack

@OptIn(ExperimentalCoroutinesApi::class)
class BrotesViewModel(application: Application) : AndroidViewModel(application) {

    private val database = BrotesDatabase.getInstance(application)
    private val prefs = PreferencesManager(application)
    private val repository = BrotesRepository(database.brotesDao(), prefs)
    val audioEngine = VoiceAudioEngine(application)

    private val _readyProfileId = MutableStateFlow(-1L)

    val profiles: StateFlow<List<ChildProfileEntity>> = repository.profiles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activeProfileId: StateFlow<Long> = combine(
        repository.activeProfileId,
        _readyProfileId
    ) { prefId, readyId ->
        if (prefId > 0L) prefId else readyId
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), -1L)

    val activeProfile: StateFlow<ChildProfileEntity?> = combine(
        profiles,
        activeProfileId
    ) { list, id ->
        list.find { it.id == id } ?: list.firstOrNull()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val progressRecords: StateFlow<List<ProgressRecordEntity>> = activeProfile
        .flatMapLatest { profile ->
            if (profile == null) flowOf(emptyList())
            else repository.observeProgress(profile.id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activityLogs: StateFlow<List<ActivityLogEntity>> = activeProfile
        .flatMapLatest { profile ->
            if (profile == null) flowOf(emptyList())
            else repository.observeActivityLogs(profile.id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val assignments: StateFlow<List<AssignmentEntity>> = activeProfile
        .flatMapLatest { profile ->
            if (profile == null) flowOf(emptyList())
            else repository.observeAssignments(profile.id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val writingProgress: StateFlow<List<WritingProgressEntity>> = activeProfile
        .flatMapLatest { profile ->
            if (profile == null) flowOf(emptyList())
            else repository.observeWritingProgress(profile.id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val customContent: StateFlow<List<CustomContentEntity>> = repository.customContent
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val soundEffectsEnabled: StateFlow<Boolean> = repository.soundEffectsEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    val autoNarrationEnabled: StateFlow<Boolean> = repository.autoNarrationEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val cloudSyncEnabled: StateFlow<Boolean> = repository.cloudSyncEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    private val _syncState = MutableStateFlow(SyncState.LOCAL_ONLY)
    val syncState: StateFlow<SyncState> = _syncState.asStateFlow()

    val narrationState: StateFlow<NarrationState> = audioEngine.narrationState

    val masteredArabicLetterIds: StateFlow<Set<String>> = progressRecords
        .map { list ->
            list.filter { it.sectionId == "arabic_letters" && it.mastered }
                .map { it.itemId }
                .toSet()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    init {
        viewModelScope.launch {
            _readyProfileId.value = repository.ensureDefaultProfile()
        }
        viewModelScope.launch {
            soundEffectsEnabled.collect { enabled ->
                audioEngine.soundEffectsEnabled = enabled
            }
        }
    }

    fun getAllReadingTexts(languageCode: String): List<ReadingText> {
        val base = when (languageCode) {
            "ar" -> ArabicReadingAndStoriesData.readingTexts
            "fr" -> FrenchCurriculumData.readingTexts
            "es" -> SpanishCurriculumData.readingTexts
            "en" -> EnglishCurriculumData.readingTexts
            else -> emptyList()
        }
        val custom = customContent.value
            .filter { it.contentType == "reading" && it.languageCode == languageCode }
            .map { item ->
                val sentences = item.primaryText
                    .split(Regex("(?<=[.!?؟])\\s+"))
                    .map { it.trim() }
                    .filter { it.isNotEmpty() }
                    .ifEmpty { listOf(item.primaryText) }
                val diff = runCatching { DifficultyLevel.valueOf(item.difficulty) }.getOrDefault(DifficultyLevel.EASY)
                ReadingText(
                    id = "custom_read_${item.id}",
                    languageCode = item.languageCode,
                    level = diff,
                    levelLabel = "مُخَصَّصٌ · ${diff.label}",
                    title = item.title,
                    themeEmoji = "📝",
                    sentences = sentences,
                    vocabularyNotes = if (item.secondaryText.isNotBlank()) listOf(item.title to item.secondaryText) else emptyList(),
                    questions = listOf(
                        ComprehensionQuestion(
                            id = "cq_${item.id}",
                            type = QuestionType.TRUE_FALSE,
                            prompt = "هَلْ قَرَأْتَ «${item.title}» وَفَهِمْتَهُ؟",
                            options = listOf("نَعَمْ", "لَا"),
                            correctIndex = 0,
                            explanation = item.secondaryText.ifBlank { "قِرَاءَةٌ رَائِعَةٌ!" }
                        )
                    ),
                    isCustom = true
                )
            }
        return custom + base
    }

    fun getAllStories(languageCode: String? = null): List<Story> {
        val base = buildList {
            if (languageCode == null || languageCode == "ar") {
                addAll(ArabicReadingAndStoriesData.stories)
                addAll(ContentPack.get(getApplication<Application>()).stories)
            }
            if (languageCode == null || languageCode == "fr") addAll(FrenchCurriculumData.stories)
            if (languageCode == null || languageCode == "es") addAll(SpanishCurriculumData.stories)
            if (languageCode == null || languageCode == "en") addAll(EnglishCurriculumData.stories)
        }
        val custom = customContent.value
            .filter { it.contentType == "story" && (languageCode == null || it.languageCode == languageCode) }
            .map { item ->
                val pageChunks = item.primaryText.split("\n").filter { it.isNotBlank() }.ifEmpty { listOf(item.primaryText) }
                Story(
                    id = "custom_story_${item.id}",
                    languageCode = item.languageCode,
                    theme = StoryTheme.GOOD_MANNERS,
                    lengthLabel = "قِصَّةٌ مُخَصَّصَةٌ",
                    title = item.title,
                    coverEmoji = "📖",
                    pages = pageChunks.mapIndexed { idx, txt -> StoryPage(idx + 1, "✨", txt) },
                    moral = item.secondaryText.ifBlank { "كُلُّ قِصَّةٍ تُعَلِّمُنَا دَرْساً جَمِيلاً." },
                    questions = emptyList(),
                    isCustom = true
                )
            }
        return custom + base
    }

    fun getAllVocabulary(languageCode: String): List<LanguageVocabItem> {
        val base = when (languageCode) {
            "fr" -> FrenchCurriculumData.vocabulary
            "es" -> SpanishCurriculumData.vocabulary
            "en" -> EnglishCurriculumData.vocabulary
            else -> emptyList()
        }
        val custom = customContent.value
            .filter { it.contentType == "vocab" && it.languageCode == languageCode }
            .map { item ->
                LanguageVocabItem(
                    id = "custom_vocab_${item.id}",
                    languageCode = item.languageCode,
                    category = VocabCategory.EVERYDAY,
                    word = item.title,
                    translation = item.primaryText,
                    exampleSentence = item.secondaryText.ifBlank { item.title },
                    emoji = item.extraText.ifBlank { "🌟" },
                    isCustom = true
                )
            }
        return custom + base
    }

    fun getAllWorksheets(): List<PrintableWorksheet> {
        val custom = customContent.value
            .filter { it.contentType == "worksheet" }
            .map { item ->
                PrintableWorksheet(
                    id = "custom_ws_${item.id}",
                    title = item.title,
                    subtitle = item.secondaryText.ifBlank { "وَرَقَةُ عَمَلٍ مِنْ إِعْدَادِ الْوَالِدَيْنِ أَوِ الْمُعَلِّمِ" },
                    languageCode = item.languageCode,
                    category = PrintableCategory.MATCHING,
                    difficulty = runCatching { DifficultyLevel.valueOf(item.difficulty) }.getOrDefault(DifficultyLevel.EASY),
                    isRtl = item.languageCode == "ar",
                    headerText = "بَرَاعِم — ${item.title}",
                    instructions = item.secondaryText.ifBlank { "أَجِبْ عَنْ كُلِّ بَنْدٍ بِعِنَايَةٍ." },
                    rows = item.primaryText.split("\n").filter { it.isNotBlank() }.map { PrintableRow(it) },
                    isCustom = true
                )
            }
        return custom + PrintablesCatalog.defaultWorksheets
    }

    fun recordOutcome(
        sectionId: String,
        itemId: String,
        activityTitle: String,
        isCorrect: Boolean,
        score: Int = if (isCorrect) 1 else 0,
        maxScore: Int = 1,
        starsEarned: Int = if (isCorrect) 1 else 0,
        markMastered: Boolean = false,
        durationSeconds: Int = 15,
        logActivity: Boolean = true
    ) {
        val pid = activeProfile.value?.id ?: return
        viewModelScope.launch {
            repository.recordExerciseOutcome(
                profileId = pid,
                sectionId = sectionId,
                itemId = itemId,
                activityTitle = activityTitle,
                isCorrect = isCorrect,
                score = score,
                maxScore = maxScore,
                starsEarned = starsEarned,
                markMastered = markMastered,
                durationSeconds = durationSeconds,
                logActivity = logActivity
            )
        }
    }

    fun recordWritingAttempt(
        scriptType: String,
        charKey: String,
        formKey: String,
        accuracyPercent: Int,
        onResult: (Int) -> Unit = {}
    ) {
        val pid = activeProfile.value?.id ?: return
        viewModelScope.launch {
            val stars = repository.recordWritingAttempt(pid, scriptType, charKey, formKey, accuracyPercent)
            onResult(stars)
        }
    }

    fun addSessionTime(seconds: Long) {
        val pid = activeProfile.value?.id ?: return
        viewModelScope.launch {
            repository.addSessionTime(pid, seconds)
        }
    }

    fun createProfile(name: String, avatarEmoji: String, level: ChildLevel) {
        viewModelScope.launch {
            repository.createProfile(name, avatarEmoji, level)
        }
    }

    fun switchProfile(profileId: Long) {
        viewModelScope.launch {
            repository.switchProfile(profileId)
        }
    }

    fun updateChildLevel(profileId: Long, level: ChildLevel) {
        viewModelScope.launch {
            repository.updateChildLevel(profileId, level)
        }
    }

    fun deleteProfile(profileId: Long) {
        viewModelScope.launch {
            repository.deleteProfile(profileId)
        }
    }

    fun createAssignment(profileId: Long, sectionId: String, targetId: String, title: String, note: String) {
        viewModelScope.launch {
            repository.createAssignment(profileId, sectionId, targetId, title, note)
        }
    }

    fun toggleAssignmentCompleted(id: Long, completed: Boolean) {
        viewModelScope.launch {
            repository.toggleAssignmentCompleted(id, completed)
        }
    }

    fun deleteAssignment(id: Long) {
        viewModelScope.launch {
            repository.deleteAssignment(id)
        }
    }

    fun addCustomContent(
        contentType: String,
        languageCode: String,
        title: String,
        primaryText: String,
        secondaryText: String,
        extraText: String = "",
        difficulty: String = "EASY"
    ) {
        viewModelScope.launch {
            repository.addCustomContent(contentType, languageCode, title, primaryText, secondaryText, extraText, difficulty)
        }
    }

    fun deleteCustomContent(id: Long) {
        viewModelScope.launch {
            repository.deleteCustomContent(id)
        }
    }

    fun setSoundEffectsEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setSoundEffectsEnabled(enabled) }
    }

    fun setAutoNarrationEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setAutoNarrationEnabled(enabled) }
    }

    fun setCloudSyncEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.setCloudSyncEnabled(enabled)
            if (enabled) {
                val pid = activeProfile.value?.id ?: return@launch
                _syncState.value = repository.triggerSyncCheck(pid)
            } else {
                _syncState.value = SyncState.LOCAL_ONLY
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioEngine.shutdown()
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            return BrotesViewModel(application) as T
        }
    }
}
