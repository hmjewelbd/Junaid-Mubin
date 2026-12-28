package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "learned_items")
data class LearnedItemEntity(
    @PrimaryKey val itemKey: String, // e.g. "bangla:অ", "dua:eat_before"
    val subject: String,
    val learnedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val topicId: String,
    val topicLabelBn: String,
    val score: Int,
    val totalQuestions: Int,
    val starsEarned: Int,
    val playedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "routine_completions")
data class RoutineCompletionEntity(
    @PrimaryKey val taskDateKey: String, // e.g. "2026-12-28:morning_dua"
    val dateKey: String,
    val taskId: String,
    val starReward: Int,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "star_events")
data class StarEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subject: String,
    val reasonBn: String,
    val stars: Int,
    val dateKey: String,
    val createdAt: Long = System.currentTimeMillis()
)
