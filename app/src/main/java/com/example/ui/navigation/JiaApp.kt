package com.example.ui.navigation

import android.app.Application
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.R
import com.example.core.firebase.NetworkMonitor
import com.example.core.preferences.UserPreferencesDataStore
import com.example.data.local.JiaDatabase
import com.example.data.repository.FirestoreAcademyRepository
import com.example.data.repository.JiaAiRepository
import com.example.data.repository.attemptAutoSignIn
import com.example.data.repository.signOut
import com.example.domain.model.Department
import com.example.domain.model.QuizExam
import com.example.ui.auth.AuthScreen
import com.example.ui.components.AnimatedSplashScreen
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.CourseDetailScreen
import com.example.ui.screens.CoursesHubScreen
import com.example.ui.screens.FormationsSubTab
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.JiaAiScreen
import com.example.ui.screens.PracticalLabScreen
import com.example.ui.screens.PrivacyPolicyScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuizRunnerScreen
import com.example.ui.theme.JiaTheme
import com.example.ui.viewmodel.AcademyViewModel
import com.example.ui.viewmodel.JiaAiViewModel
import com.example.ui.viewmodel.UiState
import com.example.data.curriculum.AcademyCatalog
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable

@Serializable
sealed interface JiaRoute

@Serializable
data object HomeRoute : JiaRoute

@Serializable
data object FormationsRoute : JiaRoute

@Serializable
data object LabRoute : JiaRoute

@Serializable
data object AiRoute : JiaRoute

@Serializable
data object ProfileRoute : JiaRoute

@Serializable
data class CourseDetailRoute(val courseId: String) : JiaRoute

@Serializable
data class QuizRunnerRoute(val quizId: String) : JiaRoute

@Serializable
data object AdminPanelRoute : JiaRoute

@Serializable
data object PrivacyPolicyRoute : JiaRoute

private data class NavTabItem(
    val label: String,
    val icon: ImageVector,
    val route: JiaRoute,
    val tag: String
)

@Composable
fun JiaApp() {
    val context = LocalContext.current
    val appContext = context.applicationContext as Application
    val prefs = remember(appContext) { UserPreferencesDataStore(appContext) }
    val darkOverride by prefs.isDarkModeOverride.collectAsStateWithLifecycle(initialValue = null)
    val isDarkThemeActive = darkOverride ?: isSystemInDarkTheme()

    val credentialManager = remember(context) { CredentialManager.create(context) }
    val scope = rememberCoroutineScope()

    var showSplash by rememberSaveable { mutableStateOf(true) }
    var showAuthPrivacyPolicy by rememberSaveable { mutableStateOf(false) }
    var currentUserId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        withContext(Dispatchers.Default) {
            AcademyCatalog.builtInCourses
            AcademyCatalog.builtInQuizzes
            AcademyCatalog.builtInLibrary
            AcademyCatalog.practicalLabs
            AcademyCatalog.glossary
            AcademyCatalog.badges
        }
        withContext(Dispatchers.IO) {
            JiaDatabase.getInstance(appContext).jiaDao()
        }
    }

    DisposableEffect(Unit) {
        currentUserId = Firebase.auth.currentUser?.uid
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUserId = auth.currentUser?.uid
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    LaunchedEffect(showSplash, currentUserId, showAuthPrivacyPolicy) {
        if (!showSplash && currentUserId == null && !showAuthPrivacyPolicy) {
            delay(350L)
            attemptAutoSignIn(
                context = context,
                credentialManager = credentialManager,
                onAuthSuccess = { currentUserId = Firebase.auth.currentUser?.uid },
                onUnauthenticated = { currentUserId = Firebase.auth.currentUser?.uid },
                scope = scope
            )
        }
    }

    JiaTheme(darkTheme = isDarkThemeActive) {
        when {
            showSplash -> {
                AnimatedSplashScreen(onFinished = { showSplash = false })
            }
            currentUserId == null && showAuthPrivacyPolicy -> {
                PrivacyPolicyScreen(
                    onBack = { showAuthPrivacyPolicy = false }
                )
            }
            currentUserId == null -> {
                AuthScreen(
                    onAuthSuccess = {
                        showAuthPrivacyPolicy = false
                        currentUserId = Firebase.auth.currentUser?.uid
                    },
                    onOpenPrivacyPolicy = { showAuthPrivacyPolicy = true }
                )
            }
            else -> {
                val uid = currentUserId!!
                key(uid) {
                    AuthenticatedAcademyShell(
                        uid = uid,
                        appContext = appContext,
                        prefs = prefs,
                        credentialManager = credentialManager,
                        isDarkThemeActive = isDarkThemeActive
                    )
                }
            }
        }
    }
}

