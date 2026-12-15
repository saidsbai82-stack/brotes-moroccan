package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BrotesDao {
    // Profiles
    @Query("SELECT * FROM child_profiles ORDER BY id ASC")
    fun observeProfiles(): Flow<List<ChildProfileEntity>>

    @Query("SELECT * FROM child_profiles WHERE id = :id LIMIT 1")
    suspend fun getProfileById(id: Long): ChildProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: ChildProfileEntity): Long

    @Update
    suspend fun updateProfile(profile: ChildProfileEntity)

    @Query("DELETE FROM child_profiles WHERE id = :id")
    suspend fun deleteProfile(id: Long)

    @Query("UPDATE child_profiles SET totalStars = totalStars + :delta WHERE id = :profileId")
    suspend fun addStars(profileId: Long, delta: Int)

    @Query("UPDATE child_profiles SET totalLearningSeconds = totalLearningSeconds + :seconds WHERE id = :profileId")
    suspend fun addLearningSeconds(profileId: Long, seconds: Long)

    @Query("UPDATE child_profiles SET level = :level WHERE id = :profileId")
    suspend fun updateProfileLevel(profileId: Long, level: String)

    // Progress Records
    @Query("SELECT * FROM progress_records WHERE profileId = :profileId")
    fun observeProgressForProfile(profileId: Long): Flow<List<ProgressRecordEntity>>

    @Query("SELECT * FROM progress_records WHERE profileId = :profileId AND sectionId = :sectionId AND itemId = :itemId LIMIT 1")
    suspend fun getProgressRecord(profileId: Long, sectionId: String, itemId: String): ProgressRecordEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgressRecord(record: ProgressRecordEntity)

    // Activity Logs
    @Query("SELECT * FROM activity_logs WHERE profileId = :profileId ORDER BY timestamp DESC LIMIT 100")
    fun observeActivityLogs(profileId: Long): Flow<List<ActivityLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivityLog(log: ActivityLogEntity)

    // Assignments
    @Query("SELECT * FROM assignments WHERE profileId = :profileId ORDER BY completed ASC, createdAt DESC")
    fun observeAssignments(profileId: Long): Flow<List<AssignmentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAssignment(assignment: AssignmentEntity)

    @Query("UPDATE assignments SET completed = :completed WHERE id = :id")
    suspend fun setAssignmentCompleted(id: Long, completed: Boolean)

    @Query("DELETE FROM assignments WHERE id = :id")
    suspend fun deleteAssignment(id: Long)

    // Writing Progress
    @Query("SELECT * FROM writing_progress WHERE profileId = :profileId ORDER BY updatedAt DESC")
    fun observeWritingProgress(profileId: Long): Flow<List<WritingProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWritingProgress(entry: WritingProgressEntity)

    // Custom Parent/Teacher Content
    @Query("SELECT * FROM custom_content ORDER BY createdAt DESC")
    fun observeCustomContent(): Flow<List<CustomContentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomContent(item: CustomContentEntity)

    @Query("DELETE FROM custom_content WHERE id = :id")
    suspend fun deleteCustomContent(id: Long)
}
