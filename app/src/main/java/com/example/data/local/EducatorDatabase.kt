package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserStatsEntity::class,
        StudyDayEntity::class,
        FlashcardProgressEntity::class,
        ConceptProgressEntity::class,
        QuizAttemptEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class EducatorDatabase : RoomDatabase() {
    abstract fun educatorDao(): EducatorDao

    companion object {
        @Volatile
        private var INSTANCE: EducatorDatabase? = null

        fun getInstance(context: Context): EducatorDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    EducatorDatabase::class.java,
                    "gaurs_fast_educator.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
