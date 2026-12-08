package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DownloadDone
import androidx.compose.material.icons.rounded.Downloading
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Summarize
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.AcademyCourse
import com.example.domain.model.CourseDiagramType
import com.example.domain.model.Department
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizExam
import com.example.ui.components.CodeLineByLineViewer
import com.example.ui.components.CourseDiagramCard
import com.example.ui.components.NetworkTopologyCanvas
import com.example.ui.components.Rj45PinoutDiagram
import com.example.ui.components.WarningBanner
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.JiaNightDeep
import com.example.ui.theme.JiaSuccess
import com.example.ui.theme.JiaWarning
import com.example.ui.theme.JiaWhite
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailScreen(
    course: AcademyCourse,
    isCompleted: Boolean,
    isFavorite: Boolean,
    isSavedOffline: Boolean,
    readChapters: Set<Int> = emptySet(),
    lastQuizScore: Int? = null,
    onToggleFavorite: () -> Unit,
    onSaveOffline: () -> Unit,
    onToggleChapterRead: (Int) -> Unit = {},
    onStartQuiz: (QuizExam) -> Unit = {},
    onMarkCompleted: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val expandedChapters = remember(course.id) {
        mutableStateMapOf<Int, Boolean>().apply {
            course.chapters.firstOrNull()?.let { put(it.number, true) }
        }
    }
    var showExerciseSolution by remember(course.id) { mutableStateOf(false) }

    val totalChapters = course.chapters.size
    val progressRatio = when {
        isCompleted -> 1f
        totalChapters > 0 -> (readChapters.size.toFloat() / totalChapters.toFloat()).coerceIn(0f, 1f)
        else -> 0f
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(course.subjectCategory, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("course_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Retour")
                    }
                },
                actions = {
                    IconButton(onClick = onToggleFavorite, modifier = Modifier.testTag("course_favorite_button")) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = "Favori",
                            tint = if (isFavorite) JiaWarning else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(onClick = onSaveOffline, modifier = Modifier.testTag("course_offline_button")) {
                        Icon(
                            imageVector = if (isSavedOffline) Icons.Rounded.DownloadDone else Icons.Rounded.Downloading,
                            contentDescription = "Télécharger hors connexion",
                            tint = if (isSavedOffline) JiaSuccess else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("course_detail_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. Titre, Métadonnées, Progression & Introduction détaillée
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = course.level.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                text = "${course.department.shortLabel} • ${course.durationMinutes} min",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }

                        Text(course.title, style = MaterialTheme.typography.headlineSmall)

                        if (totalChapters > 0 || isCompleted) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = if (isCompleted) "Formation validée ✓"
                                        else "Progression : ${readChapters.size}/$totalChapters chapitres lus",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isCompleted) JiaSuccess else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "${(progressRatio * 100).toInt()}%",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { progressRatio },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(7.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                )
                            }
                        }

                        Text(
                            text = course.introduction.ifBlank { course.summary },
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            if (course.department == Department.H3 || course.department == Department.H4 || course.department == Department.H5) {
                item {
                    WarningBanner(text = stringResource(R.string.official_curriculum_notice))
                }
            }

            // 2. Objectifs pédagogiques & 3. Prérequis
            if (course.objectives.isNotEmpty() || course.prerequisites.isNotEmpty()) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            if (course.objectives.isNotEmpty()) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Rounded.Flag, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                    Text("Objectifs pédagogiques", style = MaterialTheme.typography.titleMedium)
                                }
                                course.objectives.forEachIndexed { idx, obj ->
                                    Text("${idx + 1}. $obj", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                            if (course.prerequisites.isNotEmpty()) {
                                Text("Prérequis", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
                                course.prerequisites.forEach { pre ->
                                    Text("• $pre", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }

            // 6. Schéma technique & Illustration
            if (course.diagramType != CourseDiagramType.NONE) {
                item {
                    CourseDiagramCard(
                        diagramType = course.diagramType,
                        caption = course.diagramCaption
                    )
                }
            } else {
                if (course.id == "net_services_vlan") {
                    item { Rj45PinoutDiagram(useT568B = true) }
                }
                if (course.id == "net_packet_tracer") {
                    item { NetworkTopologyCanvas() }
                }
            }

            // 4 & 5. Cours structuré en chapitres & sous-chapitres (Débutant + Pro)
            if (course.chapters.isNotEmpty()) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Text("Chapitres du cours (${course.chapters.size})", style = MaterialTheme.typography.titleMedium)
                    }
                }

                items(course.chapters, key = { "chap_${it.number}" }) { chapter ->
                    val isExpanded = expandedChapters[chapter.number] == true
                    val isRead = chapter.number in readChapters
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, if (isRead) JiaSuccess.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { expandedChapters[chapter.number] = !isExpanded },
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = "Chapitre ${chapter.number}${if (isRead) " • Lu ✓" else ""}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isRead) JiaSuccess else MaterialTheme.colorScheme.secondary
                                    )
                                    Text(chapter.title, style = MaterialTheme.typography.titleMedium)
                                    Text(chapter.overview, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Icon(
                                    imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                    contentDescription = if (isExpanded) "Réduire le chapitre" else "Développer le chapitre"
                                )
                            }

                            if (isExpanded) {
                                chapter.subChapters.forEach { sub ->
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant,
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Text(sub.title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)

                                            Surface(
                                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                                                shape = RoundedCornerShape(8.dp),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                    Text("Pour bien débuter", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                                    Text(sub.beginnerExplanation, style = MaterialTheme.typography.bodySmall)
                                                }
                                            }

                                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                Text("Approfondissement technique (Pro)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                                Text(sub.proDeepDive, style = MaterialTheme.typography.bodySmall)
                                            }

                                            if (sub.concreteExample.isNotBlank()) {
                                                Text(
                                                    text = "Exemple concret : ${sub.concreteExample}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }

                                            if (sub.commandOrCode.isNotBlank()) {
                                                Surface(
                                                    color = JiaNightDeep,
                                                    shape = RoundedCornerShape(8.dp),
                                                    modifier = Modifier.fillMaxWidth()
                                                ) {
                                                    Text(
                                                        text = sub.commandOrCode,
                                                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                                        color = JiaWhite,
                                                        modifier = Modifier.padding(10.dp)
                                                    )
                                                }
                                            }

                                            if (sub.warning.isNotBlank()) {
                                                WarningBanner(text = sub.warning)
                                            }
                                        }
                                    }
                                }

                                FilterChip(
                                    selected = isRead,
                                    onClick = { onToggleChapterRead(chapter.number) },
                                    label = { Text(if (isRead) "Chapitre ${chapter.number} lu ✓" else "Marquer chapitre ${chapter.number} comme lu") },
                                    leadingIcon = {
                                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                    },
                                    modifier = Modifier.testTag("chapter_read_${chapter.number}")
                                )
                            }
                        }
                    }
                }
            } else {
                // Legacy / Cloud courses fallback
                items(course.sections, key = { "sec_${it.heading}_${it.body.hashCode()}" }) { section ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(section.heading, style = MaterialTheme.typography.titleMedium)
                            Text(section.body, style = MaterialTheme.typography.bodyMedium)
                            if (section.keyPoints.isNotEmpty()) {
                                section.keyPoints.forEach { pt ->
                                    Text("• $pt", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            if (section.commandBlock.isNotBlank()) {
                                Surface(
                                    color = JiaNightDeep,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = section.commandBlock,
                                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = JiaWhite,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                            if (section.warning.isNotBlank()) {
                                WarningBanner(text = section.warning)
                            }
                        }
                    }
                }
            }

            // Interactive Line-by-Line Code Viewer
            course.codeExample?.let { example ->
                item {
                    CodeLineByLineViewer(codeExample = example)
                }
            }

            // 7. Outils et matériels nécessaires
            if (course.toolsRequired.isNotEmpty()) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.Build, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                Text("Outils et matériels nécessaires", style = MaterialTheme.typography.titleMedium)
                            }
                            course.toolsRequired.forEach { tool ->
                                Text("• $tool", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }

            // 8. Procédures pratiques étape par étape
            if (course.procedures.isNotEmpty()) {
                item { Text("Procédures pratiques étape par étape", style = MaterialTheme.typography.titleMedium) }
                items(course.procedures, key = { "proc_${it.stepNumber}_${it.title}" }) { proc ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Étape ${proc.stepNumber} : ${proc.title}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
                            Text(proc.instruction, style = MaterialTheme.typography.bodySmall)
                            if (proc.command.isNotBlank()) {
                                Surface(color = JiaNightDeep, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = proc.command,
                                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = JiaWhite,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                            if (proc.caution.isNotBlank()) {
                                WarningBanner(text = proc.caution)
                            }
                        }
                    }
                }
            } else if (course.osSteps.isNotEmpty()) {
                item { Text("Guide pas à pas", style = MaterialTheme.typography.titleMedium) }
                items(course.osSteps, key = { "os_${it.stepNumber}_${it.title}" }) { step ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Étape ${step.stepNumber} : ${step.title}", style = MaterialTheme.typography.titleSmall)
                            Text(step.detail, style = MaterialTheme.typography.bodySmall)
                            if (step.command.isNotBlank()) {
                                Surface(color = JiaNightDeep, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = step.command,
                                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = JiaWhite,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                            if (step.riskWarning.isNotBlank()) {
                                WarningBanner(text = step.riskWarning)
                            }
                        }
                    }
                }
            }

            // 9. Erreurs fréquentes et solutions
            if (course.commonErrors.isNotEmpty()) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Erreurs fréquentes & Solutions", style = MaterialTheme.typography.titleMedium)
                            course.commonErrors.forEach { err ->
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(err.errorTitle, style = MaterialTheme.typography.titleSmall, color = JiaWarning)
                                        Text("Symptôme : ${err.symptom}", style = MaterialTheme.typography.bodySmall)
                                        Text("Cause : ${err.rootCause}", style = MaterialTheme.typography.bodySmall)
                                        Text("Solution : ${err.solution}", style = MaterialTheme.typography.bodySmall, color = JiaSuccess)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Troubleshooting Breakdown (for diagnostics courses)
            course.troubleshooting?.let { ts ->
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Fiche Dépannage : ${ts.title}", style = MaterialTheme.typography.titleMedium)
                            BulletGroup("Symptômes", ts.symptoms)
                            BulletGroup("Causes fréquentes", ts.causes)
                            BulletGroup("Outils nécessaires", ts.toolsRequired)
                            BulletGroup("Diagnostic étape par étape", ts.diagnosisSteps)
                            BulletGroup("Solutions", ts.solutions)
                            WarningBanner(text = "Précautions : " + ts.precautions.joinToString(" | "))
                        }
                    }
                }
            }

            // 10. Résumé du cours
            if (course.courseSummary.isNotBlank()) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.Summarize, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                Text("Résumé à retenir", style = MaterialTheme.typography.titleMedium)
                            }
                            Text(course.courseSummary, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            // 11. Glossaire des termes techniques
            if (course.courseGlossary.isNotEmpty()) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Glossaire technique du cours", style = MaterialTheme.typography.titleMedium)
                            course.courseGlossary.forEach { term ->
                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text("${term.term} (${term.category})", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
                                    Text(term.definition, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }

            // 13. Exercice pratique avec solution détaillée
            course.practicalExercise?.let { ex ->
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.Science, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                Text("Exercice pratique : ${ex.title}", style = MaterialTheme.typography.titleMedium)
                            }
                            Text(ex.scenario, style = MaterialTheme.typography.bodySmall)
                            if (ex.tasks.isNotEmpty()) {
                                ex.tasks.forEachIndexed { idx, task ->
                                    Text("${idx + 1}. $task", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                            OutlinedButton(
                                onClick = { showExerciseSolution = !showExerciseSolution },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("toggle_exercise_solution")
                            ) {
                                Text(if (showExerciseSolution) "Masquer la solution détaillée" else "Afficher la solution détaillée")
                            }
                            if (showExerciseSolution) {
                                Surface(color = JiaNightDeep, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = ex.detailedSolution,
                                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = JiaWhite,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 12. Quiz d'évaluation du cours (10 questions avec correction expliquée)
            course.embeddedQuiz?.let { eq ->
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Rounded.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                    Column {
                                        Text(eq.title, style = MaterialTheme.typography.titleMedium)
                                        Text(
                                            "${eq.questions.size} questions • ${eq.timeLimitMinutes} min • Correction détaillée",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                if (lastQuizScore != null) {
                                    Surface(color = JiaSuccess.copy(alpha = 0.16f), shape = RoundedCornerShape(8.dp)) {
                                        Text(
                                            text = "Score : $lastQuizScore%",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = JiaSuccess,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                            OutlinedButton(
                                onClick = { onStartQuiz(eq) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("course_launch_quiz_button")
                            ) {
                                Icon(Icons.Rounded.Quiz, contentDescription = null)
                                Spacer(modifier = Modifier.padding(4.dp))
                                Text(if (lastQuizScore != null) "Repasser le Quiz du cours" else "Lancer le Quiz du cours (${eq.questions.size} Q)")
                            }
                        }
                    }
                }
            }

            // 14. Bouton marquer comme terminé
            item {
                Button(
                    onClick = onMarkCompleted,
                    enabled = !isCompleted,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("complete_course_button")
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null)
                    Spacer(modifier = Modifier.padding(4.dp))
                    Text(if (isCompleted) "Cours terminé ✓" else "Marquer comme terminé (+50 XP)")
                }
            }
        }
    }
}

@Composable
private fun BulletGroup(title: String, items: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
        items.forEach { item ->
            Text("• $item", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizRunnerScreen(
    quiz: QuizExam,
    onSubmitScore: (scorePercent: Int, correctCount: Int, durationSec: Int, weakTopics: List<String>) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val selectedAnswers = remember(quiz.id) { mutableStateMapOf<String, Int>() }
    val openAnswers = remember(quiz.id) { mutableStateMapOf<String, String>() }
    var submitted by remember(quiz.id) { mutableStateOf(false) }
    var elapsedSeconds by remember(quiz.id) { mutableIntStateOf(0) }
    val totalAllowedSeconds = (quiz.timeLimitMinutes * 60).coerceAtLeast(60)

    fun gradeAndSubmit() {
        if (submitted) return
        var correct = 0
        val weak = mutableListOf<String>()
        quiz.questions.forEach { q ->
            val ok = if (q.type == QuestionType.OUVERT) {
                (openAnswers[q.id]?.trim()?.length ?: 0) >= 12
            } else {
                selectedAnswers[q.id] == q.correctOptionIndex
            }
            if (ok) correct++ else weak.add(q.topicTag)
        }
        val scorePct = ((correct * 100.0) / quiz.questions.size.coerceAtLeast(1)).toInt()
        submitted = true
        onSubmitScore(scorePct, correct, elapsedSeconds, weak)
    }

    LaunchedEffect(quiz.id, submitted) {
        while (!submitted && elapsedSeconds < totalAllowedSeconds) {
            delay(1000L)
            elapsedSeconds++
        }
        if (!submitted && elapsedSeconds >= totalAllowedSeconds) {
            gradeAndSubmit()
        }
    }

    val remaining = (totalAllowedSeconds - elapsedSeconds).coerceAtLeast(0)
    val mins = remaining / 60
    val secs = remaining % 60

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(quiz.title, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("quiz_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Retour")
                    }
                },
                actions = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Icon(Icons.Rounded.Timer, contentDescription = "Chronomètre", tint = MaterialTheme.colorScheme.secondary)
                        Text(
                            text = " %02d:%02d".format(mins, secs),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (quiz.isCertificationPrep) {
                item {
                    WarningBanner(text = stringResource(R.string.cert_disclaimer))
                }
            }

            items(quiz.questions.indices.toList(), key = { idx -> quiz.questions[idx].id }) { idx ->
                val q = quiz.questions[idx]
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Question ${idx + 1} (${q.type.name}) • ${q.topicTag}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(q.prompt, style = MaterialTheme.typography.titleSmall)

                        if (q.type == QuestionType.OUVERT) {
                            OutlinedTextField(
                                value = openAnswers[q.id] ?: "",
                                onValueChange = { if (!submitted) openAnswers[q.id] = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("Rédigez votre réponse ici…") },
                                minLines = 3
                            )
                        } else {
                            q.options.forEachIndexed { optIdx, optText ->
                                val isPicked = selectedAnswers[q.id] == optIdx
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(enabled = !submitted) { selectedAnswers[q.id] = optIdx }
                                ) {
                                    RadioButton(
                                        selected = isPicked,
                                        onClick = { if (!submitted) selectedAnswers[q.id] = optIdx }
                                    )
                                    Text(optText, style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }

                        if (submitted) {
                            val isCorrect = if (q.type == QuestionType.OUVERT) {
                                (openAnswers[q.id]?.trim()?.length ?: 0) >= 12
                            } else {
                                selectedAnswers[q.id] == q.correctOptionIndex
                            }
                            Surface(
                                color = if (isCorrect) JiaSuccess.copy(alpha = 0.14f) else MaterialTheme.colorScheme.errorContainer,
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = if (isCorrect) "✓ Réponse validée" else "✗ À revoir (réponse attendue : ${q.options.getOrNull(q.correctOptionIndex) ?: "-"})",
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                    if (q.openSampleAnswer.isNotBlank()) {
                                        Text("Corrigé type : ${q.openSampleAnswer}", style = MaterialTheme.typography.bodySmall)
                                    }
                                    Text(q.explanation, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }

            item {
                if (!submitted) {
                    Button(
                        onClick = { gradeAndSubmit() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("submit_quiz_button")
                    ) {
                        Text("Corriger et enregistrer ma note")
                    }
                } else {
                    OutlinedButton(
                        onClick = onBack,
                        modifier = Modifier.fillMaxWidth().height(50.dp)
                    ) {
                        Text("Retour aux évaluations")
                    }
                }
            }
        }
    }
}
