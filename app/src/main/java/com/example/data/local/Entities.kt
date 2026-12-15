package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.data.model.ChildLevel

@Entity(tableName = "child_profiles")
data class ChildProfileEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val avatarEmoji: String,
    val level: String = ChildLevel.SEEDLING.name,
    val totalStars: Int = 0,
    val totalLearningSeconds: Long = 0L,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "progress_records", primaryKeys = ["profileId", "sectionId", "itemId"])
data class ProgressRecordEntity(
    val profileId: Long,
    val sectionId: String,
    val itemId: String,
    val mastered: Boolean = false,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val bestScore: Int = 0,
    val lastPracticedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "activity_logs")
data class ActivityLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val profileId: Long,
    val sectionId: String,
    val activityTitle: String,
    val score: Int,
    val maxScore: Int,
    val starsEarned: Int,
    val durationSeconds: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "assignments")
data class AssignmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val profileId: Long,
    val sectionId: String,
    val targetId: String,
    val title: String,
    val note: String,
    val completed: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "writing_progress")
data class WritingProgressEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val profileId: Long,
    val scriptType: String, // "arabic" or "latin"
    val charKey: String,
    val formKey: String,
    val accuracyPercent: Int,
    val starsEarned: Int,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_content")
data class CustomContentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val contentType: String, // "reading", "story", "vocab", "worksheet"
    val languageCode: String, // "ar", "fr", "es", "en", "math"
    val title: String,
    val primaryText: String,
    val secondaryText: String,
    val extraText: String = "",
    val difficulty: String = "EASY",
    val createdAt: Long = System.currentTimeMillis()
)
