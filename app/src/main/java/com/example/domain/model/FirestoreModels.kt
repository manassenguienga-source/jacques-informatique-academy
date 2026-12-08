package com.example.domain.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.IgnoreExtraProperties

@Keep
@IgnoreExtraProperties
data class UserProfileDto(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val photoUrl: String? = null,
    val track: String = "H4",
    val levelName: String = "Apprenti Tech",
    val xp: Long = 0L,
    val completedCourseIds: List<String> = emptyList(),
    val favoriteCourseIds: List<String> = emptyList(),
    val recentCourseIds: List<String> = emptyList(),
    val earnedBadges: List<String> = emptyList(),
    val dailyGoalMinutes: Long = 30L,
    val studyMinutesToday: Long = 0L,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> = buildMap {
        put("userId", userId)
        put("displayName", displayName.take(100).ifBlank { "Apprenant JIA" })
        photoUrl?.take(500)?.let { put("photoUrl", it) }
        put("track", track)
        put("levelName", levelName.take(40).ifBlank { "Apprenti Tech" })
        put("xp", xp.coerceAtLeast(0L))
        put("completedCourseIds", completedCourseIds.take(100))
        put("favoriteCourseIds", favoriteCourseIds.take(100))
        put("recentCourseIds", recentCourseIds.take(20))
        put("earnedBadges", earnedBadges.take(50))
        put("dailyGoalMinutes", dailyGoalMinutes.coerceIn(5L, 480L))
        put("studyMinutesToday", studyMinutesToday.coerceIn(0L, 1440L))
        put("createdAt", FieldValue.serverTimestamp())
        put("updatedAt", FieldValue.serverTimestamp())
    }
}

@Keep
@IgnoreExtraProperties
data class QuizResultDto(
    @DocumentId val id: String = "",
    val userId: String = "",
    val quizId: String = "",
    val quizTitle: String = "",
    val category: String = "",
    val score: Long = 0L,
    val correctCount: Long = 0L,
    val totalQuestions: Long = 1L,
    val durationSeconds: Long = 0L,
    val weakTopics: List<String> = emptyList(),
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> =
        mapOf(
            "userId" to userId,
            "quizId" to quizId.take(100),
            "quizTitle" to quizTitle.take(140),
            "category" to category.take(60),
            "score" to score.coerceIn(0L, 100L),
            "correctCount" to correctCount.coerceIn(0L, 100L),
            "totalQuestions" to totalQuestions.coerceIn(1L, 100L),
            "durationSeconds" to durationSeconds.coerceIn(0L, 14400L),
            "weakTopics" to weakTopics.take(20),
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
}

@Keep
@IgnoreExtraProperties
data class TpProgressDto(
    @DocumentId val id: String = "",
    val userId: String = "",
    val tpId: String = "",
    val completedSteps: List<String> = emptyList(),
    val completed: Boolean = false,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> =
        mapOf(
            "userId" to userId,
            "tpId" to tpId.take(100),
            "completedSteps" to completedSteps.take(30),
            "completed" to completed,
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
}

@Keep
@IgnoreExtraProperties
data class CustomCourseDto(
    @DocumentId val id: String = "",
    val title: String = "",
    val department: String = "H4",
    val level: String = "H4",
    val subjectType: String = "Matière technique",
    val summary: String = "",
    val contentMarkdown: String = "",
    val durationMinutes: Long = 30L,
    val authorUid: String = "",
    val published: Boolean = true,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> =
        mapOf(
            "title" to title.take(140),
            "department" to department,
            "level" to level,
            "subjectType" to subjectType.take(60),
            "summary" to summary.take(600),
            "contentMarkdown" to contentMarkdown.take(12000),
            "durationMinutes" to durationMinutes.coerceIn(1L, 600L),
            "authorUid" to authorUid,
            "published" to published,
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
}

@Keep
@IgnoreExtraProperties
data class CustomQuizDto(
    @DocumentId val id: String = "",
    val title: String = "",
    val department: String = "RESEAUX",
    val level: String = "INTERMEDIAIRE",
    val timeLimitMinutes: Long = 15L,
    val questions: List<Map<String, Any>> = emptyList(),
    val authorUid: String = "",
    val published: Boolean = true,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> =
        mapOf(
            "title" to title.take(140),
            "department" to department.take(60),
            "level" to level.take(40),
            "timeLimitMinutes" to timeLimitMinutes.coerceIn(1L, 180L),
            "questions" to questions.take(30),
            "authorUid" to authorUid,
            "published" to published,
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
}

@Keep
@IgnoreExtraProperties
data class LibraryDocDto(
    @DocumentId val id: String = "",
    val title: String = "",
    val category: String = "",
    val level: String = "DEBUTANT",
    val docType: String = "Fiche de révision",
    val summary: String = "",
    val bodyContent: String = "",
    val authorUid: String = "",
    val published: Boolean = true,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> =
        mapOf(
            "title" to title.take(140),
            "category" to category.take(60),
            "level" to level.take(40),
            "docType" to docType.take(40),
            "summary" to summary.take(600),
            "bodyContent" to bodyContent.take(15000),
            "authorUid" to authorUid,
            "published" to published,
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
}

@Keep
@IgnoreExtraProperties
data class AnnouncementDto(
    @DocumentId val id: String = "",
    val title: String = "",
    val message: String = "",
    val priority: String = "INFO",
    val authorUid: String = "",
    val active: Boolean = true,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> =
        mapOf(
            "title" to title.take(120),
            "message" to message.take(1000),
            "priority" to priority,
            "authorUid" to authorUid,
            "active" to active,
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
}
