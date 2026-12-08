package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.AnnouncementDto
import com.example.domain.model.CustomCourseDto
import com.example.domain.model.LibraryDocDto
import com.example.domain.model.UserProfileDto
import com.example.ui.components.WarningBanner

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPanelScreen(
    cloudCourses: List<CustomCourseDto>,
    cloudLibraryDocs: List<LibraryDocDto>,
    announcements: List<AnnouncementDto>,
    adminUsers: List<UserProfileDto>,
    onLoadUsers: () -> Unit,
    onPublishCourse: (title: String, dept: String, level: String, subjectType: String, summary: String, content: String, duration: Long) -> Unit,
    onDeleteCourse: (String) -> Unit,
    onPublishLibraryDoc: (title: String, category: String, level: String, docType: String, summary: String, body: String) -> Unit,
    onDeleteLibraryDoc: (String) -> Unit,
    onPublishQuiz: (title: String, dept: String, level: String, prompt: String, optA: String, optB: String, optC: String, correctIdx: Int, explanation: String) -> Unit,
    onPublishAnnouncement: (title: String, message: String, priority: String) -> Unit,
    onDeleteAnnouncement: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    var adminTab by remember { mutableIntStateOf(0) }

    LaunchedEffect(adminTab) {
        if (adminTab == 3) onLoadUsers()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Administration JIA", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("admin_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            TabRow(selectedTabIndex = adminTab) {
                Tab(selected = adminTab == 0, onClick = { adminTab = 0 }, text = { Text("Cours/H3-H5") })
                Tab(selected = adminTab == 1, onClick = { adminTab = 1 }, text = { Text("Docs/Quiz") })
                Tab(selected = adminTab == 2, onClick = { adminTab = 2 }, text = { Text("Annonces") })
                Tab(selected = adminTab == 3, onClick = { adminTab = 3 }, text = { Text("Stats/Users") })
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (adminTab) {
                    0 -> {
                        item {
                            WarningBanner(text = stringResource(R.string.official_curriculum_notice))
                        }
                        item {
                            var title by remember { mutableStateOf("") }
                            var dept by remember { mutableStateOf("H4") }
                            var level by remember { mutableStateOf("H4") }
                            var subjectType by remember { mutableStateOf("Matière technique") }
                            var summary by remember { mutableStateOf("") }
                            var content by remember { mutableStateOf("") }
                            var courseFormError by remember { mutableStateOf<String?>(null) }

                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("Ajouter un cours ou une matière H3/H4/H5", style = MaterialTheme.typography.titleMedium)
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        items(listOf("H3", "H4", "H5", "MAINTENANCE", "OS", "RESEAUX", "PROGRAMMATION", "CYBERSECURITE")) { d ->
                                            FilterChip(
                                                selected = dept == d,
                                                onClick = {
                                                    dept = d
                                                    if (d in listOf("H3", "H4", "H5")) level = d
                                                },
                                                label = { Text(d) }
                                            )
                                        }
                                    }
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        items(listOf("H3", "H4", "H5", "DEBUTANT", "INTERMEDIAIRE", "AVANCE")) { lvl ->
                                            FilterChip(
                                                selected = level == lvl,
                                                onClick = { level = lvl },
                                                label = { Text(lvl) }
                                            )
                                        }
                                    }
                                    OutlinedTextField(value = title, onValueChange = { title = it; courseFormError = null }, label = { Text("Titre du cours / matière") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = subjectType, onValueChange = { subjectType = it; courseFormError = null }, label = { Text("Type (Matière technique / générale / TP)") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = summary, onValueChange = { summary = it; courseFormError = null }, label = { Text("Résumé pédagogique") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = content, onValueChange = { content = it; courseFormError = null }, label = { Text("Contenu détaillé vérifié") }, minLines = 4, modifier = Modifier.fillMaxWidth())
                                    courseFormError?.let { err ->
                                        Text(err, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                                    }
                                    Button(
                                        onClick = {
                                            val t = title.trim()
                                            val s = summary.trim()
                                            val c = content.trim()
                                            when {
                                                t.length < 2 -> courseFormError = "Le titre doit contenir au moins 2 caractères."
                                                s.length < 2 -> courseFormError = "Le résumé pédagogique doit contenir au moins 2 caractères."
                                                c.length < 2 -> courseFormError = "Le contenu détaillé doit contenir au moins 2 caractères."
                                                else -> {
                                                    courseFormError = null
                                                    onPublishCourse(t, dept, level, subjectType.trim().ifBlank { "Matière technique" }, s, c, 40L)
                                                    title = ""; summary = ""; content = ""
                                                }
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth().testTag("admin_publish_course_button")
                                    ) {
                                        Text("Publier dans l'académie")
                                    }
                                }
                            }
                        }
                        item {
                            Text("Cours & matières publiés (${cloudCourses.size})", style = MaterialTheme.typography.titleSmall)
                        }
                        items(cloudCourses, key = { it.id }) { c ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("${c.department} • ${c.subjectType}", style = MaterialTheme.typography.labelSmall)
                                        Text(c.title, style = MaterialTheme.typography.titleSmall)
                                    }
                                    IconButton(onClick = { onDeleteCourse(c.id) }) {
                                        Icon(Icons.Rounded.Delete, contentDescription = "Supprimer")
                                    }
                                }
                            }
                        }
                    }

                    1 -> {
                        item {
                            var docTitle by remember { mutableStateOf("") }
                            var docCategory by remember { mutableStateOf("Réseaux") }
                            var docLevel by remember { mutableStateOf("INTERMEDIAIRE") }
                            var docSummary by remember { mutableStateOf("") }
                            var docBody by remember { mutableStateOf("") }
                            var docFormError by remember { mutableStateOf<String?>(null) }

                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("Ajouter un document à la bibliothèque", style = MaterialTheme.typography.titleMedium)
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        items(listOf("DEBUTANT", "INTERMEDIAIRE", "AVANCE")) { lvl ->
                                            FilterChip(selected = docLevel == lvl, onClick = { docLevel = lvl }, label = { Text(lvl) })
                                        }
                                    }
                                    OutlinedTextField(value = docTitle, onValueChange = { docTitle = it; docFormError = null }, label = { Text("Titre document") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = docCategory, onValueChange = { docCategory = it; docFormError = null }, label = { Text("Catégorie") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = docSummary, onValueChange = { docSummary = it; docFormError = null }, label = { Text("Résumé") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = docBody, onValueChange = { docBody = it; docFormError = null }, label = { Text("Contenu technique") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                                    docFormError?.let { err ->
                                        Text(err, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                                    }
                                    Button(
                                        onClick = {
                                            val t = docTitle.trim()
                                            val s = docSummary.trim()
                                            val b = docBody.trim()
                                            when {
                                                t.length < 2 -> docFormError = "Le titre du document doit contenir au moins 2 caractères."
                                                s.length < 2 -> docFormError = "Le résumé doit contenir au moins 2 caractères."
                                                b.length < 2 -> docFormError = "Le contenu technique doit contenir au moins 2 caractères."
                                                else -> {
                                                    docFormError = null
                                                    onPublishLibraryDoc(t, docCategory.trim().ifBlank { "Réseaux" }, docLevel, "Fiche technique", s, b)
                                                    docTitle = ""; docSummary = ""; docBody = ""
                                                }
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Publier le document")
                                    }
                                }
                            }
                        }
                        item {
                            var quizTitle by remember { mutableStateOf("") }
                            var quizDept by remember { mutableStateOf("H4") }
                            var quizLevel by remember { mutableStateOf("H4") }
                            var qPrompt by remember { mutableStateOf("") }
                            var optA by remember { mutableStateOf("") }
                            var optB by remember { mutableStateOf("") }
                            var optC by remember { mutableStateOf("") }
                            var correctIdx by remember { mutableIntStateOf(0) }
                            var explanation by remember { mutableStateOf("") }
                            var quizFormError by remember { mutableStateOf<String?>(null) }

                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("Créer un Quiz rapide", style = MaterialTheme.typography.titleMedium)
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        items(listOf("H3", "H4", "H5", "MAINTENANCE", "OS", "RESEAUX", "PROGRAMMATION", "CYBERSECURITE")) { d ->
                                            FilterChip(
                                                selected = quizDept == d,
                                                onClick = {
                                                    quizDept = d
                                                    if (d in listOf("H3", "H4", "H5")) quizLevel = d
                                                },
                                                label = { Text(d) }
                                            )
                                        }
                                    }
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        items(listOf("H3", "H4", "H5", "DEBUTANT", "INTERMEDIAIRE", "AVANCE")) { lvl ->
                                            FilterChip(selected = quizLevel == lvl, onClick = { quizLevel = lvl }, label = { Text(lvl) })
                                        }
                                    }
                                    OutlinedTextField(value = quizTitle, onValueChange = { quizTitle = it; quizFormError = null }, label = { Text("Titre du Quiz") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = qPrompt, onValueChange = { qPrompt = it; quizFormError = null }, label = { Text("Question") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = optA, onValueChange = { optA = it; quizFormError = null }, label = { Text("Choix A") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = optB, onValueChange = { optB = it; quizFormError = null }, label = { Text("Choix B") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = optC, onValueChange = { optC = it; quizFormError = null }, label = { Text("Choix C") }, modifier = Modifier.fillMaxWidth())
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        items(listOf("A" to 0, "B" to 1, "C" to 2)) { (lbl, i) ->
                                            FilterChip(selected = correctIdx == i, onClick = { correctIdx = i }, label = { Text("Bonne : $lbl") })
                                        }
                                    }
                                    OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Explication pédagogique") }, modifier = Modifier.fillMaxWidth())
                                    quizFormError?.let { err ->
                                        Text(err, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                                    }
                                    Button(
                                        onClick = {
                                            val t = quizTitle.trim()
                                            val q = qPrompt.trim()
                                            val a = optA.trim()
                                            val b = optB.trim()
                                            when {
                                                t.length < 2 -> quizFormError = "Le titre du quiz doit contenir au moins 2 caractères."
                                                q.length < 2 -> quizFormError = "La question doit contenir au moins 2 caractères."
                                                a.isBlank() || b.isBlank() -> quizFormError = "Les choix A et B sont obligatoires."
                                                else -> {
                                                    quizFormError = null
                                                    onPublishQuiz(t, quizDept, quizLevel, q, a, b, optC.trim().ifBlank { "Aucune" }, correctIdx, explanation.trim().ifBlank { "Voir le cours." })
                                                    quizTitle = ""; qPrompt = ""; optA = ""; optB = ""; optC = ""; explanation = ""
                                                }
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Publier le Quiz")
                                    }
                                }
                            }
                        }
                        items(cloudLibraryDocs, key = { it.id }) { doc ->
                            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(doc.title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                                    IconButton(onClick = { onDeleteLibraryDoc(doc.id) }) {
                                        Icon(Icons.Rounded.Delete, contentDescription = "Supprimer document")
                                    }
                                }
                            }
                        }
                    }

                    2 -> {
                        item {
                            var annTitle by remember { mutableStateOf("") }
                            var annMsg by remember { mutableStateOf("") }
                            var priority by remember { mutableStateOf("INFO") }
                            var annFormError by remember { mutableStateOf<String?>(null) }

                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("Publier une annonce officielle", style = MaterialTheme.typography.titleMedium)
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        items(listOf("INFO", "IMPORTANT", "URGENT")) { p ->
                                            FilterChip(selected = priority == p, onClick = { priority = p }, label = { Text(p) })
                                        }
                                    }
                                    OutlinedTextField(value = annTitle, onValueChange = { annTitle = it; annFormError = null }, label = { Text("Titre de l'annonce") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = annMsg, onValueChange = { annMsg = it; annFormError = null }, label = { Text("Message") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                                    annFormError?.let { err ->
                                        Text(err, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                                    }
                                    Button(
                                        onClick = {
                                            val t = annTitle.trim()
                                            val m = annMsg.trim()
                                            when {
                                                t.length < 2 -> annFormError = "Le titre de l'annonce doit contenir au moins 2 caractères."
                                                m.length < 2 -> annFormError = "Le message doit contenir au moins 2 caractères."
                                                else -> {
                                                    annFormError = null
                                                    onPublishAnnouncement(t, m, priority)
                                                    annTitle = ""; annMsg = ""
                                                }
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Publier l'annonce")
                                    }
                                }
                            }
                        }
                        items(announcements, key = { it.id }) { ann ->
                            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("[${ann.priority}] ${ann.title}", style = MaterialTheme.typography.titleSmall)
                                        Text(ann.message, style = MaterialTheme.typography.bodySmall)
                                    }
                                    IconButton(onClick = { onDeleteAnnouncement(ann.id) }) {
                                        Icon(Icons.Rounded.Delete, contentDescription = "Supprimer annonce")
                                    }
                                }
                            }
                        }
                    }

                    3 -> {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("Statistiques Académie", style = MaterialTheme.typography.titleMedium)
                                    Text("Apprenants inscrits : ${adminUsers.size}", style = MaterialTheme.typography.bodyMedium)
                                    Text("Cours Cloud publiés : ${cloudCourses.size}", style = MaterialTheme.typography.bodyMedium)
                                    Text("Documents Cloud : ${cloudLibraryDocs.size}", style = MaterialTheme.typography.bodyMedium)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text("XP cumulé : ${adminUsers.sumOf { it.xp }} XP", style = MaterialTheme.typography.labelLarge)
                                }
                            }
                        }
                        items(adminUsers, key = { it.userId }) { u ->
                            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(u.displayName, style = MaterialTheme.typography.titleSmall)
                                        Text("${u.track} • ${u.levelName} • ${u.completedCourseIds.size} cours", style = MaterialTheme.typography.bodySmall)
                                    }
                                    Text("${u.xp} XP", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
