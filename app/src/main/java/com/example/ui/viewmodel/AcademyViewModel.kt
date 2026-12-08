package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.firebase.NetworkMonitor
import com.example.core.preferences.UserPreferencesDataStore
import com.example.data.curriculum.AcademyCatalog
import com.example.data.local.JiaDao
import com.example.data.local.LocalQuizAttemptEntity
import com.example.data.local.LocalTpProgressEntity
import com.example.data.local.OfflineResourceEntity
import com.example.data.repository.FirestoreAcademyRepository
import com.example.domain.model.AcademyCourse
import com.example.domain.model.AnnouncementDto
import com.example.domain.model.CustomCourseDto
import com.example.domain.model.CustomQuizDto
import com.example.domain.model.LibraryDocDto
import com.example.domain.model.LibraryResource
import com.example.domain.model.QuizExam
import com.example.domain.model.QuizResultDto
import com.example.domain.model.TpProgressDto
import com.example.domain.model.UserProfileDto
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

class AcademyViewModel(
    private val firestoreRepo: FirestoreAcademyRepository,
    private val jiaDao: JiaDao,
    private val prefs: UserPreferencesDataStore,
    private val networkMonitor: NetworkMonitor,
    val currentUserId: String
) : ViewModel() {

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    private val _isAdmin = MutableStateFlow(firestoreRepo.isBootstrappedAdmin())
    val isAdmin: StateFlow<Boolean> = _isAdmin.asStateFlow()

    private val _adminUsers = MutableStateFlow<List<UserProfileDto>>(emptyList())
    val adminUsers: StateFlow<List<UserProfileDto>> = _adminUsers.asStateFlow()

    val isOnline: StateFlow<Boolean> = networkMonitor.isOnlineFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), networkMonitor.isCurrentlyOnline())

    val isDarkModeOverride: StateFlow<Boolean?> = prefs.isDarkModeOverride
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), null)

    val localAvatarUri: StateFlow<String?> = prefs.localAvatarUri
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), null)

    val readChaptersMap: StateFlow<Map<String, Set<Int>>> = prefs.readChaptersMap
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyMap())

    val profileState: StateFlow<UiState<UserProfileDto>> = firestoreRepo.observeUserProfile(currentUserId)
        .map<UserProfileDto?, UiState<UserProfileDto>> { dto ->
            val user = Firebase.auth.currentUser
            val resolved = dto ?: UserProfileDto(
                userId = currentUserId,
                displayName = user?.displayName ?: "Apprenant JIA",
                photoUrl = user?.photoUrl?.toString(),
                track = "H4",
                levelName = "Apprenti Tech",
                xp = 20L,
                earnedBadges = listOf("welcome_jia"),
                dailyGoalMinutes = 30L
            )
            UiState.Success(resolved)
        }
        .catch { error ->
            val fsErr = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (fsErr == null && error is CancellationException) throw error
            val root = fsErr ?: error
            Log.w(TAG, "Profile stream error", root)
            emit(UiState.Error(root.localizedMessage ?: "Erreur de chargement du profil"))
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), UiState.Loading)

    val offlineResources: StateFlow<List<OfflineResourceEntity>> = jiaDao.observeOfflineResources()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    private val _builtInCourses = MutableStateFlow<List<AcademyCourse>>(emptyList())
    private val _builtInLibrary = MutableStateFlow<List<LibraryResource>>(emptyList())
    private val _builtInQuizzes = MutableStateFlow<List<QuizExam>>(emptyList())

    private val cloudCourses: StateFlow<List<CustomCourseDto>> = firestoreRepo.observePublishedCourses()
        .catch { error ->
            if (error is CancellationException && generateSequence<Throwable>(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull() == null) throw error
            emit(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val allCourses: StateFlow<List<AcademyCourse>> = combine(_builtInCourses, cloudCourses) { builtIn, cloud ->
        builtIn + cloud.map { AcademyCatalog.mapCloudCourse(it) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    private val cloudLibraryDocs: StateFlow<List<LibraryDocDto>> = firestoreRepo.observePublishedLibraryDocs()
        .catch { error ->
            if (error is CancellationException && generateSequence<Throwable>(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull() == null) throw error
            emit(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val allLibraryDocs: StateFlow<List<LibraryResource>> = combine(_builtInLibrary, cloudLibraryDocs) { builtIn, cloud ->
        builtIn + cloud.map { AcademyCatalog.mapCloudLibraryDoc(it) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    private val cloudQuizzes: StateFlow<List<CustomQuizDto>> = firestoreRepo.observePublishedQuizzes()
        .catch { error ->
            if (error is CancellationException && generateSequence<Throwable>(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull() == null) throw error
            emit(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val allQuizzes: StateFlow<List<QuizExam>> = combine(_builtInQuizzes, cloudQuizzes) { builtIn, cloud ->
        builtIn + cloud.map { AcademyCatalog.mapCloudQuiz(it) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val announcements: StateFlow<List<AnnouncementDto>> = firestoreRepo.observeActiveAnnouncements()
        .catch { error ->
            if (error is CancellationException && generateSequence<Throwable>(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull() == null) throw error
            emit(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val cloudCourseDtos: StateFlow<List<CustomCourseDto>> = cloudCourses
    val cloudLibraryDtos: StateFlow<List<LibraryDocDto>> = cloudLibraryDocs

    val quizHistory: StateFlow<List<QuizResultDto>> = combine(
        firestoreRepo.observeQuizResults(currentUserId).catch { error ->
            if (error is CancellationException && generateSequence<Throwable>(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull() == null) throw error
            emit(emptyList())
        },
        jiaDao.observeLocalQuizAttempts(currentUserId)
    ) { cloudList, localList ->
        val unsyncedLocal = localList.filter { !it.syncedToCloud }.map { local ->
            QuizResultDto(
                id = "local_${local.localId}",
                userId = local.userId,
                quizId = local.quizId,
                quizTitle = local.quizTitle,
                category = local.category,
                score = local.score.toLong(),
                correctCount = local.correctCount.toLong(),
                totalQuestions = local.totalQuestions.toLong(),
                durationSeconds = local.durationSeconds.toLong(),
                weakTopics = local.weakTopicsCsv.split("|").filter { it.isNotBlank() }
            )
        }
        unsyncedLocal + cloudList
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val tpProgressMap: StateFlow<Map<String, TpProgressDto>> = combine(
        firestoreRepo.observeTpProgress(currentUserId).catch { error ->
            if (error is CancellationException && generateSequence<Throwable>(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull() == null) throw error
            emit(emptyList())
        },
        jiaDao.observeLocalTpProgress(currentUserId)
    ) { cloudList, localList ->
        val map = mutableMapOf<String, TpProgressDto>()
        cloudList.forEach { map[it.tpId] = it }
        localList.forEach { local ->
            if (!local.syncedToCloud || !map.containsKey(local.tpId)) {
                map[local.tpId] = TpProgressDto(
                    userId = local.userId,
                    tpId = local.tpId,
                    completedSteps = local.completedStepsCsv.split("|").filter { it.isNotBlank() },
                    completed = local.completed
                )
            }
        }
        map
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyMap())

    init {
        viewModelScope.launch {
            val (courses, library, quizzes) = withContext(Dispatchers.Default) {
                Triple(
                    AcademyCatalog.builtInCourses,
                    AcademyCatalog.builtInLibrary,
                    AcademyCatalog.builtInQuizzes
                )
            }
            _builtInCourses.value = courses
            _builtInLibrary.value = library
            _builtInQuizzes.value = quizzes
        }

        viewModelScope.launch {
            val user = Firebase.auth.currentUser
            if (networkMonitor.isCurrentlyOnline()) {
                firestoreRepo.ensureUserProfileExists(
                    uid = currentUserId,
                    displayName = user?.displayName ?: "Apprenant JIA",
                    photoUrl = user?.photoUrl?.toString()
                )
                _isAdmin.value = firestoreRepo.checkAdminStatus(currentUserId)
            }
        }

        // Automatically sync pending offline progress & quiz results when back online
        viewModelScope.launch {
            networkMonitor.isOnlineFlow.collectLatest { online ->
                if (online) {
                    val user = Firebase.auth.currentUser
                    firestoreRepo.ensureUserProfileExists(
                        uid = currentUserId,
                        displayName = user?.displayName ?: "Apprenant JIA",
                        photoUrl = user?.photoUrl?.toString()
                    )
                    _isAdmin.value = firestoreRepo.checkAdminStatus(currentUserId)
                    val syncResult = firestoreRepo.syncPendingOfflineData(currentUserId, jiaDao)
                    if (syncResult.syncedCount > 0) {
                        val profile = (profileState.value as? UiState.Success)?.data
                            ?: firestoreRepo.observeUserProfile(currentUserId).firstOrNull()
                        if (profile != null && (syncResult.syncedQuizXp > 0L || syncResult.unlockedNetArchitect || syncResult.unlockedLabBuilder)) {
                            val tpBonus = if (syncResult.unlockedLabBuilder && "lab_builder" !in profile.earnedBadges) 75L else 0L
                            val newXp = profile.xp + syncResult.syncedQuizXp + tpBonus
                            val extraBadges = buildList {
                                if (syncResult.unlockedNetArchitect) add("net_architect")
                                if (syncResult.unlockedLabBuilder) add("lab_builder")
                            }
                            val allBadges = computeBadges(
                                newXp,
                                profile.completedCourseIds.size,
                                (profile.earnedBadges + extraBadges).distinct()
                            )
                            firestoreRepo.updateProfileFields(
                                currentUserId,
                                mapOf(
                                    "xp" to newXp,
                                    "levelName" to computeRankName(newXp),
                                    "earnedBadges" to allBadges
                                ),
                                waitForServer = true
                            )
                        }
                        _statusBanner.value = "${syncResult.syncedCount} élément(s) hors-ligne synchronisé(s) avec le cloud."
                    }
                }
            }
        }
    }

    fun clearStatusBanner() {
        _statusBanner.value = null
    }

    fun toggleDarkMode(dark: Boolean) {
        viewModelScope.launch { prefs.setDarkMode(dark) }
    }

    fun setLocalAvatarUri(uri: String?) {
        viewModelScope.launch { prefs.setLocalAvatarUri(uri) }
    }

    fun updateTrack(track: String) {
        val online = networkMonitor.isCurrentlyOnline()
        viewModelScope.launch {
            val res = firestoreRepo.updateProfileFields(
                currentUserId,
                mapOf("track" to track),
                waitForServer = online
            )
            _statusBanner.value = when {
                !online -> "Filière mise à jour hors connexion : $track (synchronisation auto au retour d'Internet)."
                res.isFailure -> "Impossible de mettre à jour la filière."
                else -> "Filière mise à jour : $track"
            }
        }
    }

    fun updateDailyGoal(minutes: Int) {
        val online = networkMonitor.isCurrentlyOnline()
        viewModelScope.launch {
            firestoreRepo.updateProfileFields(
                currentUserId,
                mapOf("dailyGoalMinutes" to minutes.coerceIn(5, 480).toLong()),
                waitForServer = online
            )
        }
    }

    fun markCourseOpened(courseId: String) {
        val currentProfile = (profileState.value as? UiState.Success)?.data ?: return
        val updatedRecent = (listOf(courseId) + currentProfile.recentCourseIds.filter { it != courseId }).take(10)
        val online = networkMonitor.isCurrentlyOnline()
        viewModelScope.launch {
            firestoreRepo.updateProfileFields(
                currentUserId,
                mapOf("recentCourseIds" to updatedRecent),
                waitForServer = online
            )
        }
    }

    private val completingCourseIds = mutableSetOf<String>()
    private val sessionCompletedCourseIds = mutableSetOf<String>()

    fun completeCourse(course: AcademyCourse) {
        val currentProfile = (profileState.value as? UiState.Success)?.data ?: return
        if (course.id in currentProfile.completedCourseIds || course.id in sessionCompletedCourseIds) {
            _statusBanner.value = "Ce cours est déjà validé."
            return
        }
        if (!completingCourseIds.add(course.id)) {
            return
        }
        val newCompleted = (currentProfile.completedCourseIds + course.id).distinct().take(100)
        val newXp = currentProfile.xp + 50L
        val newBadges = computeBadges(newXp, newCompleted.size, currentProfile.earnedBadges)
        val newRank = computeRankName(newXp)
        val newStudyMinutes = (currentProfile.studyMinutesToday + course.durationMinutes).coerceAtMost(1440L)
        val online = networkMonitor.isCurrentlyOnline()
        viewModelScope.launch {
            try {
                val res = firestoreRepo.updateProfileFields(
                    currentUserId,
                    mapOf(
                        "completedCourseIds" to newCompleted,
                        "xp" to newXp,
                        "levelName" to newRank,
                        "earnedBadges" to newBadges,
                        "studyMinutesToday" to newStudyMinutes
                    ),
                    waitForServer = online
                )
                if (!online || res.isSuccess) {
                    sessionCompletedCourseIds.add(course.id)
                }
                _statusBanner.value = when {
                    !online -> "Cours validé hors ligne ! +50 XP seront synchronisés au retour d'Internet."
                    res.isSuccess -> "Cours validé ! +50 XP gagnés."
                    else -> "Erreur de synchronisation : veuillez réessayer en ligne."
                }
            } finally {
                completingCourseIds.remove(course.id)
            }
        }
    }

    fun toggleFavoriteCourse(courseId: String) {
        val currentProfile = (profileState.value as? UiState.Success)?.data ?: return
        val currentFavs = currentProfile.favoriteCourseIds
        val removing = courseId in currentFavs
        val updated = if (removing) {
            currentFavs - courseId
        } else {
            (currentFavs + courseId).distinct().take(100)
        }
        val online = networkMonitor.isCurrentlyOnline()
        viewModelScope.launch {
            val res = firestoreRepo.updateProfileFields(
                currentUserId,
                mapOf("favoriteCourseIds" to updated),
                waitForServer = online
            )
            _statusBanner.value = when {
                res.isFailure && online -> "Impossible de mettre à jour les favoris."
                removing -> "Cours retiré des favoris."
                else -> "Cours ajouté aux favoris ★"
            }
        }
    }

    fun toggleChapterRead(courseId: String, chapterNumber: Int) {
        viewModelScope.launch { prefs.toggleChapterRead(courseId, chapterNumber) }
    }

    fun saveCourseOffline(course: AcademyCourse) {
        viewModelScope.launch {
            val body = buildString {
                if (course.introduction.isNotBlank()) {
                    appendLine("## Introduction")
                    appendLine(course.introduction)
                    appendLine()
                } else {
                    appendLine(course.summary)
                    appendLine()
                }
                if (course.objectives.isNotEmpty()) {
                    appendLine("## Objectifs pédagogiques")
                    course.objectives.forEach { appendLine("• $it") }
                    appendLine()
                }
                if (course.prerequisites.isNotEmpty()) {
                    appendLine("## Prérequis")
                    course.prerequisites.forEach { appendLine("• $it") }
                    appendLine()
                }
                course.chapters.forEach { ch ->
                    appendLine("## Chapitre ${ch.number} : ${ch.title}")
                    appendLine(ch.overview)
                    ch.subChapters.forEach { sub ->
                        appendLine("### ${sub.title}")
                        appendLine("Débutant : ${sub.beginnerExplanation}")
                        appendLine("Pro : ${sub.proDeepDive}")
                        if (sub.concreteExample.isNotBlank()) appendLine("Exemple : ${sub.concreteExample}")
                        if (sub.commandOrCode.isNotBlank()) appendLine("Code/Cmd :\n${sub.commandOrCode}")
                        if (sub.warning.isNotBlank()) appendLine("ATTENTION : ${sub.warning}")
                        appendLine()
                    }
                }
                if (course.chapters.isEmpty()) {
                    course.sections.forEach { sec ->
                        appendLine("## ${sec.heading}")
                        appendLine(sec.body)
                        sec.keyPoints.forEach { appendLine("• $it") }
                        if (sec.commandBlock.isNotBlank()) appendLine("Commandes :\n${sec.commandBlock}")
                        if (sec.warning.isNotBlank()) appendLine("ATTENTION : ${sec.warning}")
                        appendLine()
                    }
                }
                if (course.toolsRequired.isNotEmpty()) {
                    appendLine("## Outils & Matériels")
                    course.toolsRequired.forEach { appendLine("• $it") }
                    appendLine()
                }
                if (course.procedures.isNotEmpty()) {
                    appendLine("## Procédures pratiques")
                    course.procedures.forEach { p ->
                        appendLine("${p.stepNumber}. ${p.title} : ${p.instruction}")
                        if (p.command.isNotBlank()) appendLine("   > ${p.command}")
                    }
                    appendLine()
                }
                if (course.commonErrors.isNotEmpty()) {
                    appendLine("## Erreurs fréquentes")
                    course.commonErrors.forEach { e ->
                        appendLine("• ${e.errorTitle} : ${e.solution}")
                    }
                    appendLine()
                }
                if (course.courseSummary.isNotBlank()) {
                    appendLine("## Résumé")
                    appendLine(course.courseSummary)
                    appendLine()
                }
                course.practicalExercise?.let { ex ->
                    appendLine("## Exercice pratique : ${ex.title}")
                    appendLine(ex.scenario)
                    appendLine("Solution :\n${ex.detailedSolution}")
                }
            }
            jiaDao.saveOfflineResource(
                OfflineResourceEntity(
                    id = course.id,
                    resourceType = "COURSE",
                    title = course.title,
                    category = course.department.shortLabel,
                    level = course.level.label,
                    summary = course.summary,
                    fullText = body
                )
            )
            _statusBanner.value = "Cours complet téléchargé pour consultation hors connexion."
        }
    }

    fun saveLibraryDocOffline(doc: LibraryResource) {
        viewModelScope.launch {
            jiaDao.saveOfflineResource(
                OfflineResourceEntity(
                    id = doc.id,
                    resourceType = "LIBRARY",
                    title = doc.title,
                    category = doc.category,
                    level = doc.level.label,
                    summary = doc.summary,
                    fullText = doc.content
                )
            )
            _statusBanner.value = "Document enregistré dans votre espace hors connexion."
        }
    }

    fun removeOfflineResource(id: String) {
        viewModelScope.launch {
            jiaDao.removeOfflineResource(id)
            _statusBanner.value = "Ressource supprimée du stockage hors connexion."
        }
    }

    fun toggleTpStep(tpId: String, stepKey: String, totalSteps: Int) {
        viewModelScope.launch {
            val current = tpProgressMap.value[tpId]
            val currentSteps = current?.completedSteps?.toMutableList() ?: mutableListOf()
            if (stepKey in currentSteps) {
                currentSteps.remove(stepKey)
            } else {
                currentSteps.add(stepKey)
            }
            val isNowCompleted = currentSteps.size >= totalSteps
            val key = "${currentUserId}_$tpId"
            jiaDao.upsertTpProgress(
                LocalTpProgressEntity(
                    key = key,
                    userId = currentUserId,
                    tpId = tpId,
                    completedStepsCsv = currentSteps.joinToString("|"),
                    completed = isNowCompleted,
                    syncedToCloud = false
                )
            )
            if (networkMonitor.isCurrentlyOnline()) {
                val res = firestoreRepo.saveTpProgress(currentUserId, tpId, currentSteps, isNowCompleted)
                if (res.isSuccess) {
                    jiaDao.markTpProgressSynced(key)
                    if (isNowCompleted) {
                        val profile = (profileState.value as? UiState.Success)?.data
                        if (profile != null && "lab_builder" !in profile.earnedBadges) {
                            val newXp = profile.xp + 75L
                            firestoreRepo.updateProfileFields(
                                currentUserId,
                                mapOf(
                                    "xp" to newXp,
                                    "levelName" to computeRankName(newXp),
                                    "earnedBadges" to (profile.earnedBadges + "lab_builder").distinct()
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    fun submitQuizResult(
        quiz: QuizExam,
        scorePercent: Int,
        correctCount: Int,
        durationSeconds: Int,
        weakTopics: List<String>
    ) {
        viewModelScope.launch {
            val localId = jiaDao.insertQuizAttempt(
                LocalQuizAttemptEntity(
                    userId = currentUserId,
                    quizId = quiz.id,
                    quizTitle = quiz.title,
                    category = quiz.department.shortLabel,
                    score = scorePercent,
                    correctCount = correctCount,
                    totalQuestions = quiz.questions.size.coerceAtLeast(1),
                    durationSeconds = durationSeconds,
                    weakTopicsCsv = weakTopics.joinToString("|"),
                    syncedToCloud = false
                )
            )
            if (networkMonitor.isCurrentlyOnline()) {
                val dto = QuizResultDto(
                    userId = currentUserId,
                    quizId = quiz.id,
                    quizTitle = quiz.title,
                    category = quiz.department.shortLabel,
                    score = scorePercent.toLong(),
                    correctCount = correctCount.toLong(),
                    totalQuestions = quiz.questions.size.coerceAtLeast(1).toLong(),
                    durationSeconds = durationSeconds.toLong(),
                    weakTopics = weakTopics.distinct().take(20)
                )
                if (firestoreRepo.saveQuizResult(currentUserId, dto).isSuccess) {
                    jiaDao.markQuizAttemptSynced(localId)
                }
                val profile = (profileState.value as? UiState.Success)?.data
                if (profile != null) {
                    val gainedXp = (correctCount * 15L).coerceAtLeast(10L)
                    val newXp = profile.xp + gainedXp
                    val extraBadges = if (scorePercent >= 80 && "net_architect" !in profile.earnedBadges) {
                        listOf("net_architect")
                    } else emptyList()
                    val allBadges = computeBadges(
                        newXp,
                        profile.completedCourseIds.size,
                        (profile.earnedBadges + extraBadges).distinct()
                    )
                    firestoreRepo.updateProfileFields(
                        currentUserId,
                        mapOf(
                            "xp" to newXp,
                            "levelName" to computeRankName(newXp),
                            "earnedBadges" to allBadges
                        )
                    )
                }
            } else {
                _statusBanner.value = "Résultat sauvegardé localement. Synchronisation automatique dès le retour d'Internet."
            }
        }
    }

    // --- ADMIN ACTIONS ---
    fun loadAdminUsers() {
        if (!_isAdmin.value) return
        viewModelScope.launch {
            val res = firestoreRepo.fetchAllUsersAdmin()
            if (res.isSuccess) {
                _adminUsers.value = res.getOrDefault(emptyList())
            } else {
                _statusBanner.value = "Erreur chargement utilisateurs : ${res.exceptionOrNull()?.localizedMessage}"
            }
        }
    }

    fun adminPublishCourse(
        title: String,
        department: String,
        level: String,
        subjectType: String,
        summary: String,
        contentMarkdown: String,
        durationMinutes: Long
    ) {
        viewModelScope.launch {
            val dto = CustomCourseDto(
                title = title,
                department = department,
                level = level,
                subjectType = subjectType,
                summary = summary,
                contentMarkdown = contentMarkdown,
                durationMinutes = durationMinutes,
                published = true
            )
            val res = firestoreRepo.publishCustomCourse(dto)
            _statusBanner.value = if (res.isSuccess) {
                "Cours / matière publié(e) avec succès !"
            } else {
                "Erreur publication : ${res.exceptionOrNull()?.localizedMessage}"
            }
        }
    }

    fun adminDeleteCourse(courseId: String) {
        viewModelScope.launch {
            val cleanId = courseId.removePrefix("cloud_")
            val res = firestoreRepo.deleteCustomCourse(cleanId)
            _statusBanner.value = if (res.isSuccess) "Cours supprimé." else "Échec suppression."
        }
    }

    fun adminPublishLibraryDoc(
        title: String,
        category: String,
        level: String,
        docType: String,
        summary: String,
        bodyContent: String
    ) {
        viewModelScope.launch {
            val res = firestoreRepo.publishLibraryDoc(
                LibraryDocDto(
                    title = title,
                    category = category,
                    level = level,
                    docType = docType,
                    summary = summary,
                    bodyContent = bodyContent,
                    published = true
                )
            )
            _statusBanner.value = if (res.isSuccess) "Document publié dans la bibliothèque !" else "Erreur publication document."
        }
    }

    fun adminDeleteLibraryDoc(docId: String) {
        viewModelScope.launch {
            val cleanId = docId.removePrefix("cloud_lib_")
            val res = firestoreRepo.deleteLibraryDoc(cleanId)
            _statusBanner.value = if (res.isSuccess) "Document supprimé." else "Échec suppression."
        }
    }

    fun adminPublishQuiz(
        title: String,
        department: String,
        level: String,
        questionPrompt: String,
        optionA: String,
        optionB: String,
        optionC: String,
        correctIndex: Int,
        explanation: String
    ) {
        viewModelScope.launch {
            val qMap = mapOf(
                "prompt" to questionPrompt,
                "options" to listOf(optionA, optionB, optionC),
                "correctIndex" to correctIndex,
                "explanation" to explanation,
                "topicTag" to department
            )
            val res = firestoreRepo.publishCustomQuiz(
                CustomQuizDto(
                    title = title,
                    department = department,
                    level = level,
                    timeLimitMinutes = 10L,
                    questions = listOf(qMap),
                    published = true
                )
            )
            _statusBanner.value = if (res.isSuccess) "Quiz publié avec succès !" else "Erreur création quiz."
        }
    }

    fun adminPublishAnnouncement(title: String, message: String, priority: String) {
        viewModelScope.launch {
            val res = firestoreRepo.publishAnnouncement(title, message, priority)
            _statusBanner.value = if (res.isSuccess) "Annonce publiée sur l'accueil !" else "Erreur publication annonce."
        }
    }

    fun adminDeleteAnnouncement(id: String) {
        viewModelScope.launch {
            firestoreRepo.deleteAnnouncement(id)
        }
    }

    private fun computeRankName(xp: Long): String = when {
        xp >= 500 -> "Architecte JIA"
        xp >= 250 -> "Ingénieur Junior"
        xp >= 100 -> "Technicien Confirmé"
        else -> "Apprenti Tech"
    }

    private fun computeBadges(xp: Long, completedCount: Int, existing: List<String>): List<String> {
        val set = existing.toMutableSet()
        set.add("welcome_jia")
        if (completedCount >= 1) set.add("first_course")
        if (xp >= 500) set.add("jia_master")
        return set.toList().take(50)
    }

    private companion object {
        const val TAG = "AcademyVM"
    }
}
