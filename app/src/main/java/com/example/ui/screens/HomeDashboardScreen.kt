package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.automirrored.rounded.LibraryBooks
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Router
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.domain.model.AcademyCourse
import com.example.domain.model.AnnouncementDto
import com.example.domain.model.Department
import com.example.domain.model.QuizResultDto
import com.example.domain.model.UserProfileDto
import com.example.ui.components.JiaLogoBadge
import com.example.ui.components.NetworkStatusPill
import com.example.ui.theme.JiaCyan
import com.example.ui.theme.JiaElectricBlue
import com.example.ui.theme.JiaNightDeep
import com.example.ui.theme.JiaSuccess
import com.example.ui.theme.JiaWarning
import com.example.ui.theme.JiaWhite
import com.example.ui.viewmodel.UiState

@Composable
fun HomeDashboardScreen(
    profileState: UiState<UserProfileDto>,
    allCourses: List<AcademyCourse>,
    quizHistory: List<QuizResultDto>,
    announcements: List<AnnouncementDto>,
    isOnline: Boolean,
    isAdmin: Boolean,
    localAvatarUri: String?,
    onOpenDepartment: (Department) -> Unit,
    onOpenCourse: (AcademyCourse) -> Unit,
    onOpenQuizzes: () -> Unit,
    onOpenLibrary: () -> Unit,
    onOpenAdmin: () -> Unit,
    onUpdateDailyGoal: (Int) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    val profile = (profileState as? UiState.Success)?.data
    val completedIds = profile?.completedCourseIds.orEmpty()
    val recentIds = profile?.recentCourseIds.orEmpty()
    val totalCourses = allCourses.size.coerceAtLeast(1)
    val overallProgress = (completedIds.size.toFloat() / totalCourses.toFloat()).coerceIn(0f, 1f)
    val avgQuizScore = if (quizHistory.isNotEmpty()) {
        quizHistory.map { it.score }.average().toInt()
    } else 0

    val filteredSearchCourses = remember(searchQuery, allCourses) {
        if (searchQuery.isBlank()) emptyList()
        else {
            val q = searchQuery.trim().lowercase()
            allCourses.filter {
                it.title.lowercase().contains(q) ||
                    it.summary.lowercase().contains(q) ||
                    it.department.title.lowercase().contains(q) ||
                    it.subjectCategory.lowercase().contains(q)
            }
        }
    }

    val recentCourses = remember(recentIds, allCourses) {
        recentIds.mapNotNull { id -> allCourses.find { it.id == id } }.take(5)
    }

    val recommendedCourses = remember(profile?.track, completedIds, allCourses) {
        val track = profile?.track ?: "H4"
        allCourses
            .filter { it.id !in completedIds }
            .sortedByDescending { c ->
                when {
                    c.department.name == track -> 3
                    c.level.name == track -> 2
                    else -> 1
                }
            }
            .take(5)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("home_dashboard_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header: Logo JIA, User Info, Photo, Network Status
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    JiaLogoBadge(size = 46.dp, animatedGlow = false)
                    Column {
                        Text(
                            text = "Bonjour, ${profile?.displayName ?: "Apprenant"}",
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "${profile?.track ?: "H4"} • ${profile?.levelName ?: "Apprenti Tech"}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            NetworkStatusPill(isOnline = isOnline)
                        }
                    }
                }

                val avatarModel = localAvatarUri ?: profile?.photoUrl
                if (!avatarModel.isNullOrBlank()) {
                    AsyncImage(
                        model = avatarModel,
                        contentDescription = "Photo de profil",
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Surface(
                        modifier = Modifier.size(44.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = (profile?.displayName?.firstOrNull() ?: 'J').uppercase(),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
            }
        }

        // Hero Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(136.dp),
                shape = RoundedCornerShape(20.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(
                        model = R.drawable.img_hero_academy,
                        contentDescription = "Bannière Académie JIA",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(JiaNightDeep.copy(alpha = 0.92f), JiaNightDeep.copy(alpha = 0.45f))
                                )
                            )
                            .padding(16.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "JACQUES INFORMATIQUE ACADEMY",
                                style = MaterialTheme.typography.labelMedium,
                                color = JiaCyan
                            )
                            Text(
                                text = "Apprendre, pratiquer et maîtriser l'informatique.",
                                style = MaterialTheme.typography.titleMedium,
                                color = JiaWhite
                            )
                            Text(
                                text = "${profile?.xp ?: 0} XP • ${(overallProgress * 100).toInt()}% du parcours global",
                                style = MaterialTheme.typography.bodySmall,
                                color = JiaWhite.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }
        }

        // Search Bar
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("dashboard_search_input"),
                placeholder = { Text("Rechercher un cours, une panne, Linux, Cisco, H4…") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "Rechercher") },
                trailingIcon = {
                    if (searchQuery.isNotBlank()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Effacer recherche")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp)
            )
        }

        // Live Search Results
        if (searchQuery.isNotBlank()) {
            item {
                Text(
                    text = "Résultats (${filteredSearchCourses.size})",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            if (filteredSearchCourses.isEmpty()) {
                item {
                    Text(
                        text = "Aucun module ne correspond à « $searchQuery ».",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                items(filteredSearchCourses, key = { it.id }) { course ->
                    CompactCourseCard(
                        course = course,
                        isCompleted = course.id in completedIds,
                        onClick = { onOpenCourse(course) }
                    )
                }
            }
        }

        // Announcements from Admin
        if (announcements.isNotEmpty()) {
            item {
                val latest = announcements.first()
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            Icons.Rounded.Campaign,
                            contentDescription = "Annonce",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Column {
                            Text(
                                text = "[${latest.priority}] ${latest.title}",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = latest.message,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }

        // Progress, Completed, Quiz Score & Goals
        item {
            if (profileState is UiState.Loading) {
                Box(modifier = Modifier.fillMaxWidth().padding(12.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(modifier = Modifier.size(28.dp))
                }
            } else {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Tableau de bord & Objectifs", style = MaterialTheme.typography.titleMedium)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            StatPill(
                                label = "Cours terminés",
                                value = "${completedIds.size}/$totalCourses",
                                icon = Icons.Rounded.CheckCircle,
                                tint = JiaSuccess
                            )
                            StatPill(
                                label = "Moyenne Quiz",
                                value = if (quizHistory.isEmpty()) "—" else "$avgQuizScore%",
                                icon = Icons.Rounded.Quiz,
                                tint = JiaElectricBlue
                            )
                            StatPill(
                                label = "XP Total",
                                value = "${profile?.xp ?: 0}",
                                icon = Icons.Rounded.Star,
                                tint = JiaWarning
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Progression générale", style = MaterialTheme.typography.bodySmall)
                                Text("${(overallProgress * 100).toInt()}%", style = MaterialTheme.typography.labelLarge)
                            }
                            LinearProgressIndicator(
                                progress = { overallProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            )
                        }

                        val dailyGoal = (profile?.dailyGoalMinutes ?: 30L).toInt().coerceAtLeast(1)
                        val studied = (profile?.studyMinutesToday ?: 0L).toInt()
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Rounded.Flag, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.secondary)
                                    Text("Objectif du jour : $studied / $dailyGoal min", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(15, 30, 60).forEach { goalOption ->
                                    FilterChip(
                                        selected = dailyGoal == goalOption,
                                        onClick = { onUpdateDailyGoal(goalOption) },
                                        label = { Text("${goalOption}m") }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Quick Access Departments & Tools
        item {
            Text("Accès rapide aux départements", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            val quickCards = listOf(
                Triple("Maintenance PC", Icons.Rounded.Build) { onOpenDepartment(Department.MAINTENANCE) },
                Triple("Windows & Linux", Icons.Rounded.Computer) { onOpenDepartment(Department.OS) },
                Triple("Réseaux & Cisco", Icons.Rounded.Router) { onOpenDepartment(Department.RESEAUX) },
                Triple("Programmation", Icons.Rounded.Code) { onOpenDepartment(Department.PROGRAMMATION) },
                Triple("Série H3", Icons.Rounded.School) { onOpenDepartment(Department.H3) },
                Triple("Série H4", Icons.Rounded.School) { onOpenDepartment(Department.H4) },
                Triple("Série H5", Icons.Rounded.School) { onOpenDepartment(Department.H5) },
                Triple("Cybersécurité", Icons.Rounded.Security) { onOpenDepartment(Department.CYBERSECURITE) },
                Triple("Quiz & Certifs", Icons.Rounded.Quiz, onOpenQuizzes),
                Triple("Bibliothèque", Icons.AutoMirrored.Rounded.LibraryBooks, onOpenLibrary)
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                quickCards.chunked(2).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowItems.forEach { (title, icon, action) ->
                            QuickDeptTile(
                                title = title,
                                icon = icon,
                                onClick = action,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
                if (isAdmin) {
                    QuickDeptTile(
                        title = "Panneau Administration JIA",
                        icon = Icons.Rounded.AdminPanelSettings,
                        onClick = onOpenAdmin,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // Recently Viewed
        if (recentCourses.isNotEmpty()) {
            item {
                Text("Derniers cours consultés", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(recentCourses, key = { it.id }) { course ->
                        HorizontalCourseCard(
                            course = course,
                            isCompleted = course.id in completedIds,
                            onClick = { onOpenCourse(course) }
                        )
                    }
                }
            }
        }

        // Recommended Courses
        item {
            Text("Formations recommandées pour vous", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                recommendedCourses.forEach { course ->
                    CompactCourseCard(
                        course = course,
                        isCompleted = course.id in completedIds,
                        onClick = { onOpenCourse(course) }
                    )
                }
            }
        }
    }
}

@Composable
private fun StatPill(
    label: String,
    value: String,
    icon: ImageVector,
    tint: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(20.dp))
        Text(value, style = MaterialTheme.typography.titleMedium)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun QuickDeptTile(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag("quick_${title.lowercase().replace(" ", "_")}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(icon, contentDescription = title, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(22.dp))
            Text(title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
fun CompactCourseCard(
    course: AcademyCourse,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("course_card_${course.id}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${course.department.shortLabel} • ${course.level.label} • ${course.durationMinutes} min",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                if (isCompleted) {
                    Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = "Terminé",
                        tint = JiaSuccess,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Text(course.title, style = MaterialTheme.typography.titleMedium)
            Text(
                course.summary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun HorizontalCourseCard(
    course: AcademyCourse,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(235.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(course.department.shortLabel, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                if (isCompleted) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = "Terminé", tint = JiaSuccess, modifier = Modifier.size(16.dp))
                }
            }
            Text(course.title, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text("${course.durationMinutes} min", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
