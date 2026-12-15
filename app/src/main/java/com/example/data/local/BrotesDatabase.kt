package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ChildProfileEntity::class,
        ProgressRecordEntity::class,
        ActivityLogEntity::class,
        AssignmentEntity::class,
        WritingProgressEntity::class,
        CustomContentEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class BrotesDatabase : RoomDatabase() {
    abstract fun brotesDao(): BrotesDao

    companion object {
        @Volatile
        private var INSTANCE: BrotesDatabase? = null

        fun getInstance(context: Context): BrotesDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    BrotesDatabase::class.java,
                    "brotes_learning_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