@Composable
private fun AuthenticatedAcademyShell(
    uid: String,
    appContext: Application,
    prefs: UserPreferencesDataStore,
    credentialManager: CredentialManager,
    isDarkThemeActive: Boolean
) {
    val sharedNetworkMonitor = remember(appContext) { NetworkMonitor(appContext) }
    val sharedDao = remember(appContext) { JiaDatabase.getInstance(appContext).jiaDao() }

    val academyVm: AcademyViewModel = viewModel(
        key = "academy_$uid",
        factory = viewModelFactory {
            initializer {
                val db = FirebaseFirestore.getInstance(appContext.getString(R.string.firestore_database_id))
                val firestoreRepo = FirestoreAcademyRepository(db)
                AcademyViewModel(
                    firestoreRepo = firestoreRepo,
                    jiaDao = sharedDao,
                    prefs = prefs,
                    networkMonitor = sharedNetworkMonitor,
                    currentUserId = uid
                )
            }
        }
    )

    val aiVm: JiaAiViewModel = viewModel(
        key = "ai_$uid",
        factory = viewModelFactory {
            initializer {
                JiaAiViewModel(
                    aiRepo = JiaAiRepository(),
                    jiaDao = sharedDao,
                    networkMonitor = sharedNetworkMonitor,
                    prefs = prefs,
                    currentUserId = uid
                )
            }
        }
    )

    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val profileState by academyVm.profileState.collectAsStateWithLifecycle()
    val allCourses by academyVm.allCourses.collectAsStateWithLifecycle()
    val allQuizzes by academyVm.allQuizzes.collectAsStateWithLifecycle()
    val allLibraryDocs by academyVm.allLibraryDocs.collectAsStateWithLifecycle()
    val announcements by academyVm.announcements.collectAsStateWithLifecycle()
    val quizHistory by academyVm.quizHistory.collectAsStateWithLifecycle()
    val tpProgressMap by academyVm.tpProgressMap.collectAsStateWithLifecycle()
    val offlineResources by academyVm.offlineResources.collectAsStateWithLifecycle()
    val isOnline by academyVm.isOnline.collectAsStateWithLifecycle()
    val isAdmin by academyVm.isAdmin.collectAsStateWithLifecycle()
    val localAvatarUri by academyVm.localAvatarUri.collectAsStateWithLifecycle()
    val readChaptersMap by academyVm.readChaptersMap.collectAsStateWithLifecycle()
    val statusBanner by academyVm.statusBanner.collectAsStateWithLifecycle()
    val cloudCourseDtos by academyVm.cloudCourseDtos.collectAsStateWithLifecycle()
    val cloudLibraryDtos by academyVm.cloudLibraryDtos.collectAsStateWithLifecycle()
    val adminUsers by academyVm.adminUsers.collectAsStateWithLifecycle()

    val aiMessages by aiVm.messages.collectAsStateWithLifecycle()
    val aiGenState by aiVm.genState.collectAsStateWithLifecycle()
    val aiQuizGenState by aiVm.quizGenState.collectAsStateWithLifecycle()
    val aiLearnerLevel by aiVm.learnerLevel.collectAsStateWithLifecycle()

    var selectedDepartment by remember { mutableStateOf<Department?>(null) }
    var selectedSchoolTrack by remember { mutableStateOf(Department.H4) }
    var formationsSubTab by remember { mutableStateOf(FormationsSubTab.COURS) }
    var pendingAiQuiz by remember { mutableStateOf<QuizExam?>(null) }

    LaunchedEffect(statusBanner) {
        val msg = statusBanner
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            academyVm.clearStatusBanner()
        }
    }

    val navItems = remember {
        listOf(
            NavTabItem("Accueil", Icons.Rounded.Home, HomeRoute, "nav_home"),
            NavTabItem("Formations", Icons.Rounded.School, FormationsRoute, "nav_formations"),
            NavTabItem("Laboratoire", Icons.Rounded.Science, LabRoute, "nav_lab"),
            NavTabItem("JIA AI", Icons.Rounded.AutoAwesome, AiRoute, "nav_ai"),
            NavTabItem("Profil", Icons.Rounded.Person, ProfileRoute, "nav_profile")
        )
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDest = backStackEntry?.destination
    val isTopLevelTab = currentDest?.let { dest ->
        dest.hasRoute<HomeRoute>() ||
            dest.hasRoute<FormationsRoute>() ||
            dest.hasRoute<LabRoute>() ||
            dest.hasRoute<AiRoute>() ||
            dest.hasRoute<ProfileRoute>()
    } ?: true

    fun navigateToTab(route: JiaRoute) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val offlineIds = remember(offlineResources) { offlineResources.map { it.id }.toSet() }
    val profile = (profileState as? UiState.Success)?.data
    val completedCourseIds = profile?.completedCourseIds.orEmpty()
    val favoriteCourseIds = profile?.favoriteCourseIds.orEmpty()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (isTopLevelTab && !useRail) {
                    NavigationBar {
                        navItems.forEach { item ->
                            val selected = currentDest?.hasRoute(item.route::class) == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(item.route) },
                                icon = { Icon(item.icon, contentDescription = item.label) },
                                label = { Text(item.label, maxLines = 1) },
                                modifier = Modifier.testTag(item.tag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isTopLevelTab && useRail) {
                    NavigationRail {
                        navItems.forEach { item ->
                            val selected = currentDest?.hasRoute(item.route::class) == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(item.route) },
                                icon = { Icon(item.icon, contentDescription = item.label) },
                                label = { Text(item.label, maxLines = 1) },
                                modifier = Modifier.testTag(item.tag)
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.weight(1f).fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = HomeRoute,
                        modifier = Modifier
                            .widthIn(max = 920.dp)
                            .fillMaxSize()
                    ) {
                        composable<HomeRoute> {
                            HomeDashboardScreen(
                                profileState = profileState,
                                allCourses = allCourses,
                                quizHistory = quizHistory,
                                announcements = announcements,
                                isOnline = isOnline,
                                isAdmin = isAdmin,
                                localAvatarUri = localAvatarUri,
                                onOpenDepartment = { dept ->
                                    when (dept) {
                                        Department.H3, Department.H4, Department.H5 -> {
                                            selectedDepartment = null
                                            selectedSchoolTrack = dept
                                            formationsSubTab = FormationsSubTab.SCOLAIRE
                                        }
                                        else -> {
                                            selectedDepartment = dept
                                            formationsSubTab = FormationsSubTab.COURS
                                        }
                                    }
                                    navigateToTab(FormationsRoute)
                                },
                                onOpenCourse = { course ->
                                    academyVm.markCourseOpened(course.id)
                                    navController.navigate(CourseDetailRoute(course.id))
                                },
                                onOpenQuizzes = {
                                    formationsSubTab = FormationsSubTab.QUIZ
                                    navigateToTab(FormationsRoute)
                                },
                                onOpenLibrary = {
                                    formationsSubTab = FormationsSubTab.BIBLIOTHEQUE
                                    navigateToTab(FormationsRoute)
                                },
                                onOpenAdmin = {
                                    navController.navigate(AdminPanelRoute)
                                },
                                onUpdateDailyGoal = { minutes ->
                                    academyVm.updateDailyGoal(minutes)
                                }
                            )
                        }

                        composable<FormationsRoute> {
                            CoursesHubScreen(
                                allCourses = allCourses,
                                allQuizzes = allQuizzes,
                                allLibraryDocs = allLibraryDocs,
                                completedCourseIds = completedCourseIds,
                                favoriteCourseIds = favoriteCourseIds,
                                readChaptersMap = readChaptersMap,
                                quizHistory = quizHistory,
                                offlineResourceIds = offlineIds,
                                selectedDepartment = selectedDepartment,
                                initialSubTab = formationsSubTab,
                                initialSchoolTrack = selectedSchoolTrack,
                                onSelectDepartment = { selectedDepartment = it },
                                onOpenCourse = { course ->
                                    academyVm.markCourseOpened(course.id)
                                    navController.navigate(CourseDetailRoute(course.id))
                                },
                                onStartQuiz = { quiz ->
                                    navController.navigate(QuizRunnerRoute(quiz.id))
                                },
                                onSaveLibraryOffline = { doc ->
                                    academyVm.saveLibraryDocOffline(doc)
                                }
                            )
                        }

                        composable<LabRoute> {
                            PracticalLabScreen(
                                tpProgressMap = tpProgressMap,
                                onToggleTpStep = { tpId, stepKey, totalSteps ->
                                    academyVm.toggleTpStep(tpId, stepKey, totalSteps)
                                }
                            )
                        }

                        composable<AiRoute> {
                            JiaAiScreen(
                                messages = aiMessages,
                                genState = aiGenState,
                                quizGenState = aiQuizGenState,
                                isOnline = isOnline,
                                learnerLevel = aiLearnerLevel,
                                onSelectLevel = { aiVm.setLearnerLevel(it) },
                                onSendMessage = { prompt, mode -> aiVm.sendMessage(prompt, mode) },
                                onGenerateAiQuiz = { topic -> aiVm.generateAiQuiz(topic) },
                                onDismissAiQuiz = { aiVm.dismissQuizGen() },
                                onLaunchGeneratedQuiz = { generatedQuiz ->
                                    pendingAiQuiz = generatedQuiz
                                    navController.navigate(QuizRunnerRoute(generatedQuiz.id))
                                },
                                onClearHistory = { aiVm.clearHistory() }
                            )
                        }

                        composable<ProfileRoute> {
                            ProfileScreen(
                                profileState = profileState,
                                allCourses = allCourses,
                                quizHistory = quizHistory,
                                offlineResources = offlineResources,
                                isDarkThemeActive = isDarkThemeActive,
                                isAdmin = isAdmin,
                                localAvatarUri = localAvatarUri,
                                onSetLocalAvatarUri = { academyVm.setLocalAvatarUri(it) },
                                onToggleTheme = { academyVm.toggleDarkMode(it) },
                                onUpdateTrack = { academyVm.updateTrack(it) },
                                onOpenCourse = { course ->
                                    academyVm.markCourseOpened(course.id)
                                    navController.navigate(CourseDetailRoute(course.id))
                                },
                                onRemoveOffline = { id -> academyVm.removeOfflineResource(id) },
                                onOpenAdmin = { navController.navigate(AdminPanelRoute) },
                                onOpenPrivacyPolicy = { navController.navigate(PrivacyPolicyRoute) },
                                onSignOut = {
                                    signOut(
                                        credentialManager = credentialManager,
                                        scope = scope
                                    )
                                }
                            )
                        }

                        composable<CourseDetailRoute> { entry ->
                            val route = entry.toRoute<CourseDetailRoute>()
                            val course = allCourses.find { it.id == route.courseId }
                            when {
                                course != null -> {
                                    val lastScore = course.embeddedQuiz?.let { eq ->
                                        quizHistory.filter { it.quizId == eq.id }.maxOfOrNull { it.score.toInt() }
                                    }
                                    CourseDetailScreen(
                                        course = course,
                                        isCompleted = course.id in completedCourseIds,
                                        isFavorite = course.id in favoriteCourseIds,
                                        isSavedOffline = course.id in offlineIds,
                                        readChapters = readChaptersMap[course.id].orEmpty(),
                                        lastQuizScore = lastScore,
                                        onToggleFavorite = { academyVm.toggleFavoriteCourse(course.id) },
                                        onSaveOffline = { academyVm.saveCourseOffline(course) },
                                        onToggleChapterRead = { ch -> academyVm.toggleChapterRead(course.id, ch) },
                                        onStartQuiz = { quiz -> navController.navigate(QuizRunnerRoute(quiz.id)) },
                                        onMarkCompleted = { academyVm.completeCourse(course) },
                                        onBack = { navController.popBackStack() }
                                    )
                                }
                                allCourses.isEmpty() -> {
                                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        CircularProgressIndicator()
                                    }
                                }
                                else -> {
                                    LaunchedEffect(route.courseId) {
                                        navController.popBackStack()
                                    }
                                }
                            }
                        }

                        composable<QuizRunnerRoute> { entry ->
                            val route = entry.toRoute<QuizRunnerRoute>()
                            val quiz = allQuizzes.find { it.id == route.quizId }
                                ?: allCourses.mapNotNull { it.embeddedQuiz }.find { it.id == route.quizId }
                                ?: pendingAiQuiz?.takeIf { it.id == route.quizId }
                            when {
                                quiz != null -> {
                                    QuizRunnerScreen(
                                        quiz = quiz,
                                        onSubmitScore = { pct, correct, sec, weak ->
                                            academyVm.submitQuizResult(quiz, pct, correct, sec, weak)
                                        },
                                        onBack = { navController.popBackStack() }
                                    )
                                }
                                allQuizzes.isEmpty() && allCourses.isEmpty() -> {
                                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        CircularProgressIndicator()
                                    }
                                }
                                else -> {
                                    LaunchedEffect(route.quizId) {
                                        navController.popBackStack()
                                    }
                                }
                            }
                        }

                        composable<AdminPanelRoute> {
                            AdminPanelScreen(
                                cloudCourses = cloudCourseDtos,
                                cloudLibraryDocs = cloudLibraryDtos,
                                announcements = announcements,
                                adminUsers = adminUsers,
                                onLoadUsers = { academyVm.loadAdminUsers() },
                                onPublishCourse = { title, dept, level, subj, sum, content, dur ->
                                    academyVm.adminPublishCourse(title, dept, level, subj, sum, content, dur)
                                },
                                onDeleteCourse = { academyVm.adminDeleteCourse(it) },
                                onPublishLibraryDoc = { title, cat, lvl, type, sum, body ->
                                    academyVm.adminPublishLibraryDoc(title, cat, lvl, type, sum, body)
                                },
                                onDeleteLibraryDoc = { academyVm.adminDeleteLibraryDoc(it) },
                                onPublishQuiz = { title, dept, lvl, prompt, a, b, c, idx, exp ->
                                    academyVm.adminPublishQuiz(title, dept, lvl, prompt, a, b, c, idx, exp)
                                },
                                onPublishAnnouncement = { title, msg, prio ->
                                    academyVm.adminPublishAnnouncement(title, msg, prio)
                                },
                                onDeleteAnnouncement = { academyVm.adminDeleteAnnouncement(it) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable<PrivacyPolicyRoute> {
                            PrivacyPolicyScreen(
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
