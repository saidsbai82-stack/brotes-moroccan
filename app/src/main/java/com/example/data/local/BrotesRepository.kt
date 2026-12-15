package com.example.data.local

import com.example.data.model.ChildLevel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

enum class SyncState {
    LOCAL_ONLY,
    READY_FOR_CLOUD,
    SYNCED
}

/**
 * Clean synchronization abstraction so secure cloud sync can be enabled later
 * while operating 100% offline locally by default.
 */
interface CloudSyncAdapter {
    suspend fun pushPendingProgress(profileId: Long): SyncState
}

class LocalOnlySyncAdapter : CloudSyncAdapter {
    override suspend fun pushPendingProgress(profileId: Long): SyncState = SyncState.LOCAL_ONLY
}

class BrotesRepository(
    private val dao: BrotesDao,
    private val prefs: PreferencesManager,
    private val syncAdapter: CloudSyncAdapter = LocalOnlySyncAdapter()
) {
    val profiles: Flow<List<ChildProfileEntity>> = dao.observeProfiles()
    val activeProfileId: Flow<Long> = prefs.activeProfileId
    val soundEffectsEnabled: Flow<Boolean> = prefs.soundEffectsEnabled
    val autoNarrationEnabled: Flow<Boolean> = prefs.autoNarrationEnabled
    val cloudSyncEnabled: Flow<Boolean> = prefs.cloudSyncEnabled
    val customContent: Flow<List<CustomContentEntity>> = dao.observeCustomContent()

    suspend fun ensureDefaultProfile(): Long {
        val currentProfiles = dao.observeProfiles().first()
        val storedId = prefs.activeProfileId.first()
        if (currentProfiles.isNotEmpty()) {
            val match = currentProfiles.find { it.id == storedId }
            if (match != null) return match.id
            val firstId = currentProfiles.first().id
            prefs.setActiveProfileId(firstId)
            return firstId
        }
        val defaultId = dao.insertProfile(
            ChildProfileEntity(
                name = "نور",
                avatarEmoji = "🌱",
                level = ChildLevel.SEEDLING.name,
                totalStars = 0,
                totalLearningSeconds = 0L
            )
        )
        prefs.setActiveProfileId(defaultId)
        return defaultId
    }

    fun observeProgress(profileId: Long): Flow<List<ProgressRecordEntity>> =
        dao.observeProgressForProfile(profileId)

    fun observeActivityLogs(profileId: Long): Flow<List<ActivityLogEntity>> =
        dao.observeActivityLogs(profileId)

    fun observeAssignments(profileId: Long): Flow<List<AssignmentEntity>> =
        dao.observeAssignments(profileId)

    fun observeWritingProgress(profileId: Long): Flow<List<WritingProgressEntity>> =
        dao.observeWritingProgress(profileId)

    suspend fun createProfile(name: String, avatarEmoji: String, level: ChildLevel): Long {
        val cleanName = name.trim().ifEmpty { "مُسْتَكْشِفٌ" }
        val id = dao.insertProfile(
            ChildProfileEntity(
                name = cleanName,
                avatarEmoji = avatarEmoji,
                level = level.name
            )
        )
        prefs.setActiveProfileId(id)
        return id
    }

    suspend fun switchProfile(profileId: Long) {
        prefs.setActiveProfileId(profileId)
    }

    suspend fun updateChildLevel(profileId: Long, level: ChildLevel) {
        dao.updateProfileLevel(profileId, level.name)
    }

    suspend fun deleteProfile(profileId: Long) {
        dao.deleteProfile(profileId)
        ensureDefaultProfile()
    }

    suspend fun recordExerciseOutcome(
        profileId: Long,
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
        val existing = dao.getProgressRecord(profileId, sectionId, itemId)
        val newCorrect = (existing?.correctCount ?: 0) + if (isCorrect) 1 else 0
        val newWrong = (existing?.wrongCount ?: 0) + if (isCorrect) 0 else 1
        val isNowMastered = (existing?.mastered == true) || markMastered || (newCorrect >= 3 && newCorrect >= newWrong)
        val best = maxOf(existing?.bestScore ?: 0, score)

        dao.upsertProgressRecord(
            ProgressRecordEntity(
                profileId = profileId,
                sectionId = sectionId,
                itemId = itemId,
                mastered = isNowMastered,
                correctCount = newCorrect,
                wrongCount = newWrong,
                bestScore = best,
                lastPracticedAt = System.currentTimeMillis()
            )
        )

        if (starsEarned > 0) {
            dao.addStars(profileId, starsEarned)
        }
        if (durationSeconds > 0) {
            dao.addLearningSeconds(profileId, durationSeconds.toLong())
        }
        if (logActivity) {
            dao.insertActivityLog(
                ActivityLogEntity(
                    profileId = profileId,
                    sectionId = sectionId,
                    activityTitle = activityTitle,
                    score = score,
                    maxScore = maxScore,
                    starsEarned = starsEarned,
                    durationSeconds = durationSeconds
                )
            )
        }
    }

    suspend fun recordWritingAttempt(
        profileId: Long,
        scriptType: String,
        charKey: String,
        formKey: String,
        accuracyPercent: Int
    ): Int {
        val stars = when {
            accuracyPercent >= 80 -> 2
            accuracyPercent >= 50 -> 1
            else -> 0
        }
        dao.insertWritingProgress(
            WritingProgressEntity(
                profileId = profileId,
                scriptType = scriptType,
                charKey = charKey,
                formKey = formKey,
                accuracyPercent = accuracyPercent,
                starsEarned = stars
            )
        )
        recordExerciseOutcome(
            profileId = profileId,
            sectionId = "writing",
            itemId = "${scriptType}_${charKey}_$formKey",
            activityTitle = "كِتَابَةٌ: $charKey ($formKey)",
            isCorrect = accuracyPercent >= 50,
            score = accuracyPercent,
            maxScore = 100,
            starsEarned = stars,
            markMastered = accuracyPercent >= 80,
            durationSeconds = 20
        )
        return stars
    }

    suspend fun addSessionTime(profileId: Long, seconds: Long) {
        if (seconds > 0) {
            dao.addLearningSeconds(profileId, seconds)
        }
    }

    suspend fun createAssignment(
        profileId: Long,
        sectionId: String,
        targetId: String,
        title: String,
        note: String
    ) {
        dao.insertAssignment(
            AssignmentEntity(
                profileId = profileId,
                sectionId = sectionId,
                targetId = targetId,
                title = title,
                note = note
            )
        )
    }

    suspend fun toggleAssignmentCompleted(id: Long, completed: Boolean) {
        dao.setAssignmentCompleted(id, completed)
    }

    suspend fun deleteAssignment(id: Long) {
        dao.deleteAssignment(id)
    }

    suspend fun addCustomContent(
        contentType: String,
        languageCode: String,
        title: String,
        primaryText: String,
        secondaryText: String,
        extraText: String = "",
        difficulty: String = "EASY"
    ) {
        dao.insertCustomContent(
            CustomContentEntity(
                contentType = contentType,
                languageCode = languageCode,
                title = title,
                primaryText = primaryText,
                secondaryText = secondaryText,
                extraText = extraText,
                difficulty = difficulty
            )
        )
    }

    suspend fun deleteCustomContent(id: Long) {
        dao.deleteCustomContent(id)
    }

    suspend fun setSoundEffectsEnabled(enabled: Boolean) = prefs.setSoundEffectsEnabled(enabled)
    suspend fun setAutoNarrationEnabled(enabled: Boolean) = prefs.setAutoNarrationEnabled(enabled)
    suspend fun setCloudSyncEnabled(enabled: Boolean) = prefs.setCloudSyncEnabled(enabled)

    suspend fun triggerSyncCheck(profileId: Long): SyncState =
        syncAdapter.pushPendingProgress(profileId)
}
