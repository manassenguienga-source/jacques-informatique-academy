package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "offline_resources")
data class OfflineResourceEntity(
    @PrimaryKey val id: String,
    val resourceType: String, // "COURSE" or "LIBRARY"
    val title: String,
    val category: String,
    val level: String,
    val summary: String,
    val fullText: String,
    val savedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "local_quiz_attempts")
data class LocalQuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val localId: Long = 0L,
    val userId: String,
    val quizId: String,
    val quizTitle: String,
    val category: String,
    val score: Int,
    val correctCount: Int,
    val totalQuestions: Int,
    val durationSeconds: Int,
    val weakTopicsCsv: String,
    val syncedToCloud: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "local_tp_progress")
data class LocalTpProgressEntity(
    @PrimaryKey val key: String, // "${userId}_${tpId}"
    val userId: String,
    val tpId: String,
    val completedStepsCsv: String,
    val completed: Boolean,
    val syncedToCloud: Boolean = false,
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "ai_chat_messages")
data class AiChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val userId: String,
    val sessionId: String,
    val role: String, // "user" or "model"
    val text: String,
    val modeLabel: String = "Assistant",
    val createdAtMillis: Long = System.currentTimeMillis()
)
