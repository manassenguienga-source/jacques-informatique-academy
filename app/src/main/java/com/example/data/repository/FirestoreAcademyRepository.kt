package com.example.data.repository

import android.content.Context
import com.example.R
import com.example.core.firebase.OperationType
import com.example.core.firebase.handleFirestoreError
import com.example.data.local.JiaDao
import com.example.data.local.LocalQuizAttemptEntity
import com.example.data.local.LocalTpProgressEntity
import com.example.domain.model.AnnouncementDto
import com.example.domain.model.CustomCourseDto
import com.example.domain.model.CustomQuizDto
import com.example.domain.model.LibraryDocDto
import com.example.domain.model.QuizResultDto
import com.example.domain.model.TpProgressDto
import com.example.domain.model.UserProfileDto
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.UUID

data class OfflineSyncResult(
    val syncedCount: Int = 0,
    val syncedQuizXp: Long = 0L,
    val unlockedNetArchitect: Boolean = false,
    val unlockedLabBuilder: Boolean = false
)

private const val BOOTSTRAPPED_ADMIN_EMAIL = "manassenguienga@gmail.com"

class FirestoreAcademyRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid?.takeIf { it.isNotBlank() }
            ?: throw IllegalStateException("L'utilisateur doit être connecté avec Google.")
    }

    fun isBootstrappedAdmin(): Boolean {
        val user = auth.currentUser ?: return false
        return user.isEmailVerified && user.email.equals(BOOTSTRAPPED_ADMIN_EMAIL, ignoreCase = true)
    }

    suspend fun checkAdminStatus(uid: String): Boolean {
        if (uid.isBlank()) return false
        if (isBootstrappedAdmin()) return true
        return try {
            val doc = db.collection("admins").document(uid).get().await()
            doc.exists()
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            false
        }
    }

    suspend fun ensureUserProfileExists(
        uid: String,
        displayName: String,
        photoUrl: String?
    ): Result<Unit> {
        val docPath = "users/$uid"
        return try {
            val activeUid = requireUserId()
            check(activeUid == uid) { "Identifiant utilisateur incohérent." }
            val ref = db.collection("users").document(uid)
            val snap = ref.get().await()
            if (!snap.exists()) {
                val initial = UserProfileDto(
                    userId = uid,
                    displayName = displayName.ifBlank { "Apprenant JIA" },
                    photoUrl = photoUrl?.takeIf { it.isNotBlank() },
                    track = "H4",
                    levelName = "Apprenti Tech",
                    xp = 20L,
                    earnedBadges = listOf("welcome_jia"),
                    dailyGoalMinutes = 30L,
                    studyMinutesToday = 0L
                )
                ref.set(initial.toCreateMap()).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    fun observeUserProfile(uid: String): Flow<UserProfileDto?> {
        if (uid.isBlank()) return flowOf(null)
        return db.collection("users").document(uid)
            .snapshots()
            .map { snapshot ->
                snapshot.toObject(
                    UserProfileDto::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            }
    }

    suspend fun updateProfileFields(
        uid: String,
        updates: Map<String, Any>,
        waitForServer: Boolean = true
    ): Result<Unit> {
        val docPath = "users/$uid"
        return try {
            val activeUid = requireUserId()
            check(activeUid == uid) { "Refus d'écriture inter-utilisateur." }
            val safeUpdates = updates.toMutableMap().apply {
                put("updatedAt", FieldValue.serverTimestamp())
            }
            val ref = db.collection("users").document(uid)
            if (!waitForServer) {
                ref.update(safeUpdates).addOnFailureListener { err ->
                    handleFirestoreError(err, OperationType.UPDATE, docPath)
                }
                return Result.success(Unit)
            }
            try {
                ref.update(safeUpdates).await()
            } catch (e: FirebaseFirestoreException) {
                if (e.code == FirebaseFirestoreException.Code.NOT_FOUND) {
                    val user = auth.currentUser
                    ensureUserProfileExists(
                        uid = uid,
                        displayName = user?.displayName ?: "Apprenant JIA",
                        photoUrl = user?.photoUrl?.toString()
                    )
                    ref.update(safeUpdates).await()
                } else {
                    throw e
                }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    fun observeQuizResults(uid: String): Flow<List<QuizResultDto>> {
        if (uid.isBlank()) return flowOf(emptyList())
        return db.collection("users").document(uid).collection("quiz_results")
            .snapshots()
            .map { snap ->
                snap.toObjects(
                    QuizResultDto::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ).sortedByDescending { it.createdAt?.seconds ?: 0L }
            }
    }

    suspend fun saveQuizResult(uid: String, result: QuizResultDto): Result<Unit> {
        val resultId = "qr_${UUID.randomUUID().toString().replace("-", "").take(16)}"
        val docPath = "users/$uid/quiz_results/$resultId"
        return try {
            val activeUid = requireUserId()
            check(activeUid == uid) { "Refus d'écriture inter-utilisateur." }
            val doc = result.copy(userId = uid)
            db.collection("users").document(uid)
                .collection("quiz_results").document(resultId)
                .set(doc.toCreateMap()).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    fun observeTpProgress(uid: String): Flow<List<TpProgressDto>> {
        if (uid.isBlank()) return flowOf(emptyList())
        return db.collection("users").document(uid).collection("tp_progress")
            .snapshots()
            .map { snap ->
                snap.toObjects(
                    TpProgressDto::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            }
    }

    suspend fun saveTpProgress(
        uid: String,
        tpId: String,
        completedSteps: List<String>,
        completed: Boolean
    ): Result<Unit> {
        val sanitizedTpId = tpId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
        val docPath = "users/$uid/tp_progress/$sanitizedTpId"
        return try {
            val activeUid = requireUserId()
            check(activeUid == uid) { "Refus d'écriture inter-utilisateur." }
            val ref = db.collection("users").document(uid)
                .collection("tp_progress").document(sanitizedTpId)
            val snap = ref.get().await()
            if (snap.exists()) {
                ref.update(
                    mapOf(
                        "completedSteps" to completedSteps.take(30),
                        "completed" to completed,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val dto = TpProgressDto(
                    userId = uid,
                    tpId = sanitizedTpId,
                    completedSteps = completedSteps.take(30),
                    completed = completed
                )
                ref.set(dto.toCreateMap()).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    // --- SHARED PUBLISHED ACADEMY CONTENT ---
    fun observePublishedCourses(): Flow<List<CustomCourseDto>> {
        if (auth.currentUser == null) return flowOf(emptyList())
        return db.collection("custom_courses")
            .whereEqualTo("published", true)
            .snapshots()
            .map { snap ->
                snap.toObjects(
                    CustomCourseDto::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            }
    }

    fun observePublishedQuizzes(): Flow<List<CustomQuizDto>> {
        if (auth.currentUser == null) return flowOf(emptyList())
        return db.collection("custom_quizzes")
            .whereEqualTo("published", true)
            .snapshots()
            .map { snap ->
                snap.toObjects(
                    CustomQuizDto::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            }
    }

    fun observePublishedLibraryDocs(): Flow<List<LibraryDocDto>> {
        if (auth.currentUser == null) return flowOf(emptyList())
        return db.collection("library_docs")
            .whereEqualTo("published", true)
            .snapshots()
            .map { snap ->
                snap.toObjects(
                    LibraryDocDto::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            }
    }

    fun observeActiveAnnouncements(): Flow<List<AnnouncementDto>> {
        if (auth.currentUser == null) return flowOf(emptyList())
        return db.collection("announcements")
            .whereEqualTo("active", true)
            .snapshots()
            .map { snap ->
                snap.toObjects(
                    AnnouncementDto::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ).sortedByDescending { it.createdAt?.seconds ?: 0L }
            }
    }

    // --- ADMIN OPERATIONS ---
    suspend fun publishCustomCourse(course: CustomCourseDto): Result<Unit> {
        val docId = course.id.ifBlank { "course_${UUID.randomUUID().toString().replace("-", "").take(14)}" }
        val docPath = "custom_courses/$docId"
        return try {
            val uid = requireUserId()
            require(course.title.trim().length >= 2) { "Le titre doit contenir au moins 2 caractères." }
            require(course.summary.trim().length >= 2) { "Le résumé doit contenir au moins 2 caractères." }
            require(course.contentMarkdown.trim().length >= 2) { "Le contenu doit contenir au moins 2 caractères." }
            val ref = db.collection("custom_courses").document(docId)
            val snap = ref.get().await()
            if (snap.exists()) {
                ref.update(
                    mapOf(
                        "title" to course.title.trim().take(140),
                        "department" to course.department,
                        "level" to course.level,
                        "subjectType" to course.subjectType.trim().take(60),
                        "summary" to course.summary.trim().take(600),
                        "contentMarkdown" to course.contentMarkdown.trim().take(12000),
                        "durationMinutes" to course.durationMinutes.coerceIn(1L, 600L),
                        "published" to course.published,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val dto = course.copy(authorUid = uid)
                ref.set(dto.toCreateMap()).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteCustomCourse(courseId: String): Result<Unit> {
        val docPath = "custom_courses/$courseId"
        return try {
            requireUserId()
            require(courseId.isNotBlank())
            db.collection("custom_courses").document(courseId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun publishLibraryDoc(doc: LibraryDocDto): Result<Unit> {
        val docId = doc.id.ifBlank { "lib_${UUID.randomUUID().toString().replace("-", "").take(14)}" }
        val docPath = "library_docs/$docId"
        return try {
            val uid = requireUserId()
            require(doc.title.trim().length >= 2)
            require(doc.summary.trim().length >= 2)
            require(doc.bodyContent.trim().length >= 2)
            db.collection("library_docs").document(docId)
                .set(doc.copy(authorUid = uid).toCreateMap())
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteLibraryDoc(docId: String): Result<Unit> {
        val docPath = "library_docs/$docId"
        return try {
            requireUserId()
            db.collection("library_docs").document(docId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun publishCustomQuiz(quiz: CustomQuizDto): Result<Unit> {
        val quizId = quiz.id.ifBlank { "quiz_${UUID.randomUUID().toString().replace("-", "").take(14)}" }
        val docPath = "custom_quizzes/$quizId"
        return try {
            val uid = requireUserId()
            require(quiz.title.trim().length >= 2)
            require(quiz.questions.isNotEmpty())
            db.collection("custom_quizzes").document(quizId)
                .set(quiz.copy(authorUid = uid).toCreateMap())
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun publishAnnouncement(title: String, message: String, priority: String): Result<Unit> {
        val annId = "ann_${UUID.randomUUID().toString().replace("-", "").take(14)}"
        val docPath = "announcements/$annId"
        return try {
            val uid = requireUserId()
            require(title.trim().length >= 2)
            require(message.trim().length >= 2)
            val dto = AnnouncementDto(
                title = title.trim(),
                message = message.trim(),
                priority = priority,
                authorUid = uid,
                active = true
            )
            db.collection("announcements").document(annId).set(dto.toCreateMap()).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteAnnouncement(announcementId: String): Result<Unit> {
        val docPath = "announcements/$announcementId"
        return try {
            requireUserId()
            db.collection("announcements").document(announcementId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun fetchAllUsersAdmin(): Result<List<UserProfileDto>> {
        return try {
            requireUserId()
            val snap = db.collection("users").get().await()
            val list = snap.toObjects(
                UserProfileDto::class.java,
                DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
            )
            Result.success(list)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, "users")
            Result.failure(e)
        }
    }

    // --- OFFLINE TO CLOUD SYNC ---
    suspend fun syncPendingOfflineData(uid: String, dao: JiaDao): OfflineSyncResult {
        var syncedCount = 0
        var syncedQuizXp = 0L
        var unlockedNetArchitect = false
        var unlockedLabBuilder = false
        try {
            val pendingQuizzes: List<LocalQuizAttemptEntity> = dao.getUnsyncedQuizAttempts(uid)
            for (attempt in pendingQuizzes) {
                val dto = QuizResultDto(
                    userId = uid,
                    quizId = attempt.quizId,
                    quizTitle = attempt.quizTitle,
                    category = attempt.category,
                    score = attempt.score.toLong(),
                    correctCount = attempt.correctCount.toLong(),
                    totalQuestions = attempt.totalQuestions.toLong(),
                    durationSeconds = attempt.durationSeconds.toLong(),
                    weakTopics = attempt.weakTopicsCsv.split("|").filter { it.isNotBlank() }
                )
                if (saveQuizResult(uid, dto).isSuccess) {
                    dao.markQuizAttemptSynced(attempt.localId)
                    syncedCount++
                    syncedQuizXp += (attempt.correctCount * 15L).coerceAtLeast(10L)
                    if (attempt.score >= 80) {
                        unlockedNetArchitect = true
                    }
                }
            }

            val pendingTps: List<LocalTpProgressEntity> = dao.getUnsyncedTpProgress(uid)
            for (tp in pendingTps) {
                val steps = tp.completedStepsCsv.split("|").filter { it.isNotBlank() }
                if (saveTpProgress(uid, tp.tpId, steps, tp.completed).isSuccess) {
                    dao.markTpProgressSynced(tp.key)
                    syncedCount++
                    if (tp.completed) {
                        unlockedLabBuilder = true
                    }
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            // Leave unsynced items in Room queue for next online cycle
        }
        return OfflineSyncResult(
            syncedCount = syncedCount,
            syncedQuizXp = syncedQuizXp,
            unlockedNetArchitect = unlockedNetArchitect,
            unlockedLabBuilder = unlockedLabBuilder
        )
    }
}
