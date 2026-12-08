package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.local.AiChatMessageEntity
import com.example.domain.model.QuizExam
import com.example.ui.components.NetworkStatusPill
import com.example.ui.components.WarningBanner
import com.example.ui.theme.JiaDanger
import com.example.ui.theme.JiaElectricBlue
import com.example.ui.theme.JiaWhite
import com.example.ui.viewmodel.AiGenerationState
import com.example.ui.viewmodel.AiQuizGenState

@Composable
fun JiaAiScreen(
    messages: List<AiChatMessageEntity>,
    genState: AiGenerationState,
    quizGenState: AiQuizGenState,
    isOnline: Boolean,
    learnerLevel: String,
    onSelectLevel: (String) -> Unit,
    onSendMessage: (String, String) -> Unit,
    onGenerateAiQuiz: (String) -> Unit,
    onDismissAiQuiz: () -> Unit,
    onLaunchGeneratedQuiz: (QuizExam) -> Unit,
    onClearHistory: () -> Unit
) {
    var inputText by remember { mutableStateOf("") }
    var showQuizDialog by remember { mutableStateOf(false) }
    var quizTopicInput by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem((messages.size - 1).coerceAtLeast(0))
        }
    }

    val streamBucket = (genState as? AiGenerationState.Streaming)?.partialText?.length?.div(120) ?: -1
    LaunchedEffect(genState::class, streamBucket) {
        if (genState !is AiGenerationState.Idle && messages.isNotEmpty()) {
            listState.scrollToItem(messages.size)
        }
    }

    LaunchedEffect(quizGenState) {
        if (quizGenState is AiQuizGenState.Ready) {
            onLaunchGeneratedQuiz(quizGenState.quiz)
            onDismissAiQuiz()
        }
    }

    val levels = listOf(
        "Débutant (H3)",
        "Intermédiaire (H4 / Tech)",
        "Avancé (H5 / BTS)",
        "Professionnel"
    )

    val quickPrompts = listOf(
        "Expliquer OSI" to "Explique-moi simplement les 7 couches du modèle OSI avec un exemple concret.",
        "Corriger Code C" to "Explique l'utilisation des pointeurs en C et comment éviter les erreurs classiques.",
        "Commandes Linux" to "Donne-moi les 10 commandes Linux essentielles pour administrer un serveur.",
        "Dépannage PC" to "Mon PC s'allume mais l'écran reste noir. Quelles étapes de diagnostic suivre ?",
        "Config VLAN" to "Comment configurer 2 VLAN et un Trunk 802.1Q sur un switch Cisco ?",
        "Parcours H4" to "Propose-moi un plan de révision hebdomadaire pour réussir en série H4."
    )

    Column(modifier = Modifier.fillMaxSize()) {
        // AI Mentor Header
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        AsyncImage(
                            model = R.drawable.img_ai_mentor,
                            contentDescription = "Avatar JIA AI",
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Column {
                            Text("JIA AI • Professeur Virtuel", style = MaterialTheme.typography.titleMedium)
                            NetworkStatusPill(isOnline = isOnline)
                        }
                    }
                    Row {
                        IconButton(
                            onClick = { showQuizDialog = true },
                            modifier = Modifier.testTag("ai_generate_quiz_button")
                        ) {
                            Icon(Icons.Rounded.Quiz, contentDescription = "Générer un quiz IA", tint = MaterialTheme.colorScheme.secondary)
                        }
                        IconButton(
                            onClick = onClearHistory,
                            modifier = Modifier.testTag("ai_clear_history_button")
                        ) {
                            Icon(Icons.Rounded.DeleteSweep, contentDescription = "Effacer historique")
                        }
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(levels) { lvl ->
                        FilterChip(
                            selected = learnerLevel == lvl,
                            onClick = { onSelectLevel(lvl) },
                            label = { Text(lvl) }
                        )
                    }
                }

                if (!isOnline) {
                    WarningBanner(text = stringResource(R.string.ai_offline_notice))
                }
            }
        }

        // Chat Feed
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (messages.isEmpty() && genState is AiGenerationState.Idle) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                Text("Posez vos questions informatiques à JIA AI", style = MaterialTheme.typography.titleMedium)
                            }
                            Text(
                                "Je peux expliquer un cours, corriger un exercice, analyser une erreur C/Python/Kotlin, guider un dépannage PC, expliquer des commandes Linux ou générer un quiz interactif.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            items(messages, key = { it.id }) { msg ->
                val isUser = msg.role == "user"
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                ) {
                    Surface(
                        color = if (isUser) JiaElectricBlue else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(16.dp),
                        border = if (isUser) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.widthIn(max = 320.dp)
                    ) {
                        Text(
                            text = msg.text,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isUser) JiaWhite else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            when (genState) {
                is AiGenerationState.Loading -> {
                    item {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                            Text("JIA AI réfléchit…", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                is AiGenerationState.Streaming -> {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary)
                        ) {
                            Text(
                                text = genState.partialText,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
                is AiGenerationState.Error -> {
                    item {
                        Surface(
                            color = JiaDanger.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, JiaDanger.copy(alpha = 0.4f))
                        ) {
                            Text(
                                text = genState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = JiaDanger,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
                AiGenerationState.Idle -> Unit
            }
        }

        // Quick Prompts + Input Bar
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(quickPrompts) { (label, prompt) ->
                    FilterChip(
                        selected = false,
                        onClick = { onSendMessage(prompt, label) },
                        label = { Text(label) }
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("ai_chat_input"),
                    placeholder = { Text("Question cours, erreur code, Linux, réseau…") },
                    maxLines = 3,
                    shape = RoundedCornerShape(14.dp)
                )
                IconButton(
                    onClick = {
                        val text = inputText.trim()
                        if (text.isNotBlank()) {
                            inputText = ""
                            onSendMessage(text, "Question libre")
                        }
                    },
                    enabled = isOnline && genState !is AiGenerationState.Loading && genState !is AiGenerationState.Streaming,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("ai_send_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Envoyer à JIA AI")
                }
            }
        }
    }

    if (showQuizDialog) {
        AlertDialog(
            onDismissRequest = { if (quizGenState !is AiQuizGenState.Loading) showQuizDialog = false },
            title = { Text("Générer un Quiz avec JIA AI") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Entrez le thème technique (ex. Pointeurs en C, VLAN Cisco, BIOS/UEFI, Cybersécurité).", style = MaterialTheme.typography.bodySmall)
                    OutlinedTextField(
                        value = quizTopicInput,
                        onValueChange = { quizTopicInput = it },
                        label = { Text("Sujet du quiz") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    when (quizGenState) {
                        is AiQuizGenState.Loading -> {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                Text("Création des questions par Gemini…", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        is AiQuizGenState.Error -> {
                            Text(quizGenState.message, style = MaterialTheme.typography.bodySmall, color = JiaDanger)
                        }
                        else -> Unit
                    }
                }
            },
            confirmButton = {
                OutlinedButton(
                    onClick = {
                        if (quizTopicInput.isNotBlank()) {
                            onGenerateAiQuiz(quizTopicInput)
                        }
                    },
                    enabled = isOnline && quizGenState !is AiQuizGenState.Loading && quizTopicInput.isNotBlank()
                ) {
                    Text("Générer")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    onDismissAiQuiz()
                    showQuizDialog = false
                }) {
                    Text("Fermer")
                }
            }
        )
    }
}
