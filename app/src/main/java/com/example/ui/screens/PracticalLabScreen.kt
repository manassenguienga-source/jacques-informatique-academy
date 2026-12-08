package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.curriculum.AcademyCatalog
import com.example.domain.model.PracticalLabTp
import com.example.domain.model.TpProgressDto
import com.example.ui.theme.JiaCyan
import com.example.ui.theme.JiaNightDeep
import com.example.ui.theme.JiaSuccess
import com.example.ui.theme.JiaWhite

@Composable
fun PracticalLabScreen(
    tpProgressMap: Map<String, TpProgressDto>,
    onToggleTpStep: (tpId: String, stepKey: String, totalSteps: Int) -> Unit
) {
    var labTab by remember { mutableIntStateOf(0) }
    var activeTp by remember { mutableStateOf<PracticalLabTp?>(null) }
    var activeSimulatorTag by remember { mutableStateOf("") }

    if (activeTp != null) {
        TpDetailScreen(
            tp = activeTp!!,
            progress = tpProgressMap[activeTp!!.id],
            onToggleStep = { stepKey ->
                onToggleTpStep(activeTp!!.id, stepKey, activeTp!!.detailedSteps.size)
            },
            onLaunchSimulator = { tag ->
                activeSimulatorTag = tag
                activeTp = null
                labTab = 1
            },
            onBack = { activeTp = null }
        )
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = labTab) {
            Tab(
                selected = labTab == 0,
                onClick = { labTab = 0 },
                text = { Text("13 Travaux Pratiques") },
                modifier = Modifier.testTag("lab_tab_tps")
            )
            Tab(
                selected = labTab == 1,
                onClick = { labTab = 1 },
                text = { Text("Simulateurs") },
                modifier = Modifier.testTag("lab_tab_simulators")
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(132.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        AsyncImage(
                            model = R.drawable.img_lab_workbench,
                            contentDescription = "JIA Practical Lab",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(JiaNightDeep.copy(alpha = 0.9f), JiaNightDeep.copy(alpha = 0.3f))
                                    )
                                )
                                .padding(16.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Column {
                                Text("JIA PRACTICAL LAB", style = MaterialTheme.typography.labelMedium, color = JiaCyan)
                                Text("Pratiquez sur des cas réels et simulateurs", style = MaterialTheme.typography.titleMedium, color = JiaWhite)
                            }
                        }
                    }
                }
            }

            if (labTab == 0) {
                items(AcademyCatalog.practicalLabs, key = { it.id }) { tp ->
                    val prog = tpProgressMap[tp.id]
                    val doneSteps = prog?.completedSteps?.size ?: 0
                    val isComplete = prog?.completed == true
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { activeTp = tp }
                            .testTag("tp_card_${tp.id}"),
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
                                    text = "${tp.department.shortLabel} • ${tp.level.label}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                if (isComplete) {
                                    Icon(Icons.Rounded.CheckCircle, contentDescription = "TP Validé", tint = JiaSuccess)
                                } else {
                                    Text(
                                        "$doneSteps/${tp.detailedSteps.size} étapes",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Text(tp.title, style = MaterialTheme.typography.titleMedium)
                            Text(tp.objective, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            } else {
                item {
                    LabSimulatorsPanel(initialTag = activeSimulatorTag)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TpDetailScreen(
    tp: PracticalLabTp,
    progress: TpProgressDto?,
    onToggleStep: (String) -> Unit,
    onLaunchSimulator: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    var showCorrection by remember(tp.id) { mutableStateOf(false) }
    val completedSteps = progress?.completedSteps.orEmpty()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("JIA Practical Lab", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Retour")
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(tp.title, style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Objectif : ${tp.objective}", style = MaterialTheme.typography.bodyMedium)
            }

            if (tp.simulatorTag.isNotBlank()) {
                item {
                    Button(
                        onClick = { onLaunchSimulator(tp.simulatorTag) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.padding(4.dp))
                        Text("Ouvrir le simulateur pédagogique associé")
                    }
                }
            }

            item {
                TpInfoCard("Matériel nécessaire", tp.materials)
            }
            item {
                TpInfoCard("Prérequis", tp.prerequisites)
            }
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Instructions & Étapes détaillées", style = MaterialTheme.typography.titleMedium)
                        Text(tp.instructions, style = MaterialTheme.typography.bodySmall)
                        tp.detailedSteps.forEachIndexed { idx, step ->
                            val stepKey = "step_${idx + 1}"
                            val checked = stepKey in completedSteps
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { onToggleStep(stepKey) }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(checked = checked, onCheckedChange = { onToggleStep(stepKey) })
                                Text("${idx + 1}. $step", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
            item {
                TpInfoCard("Résultat attendu", listOf(tp.expectedResult))
            }
            item {
                TpInfoCard("Erreurs fréquentes", tp.commonErrors)
            }
            item {
                TpInfoCard("Questions de validation", tp.validationQuestions)
            }
            item {
                Button(
                    onClick = { showCorrection = !showCorrection },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Rounded.Science, contentDescription = null)
                    Spacer(modifier = Modifier.padding(4.dp))
                    Text(if (showCorrection) "Masquer la correction" else "Afficher la correction")
                }
                if (showCorrection) {
                    Spacer(modifier = Modifier.height(8.dp))
                    TpInfoCard("Correction JIA", listOf(tp.correction))
                }
            }
        }
    }
}

@Composable
private fun TpInfoCard(title: String, lines: List<String>) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
            lines.forEach { line ->
                Text("• $line", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
