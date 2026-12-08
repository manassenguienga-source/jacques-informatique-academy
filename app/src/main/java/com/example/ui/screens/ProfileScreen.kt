package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.curriculum.AcademyCatalog
import com.example.data.local.OfflineResourceEntity
import com.example.domain.model.AcademyCourse
import com.example.domain.model.QuizResultDto
import com.example.domain.model.UserProfileDto
import com.example.ui.theme.JiaCyan
import com.example.ui.theme.JiaSuccess
import com.example.ui.theme.JiaWarning
import com.example.ui.viewmodel.UiState

@Composable
fun ProfileScreen(
    profileState: UiState<UserProfileDto>,
    allCourses: List<AcademyCourse>,
    quizHistory: List<QuizResultDto>,
    offlineResources: List<OfflineResourceEntity>,
    isDarkThemeActive: Boolean,
    isAdmin: Boolean,
    localAvatarUri: String?,
    onSetLocalAvatarUri: (String?) -> Unit,
    onToggleTheme: (Boolean) -> Unit,
    onUpdateTrack: (String) -> Unit,
    onOpenCourse: (AcademyCourse) -> Unit,
    onRemoveOffline: (String) -> Unit,
    onOpenAdmin: () -> Unit,
    onOpenPrivacyPolicy: () -> Unit,
    onSignOut: () -> Unit
) {
    val profile = (profileState as? UiState.Success)?.data
    var selectedOfflineDoc by remember { mutableStateOf<OfflineResourceEntity?>(null) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            onSetLocalAvatarUri(uri.toString())
        }
    }

    val favoriteCourses = remember(profile?.favoriteCourseIds, allCourses) {
        val favIds = profile?.favoriteCourseIds.orEmpty()
        allCourses.filter { it.id in favIds }
    }

    val weakTopicsSummary = remember(quizHistory) {
        quizHistory.flatMap { it.weakTopics }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(5)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Profile Header
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.BottomEnd,
                            modifier = Modifier
                                .size(68.dp)
                                .clip(CircleShape)
                                .clickable {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                }
                                .testTag("profile_avatar_picker")
                        ) {
                            val avatar = localAvatarUri ?: profile?.photoUrl
                            if (!avatar.isNullOrBlank()) {
                                AsyncImage(
                                    model = avatar,
                                    contentDescription = "Photo de profil",
                                    modifier = Modifier
                                        .size(68.dp)
                                        .clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Surface(
                                    modifier = Modifier.size(68.dp),
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.primaryContainer
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = (profile?.displayName?.firstOrNull() ?: 'J').uppercase(),
                                            style = MaterialTheme.typography.headlineMedium
                                        )
                                    }
                                }
                            }
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(26.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Rounded.PhotoCamera,
                                        contentDescription = "Changer la photo",
                                        modifier = Modifier.size(15.dp),
                                        tint = MaterialTheme.colorScheme.onSecondary
                                    )
                                }
                            }
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(profile?.displayName ?: "Apprenant JIA", style = MaterialTheme.typography.titleLarge)
                            Text(
                                "${profile?.levelName ?: "Apprenti Tech"} • ${profile?.xp ?: 0} XP",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                "Série / Parcours : ${profile?.track ?: "H4"} • ${profile?.completedCourseIds?.size ?: 0} cours terminés",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Text("Choisir ma filière / série :", style = MaterialTheme.typography.titleSmall)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(listOf("H3", "H4", "H5", "ETUDIANT", "TECHNICIEN", "PRO")) { tr ->
                            FilterChip(
                                selected = profile?.track == tr,
                                onClick = { onUpdateTrack(tr) },
                                label = { Text(tr) }
                            )
                        }
                    }
                }
            }
        }

        // Admin Entry if Authorized
        if (isAdmin) {
            item {
                Button(
                    onClick = onOpenAdmin,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("open_admin_panel_button")
                ) {
                    Icon(Icons.Rounded.AdminPanelSettings, contentDescription = null)
                    Spacer(modifier = Modifier.padding(4.dp))
                    Text("Ouvrir l'Espace Administrateur JIA")
                }
            }
        }

        // Badges & Rewards
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = JiaWarning)
                        Text("Badges & Récompenses", style = MaterialTheme.typography.titleMedium)
                    }
                    val earned = profile?.earnedBadges.orEmpty()
                    AcademyCatalog.badges.forEach { badge ->
                        val unlocked = badge.id in earned
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(badge.title, style = MaterialTheme.typography.titleSmall)
                                Text(badge.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Text(
                                text = if (unlocked) "Obtenu ✓" else "Verrouillé",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (unlocked) JiaSuccess else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Quiz History & Gap Analysis
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Résultats Quiz & Points à réviser", style = MaterialTheme.typography.titleMedium)
                    if (quizHistory.isEmpty()) {
                        Text("Aucun quiz terminé pour l'instant. Lancez une évaluation dans Formations > Quiz.", style = MaterialTheme.typography.bodySmall)
                    } else {
                        quizHistory.take(5).forEach { qr ->
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(qr.quizTitle, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                Text("${qr.score}% (${qr.correctCount}/${qr.totalQuestions})", style = MaterialTheme.typography.labelLarge, color = JiaCyan)
                            }
                        }
                        if (weakTopicsSummary.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Recommandations de révision :", style = MaterialTheme.typography.titleSmall)
                            weakTopicsSummary.forEach { (topic, count) ->
                                Text("• Revoir : $topic ($count erreur(s))", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }

        // Favorites
        if (favoriteCourses.isNotEmpty()) {
            item {
                Text("Mes Favoris (${favoriteCourses.size})", style = MaterialTheme.typography.titleMedium)
            }
            items(favoriteCourses, key = { it.id }) { fav ->
                CompactCourseCard(
                    course = fav,
                    isCompleted = fav.id in (profile?.completedCourseIds.orEmpty()),
                    onClick = { onOpenCourse(fav) }
                )
            }
        }

        // Offline Downloads
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Téléchargements Hors Connexion (${offlineResources.size})", style = MaterialTheme.typography.titleMedium)
                    if (offlineResources.isEmpty()) {
                        Text("Téléchargez des cours ou fiches pour les consulter sans Internet.", style = MaterialTheme.typography.bodySmall)
                    } else {
                        offlineResources.forEach { res ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { selectedOfflineDoc = res },
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(res.title, style = MaterialTheme.typography.titleSmall)
                                    Text("${res.resourceType} • ${res.category}", style = MaterialTheme.typography.labelSmall)
                                }
                                IconButton(onClick = { onRemoveOffline(res.id) }) {
                                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Supprimer hors ligne")
                                }
                            }
                        }
                    }
                }
            }
        }

        // Preferences, Privacy & Sign Out
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Icon(Icons.Rounded.DarkMode, contentDescription = null)
                            Text("Mode Sombre", style = MaterialTheme.typography.titleSmall)
                        }
                        Switch(
                            checked = isDarkThemeActive,
                            onCheckedChange = onToggleTheme,
                            modifier = Modifier.testTag("theme_switch")
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenPrivacyPolicy)
                            .padding(vertical = 8.dp)
                            .testTag("profile_privacy_policy_button"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Rounded.PrivacyTip, contentDescription = null, tint = JiaCyan)
                        Text("Politique de confidentialité & Sécurité", style = MaterialTheme.typography.titleSmall)
                    }

                    OutlinedButton(
                        onClick = onSignOut,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("sign_out_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Logout, contentDescription = null)
                        Spacer(modifier = Modifier.padding(4.dp))
                        Text("Se déconnecter")
                    }
                }
            }
        }
    }

    selectedOfflineDoc?.let { offlineDoc ->
        AlertDialog(
            onDismissRequest = { selectedOfflineDoc = null },
            title = { Text(offlineDoc.title) },
            text = {
                LazyColumn(modifier = Modifier.height(320.dp)) {
                    item { Text(offlineDoc.fullText, style = MaterialTheme.typography.bodySmall) }
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedOfflineDoc = null }) { Text("Fermer") }
            }
        )
    }
}
