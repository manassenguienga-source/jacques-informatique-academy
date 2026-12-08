package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DownloadDone
import androidx.compose.material.icons.rounded.Downloading
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.AcademyCatalog
import com.example.domain.model.AcademyCourse
import com.example.domain.model.CourseLevel
import com.example.domain.model.Department
import com.example.domain.model.LibraryResource
import com.example.domain.model.QuizExam
import com.example.domain.model.QuizResultDto
import com.example.ui.components.WarningBanner
import com.example.ui.theme.JiaSuccess
import com.example.ui.theme.JiaWarning

enum class FormationsSubTab(val label: String) {
    COURS("Départements"),
    SCOLAIRE("H3 • H4 • H5"),
    QUIZ("Quiz & Certifs"),
    BIBLIOTHEQUE("Bibliothèque")
}

@Composable
fun CoursesHubScreen(
    allCourses: List<AcademyCourse>,
    allQuizzes: List<QuizExam>,
    allLibraryDocs: List<LibraryResource>,
    completedCourseIds: List<String>,
    favoriteCourseIds: List<String> = emptyList(),
    readChaptersMap: Map<String, Set<Int>> = emptyMap(),
    quizHistory: List<QuizResultDto> = emptyList(),
    offlineResourceIds: Set<String>,
    selectedDepartment: Department?,
    initialSubTab: FormationsSubTab = FormationsSubTab.COURS,
    initialSchoolTrack: Department = Department.H4,
    onSelectDepartment: (Department?) -> Unit,
    onOpenCourse: (AcademyCourse) -> Unit,
    onStartQuiz: (QuizExam) -> Unit,
    onSaveLibraryOffline: (LibraryResource) -> Unit
) {
    var activeSubTab by remember(initialSubTab) { mutableStateOf(initialSubTab) }
    var selectedSchoolTrack by remember(initialSchoolTrack) { mutableStateOf(initialSchoolTrack) }
    var courseSearchQuery by remember { mutableStateOf("") }
    var selectedSubjectFilter by remember(selectedDepartment) { mutableStateOf("Toutes") }
    var selectedLevelFilter by remember { mutableStateOf<CourseLevel?>(null) }
    var favoritesOnly by remember { mutableStateOf(false) }

    var libraryQuery by remember { mutableStateOf("") }
    var selectedLibCategory by remember { mutableStateOf("Toutes") }
    var expandedDocId by remember { mutableStateOf<String?>(null) }
    var quizFilterMode by remember { mutableIntStateOf(0) } // 0: Examens & Certifs, 1: Quiz des cours

    val bestScoresByQuizId = remember(quizHistory) {
        quizHistory.groupBy { it.quizId }.mapValues { (_, attempts) ->
            attempts.maxOfOrNull { it.score.toInt() }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = activeSubTab.ordinal) {
            FormationsSubTab.entries.forEach { tab ->
                Tab(
                    selected = activeSubTab == tab,
                    onClick = { activeSubTab = tab },
                    text = { Text(tab.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    modifier = Modifier.testTag("formations_tab_${tab.name.lowercase()}")
                )
            }
        }

        when (activeSubTab) {
            FormationsSubTab.COURS -> {
                val deptBaseCourses = remember(selectedDepartment, allCourses) {
                    val nonSchool = allCourses.filter {
                        it.department != Department.H3 && it.department != Department.H4 && it.department != Department.H5
                    }
                    if (selectedDepartment == null) nonSchool
                    else allCourses.filter { it.department == selectedDepartment }
                }

                val availableSubjects = remember(deptBaseCourses) {
                    val distinct = deptBaseCourses.map { it.subjectCategory }.distinct()
                    if (distinct.size > 1) listOf("Toutes") + distinct else emptyList()
                }

                val filteredCourses = remember(
                    deptBaseCourses,
                    courseSearchQuery,
                    selectedSubjectFilter,
                    selectedLevelFilter,
                    favoritesOnly,
                    favoriteCourseIds
                ) {
                    val q = courseSearchQuery.trim().lowercase()
                    deptBaseCourses.filter { course ->
                        val matchesSubject = selectedSubjectFilter == "Toutes" || course.subjectCategory == selectedSubjectFilter
                        val matchesLevel = selectedLevelFilter == null || course.level == selectedLevelFilter
                        val matchesFav = !favoritesOnly || course.id in favoriteCourseIds
                        val matchesSearch = q.isBlank() ||
                            course.title.lowercase().contains(q) ||
                            course.summary.lowercase().contains(q) ||
                            course.subjectCategory.lowercase().contains(q) ||
                            course.department.title.lowercase().contains(q) ||
                            course.courseGlossary.any { it.term.lowercase().contains(q) }
                        matchesSubject && matchesLevel && matchesFav && matchesSearch
                    }
                }

                val completedInView = filteredCourses.count { it.id in completedCourseIds }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("formations_courses_list"),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Search bar
                    item {
                        OutlinedTextField(
                            value = courseSearchQuery,
                            onValueChange = { courseSearchQuery = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("formations_search_input"),
                            placeholder = { Text("Rechercher un module (Maintenance, C, Python, Cisco, Linux…)") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "Rechercher") },
                            trailingIcon = {
                                if (courseSearchQuery.isNotBlank()) {
                                    IconButton(onClick = { courseSearchQuery = "" }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Effacer recherche")
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp)
                        )
                    }

                    // Department chips
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            item {
                                FilterChip(
                                    selected = selectedDepartment == null,
                                    onClick = {
                                        selectedSubjectFilter = "Toutes"
                                        onSelectDepartment(null)
                                    },
                                    label = { Text("Tous") },
                                    modifier = Modifier.testTag("dept_chip_all")
                                )
                            }
                            items(
                                listOf(
                                    Department.MAINTENANCE,
                                    Department.OS,
                                    Department.RESEAUX,
                                    Department.PROGRAMMATION,
                                    Department.CYBERSECURITE
                                )
                            ) { dept ->
                                FilterChip(
                                    selected = selectedDepartment == dept,
                                    onClick = {
                                        selectedSubjectFilter = "Toutes"
                                        onSelectDepartment(dept)
                                    },
                                    label = { Text(dept.shortLabel) },
                                    modifier = Modifier.testTag("dept_chip_${dept.name.lowercase()}")
                                )
                            }
                        }
                    }

                    // Subject / Matière chips when relevant
                    if (availableSubjects.isNotEmpty()) {
                        item {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(availableSubjects) { subj ->
                                    FilterChip(
                                        selected = selectedSubjectFilter == subj,
                                        onClick = { selectedSubjectFilter = subj },
                                        label = { Text(subj) },
                                        modifier = Modifier.testTag("subject_chip_${subj.lowercase().replace(" ", "_")}")
                                    )
                                }
                            }
                        }
                    }

                    // Progressive Level & Favorites chips
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            item {
                                FilterChip(
                                    selected = selectedLevelFilter == null && !favoritesOnly,
                                    onClick = {
                                        selectedLevelFilter = null
                                        favoritesOnly = false
                                    },
                                    label = { Text("Tous niveaux") },
                                    modifier = Modifier.testTag("level_chip_all")
                                )
                            }
                            items(
                                listOf(
                                    CourseLevel.DEBUTANT,
                                    CourseLevel.INTERMEDIAIRE,
                                    CourseLevel.AVANCE
                                )
                            ) { lvl ->
                                FilterChip(
                                    selected = selectedLevelFilter == lvl,
                                    onClick = {
                                        selectedLevelFilter = if (selectedLevelFilter == lvl) null else lvl
                                    },
                                    label = { Text(lvl.label) },
                                    modifier = Modifier.testTag("level_chip_${lvl.name.lowercase()}")
                                )
                            }
                            item {
                                FilterChip(
                                    selected = favoritesOnly,
                                    onClick = { favoritesOnly = !favoritesOnly },
                                    label = { Text("Favoris (${favoriteCourseIds.size})") },
                                    leadingIcon = {
                                        Icon(
                                            Icons.Rounded.Bookmark,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    },
                                    modifier = Modifier.testTag("filter_favorites_chip")
                                )
                            }
                        }
                    }

                    // Summary stats header
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${filteredCourses.size} formation(s) disponible(s)",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = "$completedInView/${filteredCourses.size} validée(s)",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    if (filteredCourses.isEmpty()) {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Text(
                                    text = "Aucun cours ne correspond aux filtres sélectionnés. Réinitialisez un filtre pour afficher les formations.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    } else {
                        items(filteredCourses, key = { it.id }) { course ->
                            RichFormationCourseCard(
                                course = course,
                                isCompleted = course.id in completedCourseIds,
                                isFavorite = course.id in favoriteCourseIds,
                                isSavedOffline = course.id in offlineResourceIds,
                                readChaptersCount = readChaptersMap[course.id]?.size ?: 0,
                                quizBestScore = course.embeddedQuiz?.let { bestScoresByQuizId[it.id] },
                                onClick = { onOpenCourse(course) }
                            )
                        }
                    }
                }
            }

            FormationsSubTab.SCOLAIRE -> {
                val schoolCourses = remember(selectedSchoolTrack, allCourses) {
                    allCourses.filter {
                        it.department == selectedSchoolTrack || it.level.name == selectedSchoolTrack.name
                    }
                }
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Text("Espaces scolaires techniques Congo-Brazzaville", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(6.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(listOf(Department.H3, Department.H4, Department.H5)) { track ->
                                FilterChip(
                                    selected = selectedSchoolTrack == track,
                                    onClick = { selectedSchoolTrack = track },
                                    label = { Text(track.title) },
                                    modifier = Modifier.testTag("school_chip_${track.name.lowercase()}")
                                )
                            }
                        }
                    }
                    item {
                        WarningBanner(text = stringResource(R.string.official_curriculum_notice))
                    }
                    items(schoolCourses, key = { it.id }) { course ->
                        RichFormationCourseCard(
                            course = course,
                            isCompleted = course.id in completedCourseIds,
                            isFavorite = course.id in favoriteCourseIds,
                            isSavedOffline = course.id in offlineResourceIds,
                            readChaptersCount = readChaptersMap[course.id]?.size ?: 0,
                            quizBestScore = course.embeddedQuiz?.let { bestScoresByQuizId[it.id] },
                            onClick = { onOpenCourse(course) }
                        )
                    }
                }
            }

            FormationsSubTab.QUIZ -> {
                val embeddedCourseQuizzes = remember(allCourses) {
                    allCourses.mapNotNull { it.embeddedQuiz }
                }
                val displayedQuizzes = if (quizFilterMode == 0) allQuizzes else embeddedCourseQuizzes

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        WarningBanner(text = stringResource(R.string.cert_disclaimer))
                        Spacer(modifier = Modifier.height(8.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            item {
                                FilterChip(
                                    selected = quizFilterMode == 0,
                                    onClick = { quizFilterMode = 0 },
                                    label = { Text("Examens & Certifs (${allQuizzes.size})") },
                                    modifier = Modifier.testTag("quiz_filter_exams")
                                )
                            }
                            item {
                                FilterChip(
                                    selected = quizFilterMode == 1,
                                    onClick = { quizFilterMode = 1 },
                                    label = { Text("Quiz de cours (${embeddedCourseQuizzes.size})") },
                                    modifier = Modifier.testTag("quiz_filter_courses")
                                )
                            }
                        }
                    }
                    items(displayedQuizzes, key = { it.id }) { quiz ->
                        val best = bestScoresByQuizId[quiz.id]
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onStartQuiz(quiz) }
                                .testTag("quiz_card_${quiz.id}"),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        if (quiz.isCertificationPrep) {
                                            Icon(
                                                Icons.Rounded.Verified,
                                                contentDescription = "Préparation certification",
                                                tint = MaterialTheme.colorScheme.secondary
                                            )
                                        } else {
                                            Icon(
                                                Icons.Rounded.Quiz,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.secondary
                                            )
                                        }
                                        Text(quiz.title, style = MaterialTheme.typography.titleMedium)
                                    }
                                    if (best != null) {
                                        Surface(
                                            color = JiaSuccess.copy(alpha = 0.16f),
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text(
                                                text = "Meilleur : $best%",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = JiaSuccess,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                                Text(
                                    text = "${quiz.department.shortLabel} • ${quiz.level.label} • ${quiz.questions.size} questions • ${quiz.timeLimitMinutes} min",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (quiz.certificationLabel.isNotBlank()) {
                                    Text(
                                        text = quiz.certificationLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            FormationsSubTab.BIBLIOTHEQUE -> {
                var libTab by remember { mutableIntStateOf(0) }
                val categories = remember(allLibraryDocs) {
                    listOf("Toutes") + allLibraryDocs.map { it.category }.distinct()
                }
                val filteredDocs = remember(libraryQuery, selectedLibCategory, allLibraryDocs) {
                    val q = libraryQuery.trim().lowercase()
                    allLibraryDocs.filter { doc ->
                        (selectedLibCategory == "Toutes" || doc.category == selectedLibCategory) &&
                            (q.isBlank() || doc.title.lowercase().contains(q) || doc.summary.lowercase().contains(q))
                    }
                }
                val filteredGlossary = remember(libraryQuery) {
                    val q = libraryQuery.trim().lowercase()
                    AcademyCatalog.glossary.filter {
                        q.isBlank() || it.term.lowercase().contains(q) || it.definition.lowercase().contains(q)
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        OutlinedTextField(
                            value = libraryQuery,
                            onValueChange = { libraryQuery = it },
                            modifier = Modifier.fillMaxWidth().testTag("library_search_input"),
                            placeholder = { Text("Rechercher fiche, guide, glossaire…") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            trailingIcon = {
                                if (libraryQuery.isNotBlank()) {
                                    IconButton(onClick = { libraryQuery = "" }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Effacer recherche")
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            item {
                                FilterChip(selected = libTab == 0, onClick = { libTab = 0 }, label = { Text("Documents & Fiches") })
                            }
                            item {
                                FilterChip(selected = libTab == 1, onClick = { libTab = 1 }, label = { Text("Glossaire IT") })
                            }
                        }
                    }

                    if (libTab == 0) {
                        item {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(categories) { cat ->
                                    FilterChip(
                                        selected = selectedLibCategory == cat,
                                        onClick = { selectedLibCategory = cat },
                                        label = { Text(cat) }
                                    )
                                }
                            }
                        }
                        items(filteredDocs, key = { it.id }) { doc ->
                            val isSaved = doc.id in offlineResourceIds
                            val isExpanded = expandedDocId == doc.id
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { expandedDocId = if (isExpanded) null else doc.id },
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                "${doc.docType} • ${doc.category} • ${doc.level.label}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                            Text(doc.title, style = MaterialTheme.typography.titleMedium)
                                        }
                                        IconButton(onClick = { onSaveLibraryOffline(doc) }) {
                                            Icon(
                                                imageVector = if (isSaved) Icons.Rounded.DownloadDone else Icons.Rounded.Downloading,
                                                contentDescription = "Télécharger hors connexion",
                                                tint = if (isSaved) JiaSuccess else MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                    Text(doc.summary, style = MaterialTheme.typography.bodySmall)
                                    if (isExpanded) {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(doc.content, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    } else {
                        items(filteredGlossary, key = { it.term }) { term ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("${term.term} (${term.category})", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
                                    Text(term.definition, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RichFormationCourseCard(
    course: AcademyCourse,
    isCompleted: Boolean,
    isFavorite: Boolean,
    isSavedOffline: Boolean,
    readChaptersCount: Int,
    quizBestScore: Int?,
    onClick: () -> Unit
) {
    val totalChapters = course.chapters.size
    val progress = when {
        isCompleted -> 1f
        totalChapters > 0 -> (readChaptersCount.toFloat() / totalChapters.toFloat()).coerceIn(0f, 1f)
        else -> 0f
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("course_card_${course.id}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, if (isCompleted) JiaSuccess.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = course.level.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                    Text(
                        text = "${course.subjectCategory} • ${course.durationMinutes} min",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    if (isFavorite) {
                        Icon(
                            Icons.Rounded.Bookmark,
                            contentDescription = "Cours en favoris",
                            tint = JiaWarning,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    if (isSavedOffline) {
                        Icon(
                            Icons.Rounded.DownloadDone,
                            contentDescription = "Disponible hors ligne",
                            tint = JiaSuccess,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    if (isCompleted) {
                        Icon(
                            Icons.Rounded.CheckCircle,
                            contentDescription = "Cours terminé",
                            tint = JiaSuccess,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Text(course.title, style = MaterialTheme.typography.titleMedium)

            Text(
                text = course.summary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (totalChapters > 0) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(14.dp), tint = MaterialTheme.colorScheme.secondary)
                        Text(
                            text = "$readChaptersCount/$totalChapters chap.",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                course.embeddedQuiz?.let { eq ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(14.dp), tint = MaterialTheme.colorScheme.secondary)
                        Text(
                            text = if (quizBestScore != null) "Quiz ${eq.questions.size}Q ($quizBestScore%)" else "Quiz ${eq.questions.size}Q",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (quizBestScore != null) JiaSuccess else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (totalChapters > 0 || isCompleted) {
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(4.dp))
                )
            }
        }
    }
}
