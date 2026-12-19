package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey val id: Int = 1,
    val totalXp: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val lastStudyEpochDay: Long = -1L,
    val dailyGoalXp: Int = 30,
    val todayXp: Int = 0,
    val todayDateEpochDay: Long = -1L,
    val readerFontScale: Float = 1.0f,
    val selectedLanguageCode: String = "sa"
)

@Entity(tableName = "study_days")
data class StudyDayEntity(
    @PrimaryKey val epochDay: Long,
    val xpEarned: Int = 0,
    val lessonsCompleted: Int = 0,
    val cardsReviewed: Int = 0,
    val quizzesTaken: Int = 0
)

@Entity(tableName = "flashcard_progress")
data class FlashcardProgressEntity(
    @PrimaryKey val cardId: String,
    val languageCode: String,
    val masteryLevel: Int = 0, // 0=New, 1=Learning, 2=Familiar, 3=Mastered
    val timesReviewed: Int = 0,
    val timesCorrect: Int = 0,
    val lastReviewedAt: Long = 0L
)

@Entity(tableName = "concept_progress")
data class ConceptProgressEntity(
    @PrimaryKey val conceptId: String,
    val track: String,
    val isRead: Boolean = false,
    val isBookmarked: Boolean = false,
    val bestQuizScore: Int = 0,
    val totalQuizQuestions: Int = 0,
    val lastStudiedAt: Long = 0L
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val track: String,
    val subId: String,
    val score: Int,
    val totalQuestions: Int,
    val xpEarned: Int,
    val completedAt: Long = System.currentTimeMillis()
)
