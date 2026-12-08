package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.domain.model.CodeExample
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.JiaCyan
import com.example.ui.theme.JiaElectricBlue
import com.example.ui.theme.JiaNightDeep
import com.example.ui.theme.JiaNightElevated
import com.example.ui.theme.JiaSuccess
import com.example.ui.theme.JiaWarning
import com.example.ui.theme.JiaWhite
import kotlinx.coroutines.delay

@Composable
fun JiaLogoBadge(
    modifier: Modifier = Modifier,
    size: Dp = 52.dp,
    animatedGlow: Boolean = false
) {
    val glowAlpha = if (animatedGlow) {
        val infiniteTransition = rememberInfiniteTransition(label = "jiaLogo")
        val pulse by infiniteTransition.animateFloat(
            initialValue = 0.7f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(1400, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "pulse"
        )
        pulse
    } else {
        1f
    }

    val hexPath = remember { Path() }

    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(size * 0.28f))
            .background(
                Brush.linearGradient(
                    colors = listOf(JiaNightDeep, JiaNightElevated)
                )
            )
            .border(
                width = 1.5.dp,
                brush = Brush.linearGradient(listOf(JiaCyan.copy(alpha = glowAlpha), JiaElectricBlue)),
                shape = RoundedCornerShape(size * 0.28f)
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(size * 0.16f)) {
            val w = this.size.width
            val h = this.size.height
            val stroke = w * 0.08f

            // Hexagonal tech shield circuit trace
            hexPath.reset()
            hexPath.moveTo(w * 0.5f, 0f)
            hexPath.lineTo(w * 0.96f, h * 0.24f)
            hexPath.lineTo(w * 0.96f, h * 0.76f)
            hexPath.lineTo(w * 0.5f, h)
            hexPath.lineTo(w * 0.04f, h * 0.76f)
            hexPath.lineTo(w * 0.04f, h * 0.24f)
            hexPath.close()

            drawPath(
                path = hexPath,
                color = JiaElectricBlue.copy(alpha = 0.55f),
                style = Stroke(width = stroke * 0.75f)
            )

            // Circuit nodes
            drawCircle(color = JiaCyan, radius = stroke * 0.85f, center = Offset(w * 0.5f, 0f))
            drawCircle(color = JiaCyan, radius = stroke * 0.7f, center = Offset(w * 0.5f, h))
            drawLine(
                color = JiaCyan.copy(alpha = 0.7f),
                start = Offset(w * 0.15f, h * 0.5f),
                end = Offset(w * 0.85f, h * 0.5f),
                strokeWidth = stroke * 0.4f
            )
        }
        Text(
            text = "JIA",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                fontFamily = JetBrainsMonoFamily
            ),
            color = JiaWhite
        )
    }
}

@Composable
fun AnimatedSplashScreen(
    onFinished: () -> Unit
) {
    var startAnim by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (startAnim) 1f else 0.9f,
        animationSpec = tween(550, easing = FastOutSlowInEasing),
        label = "splashScale"
    )
    val alpha by animateFloatAsState(
        targetValue = if (startAnim) 1f else 0.8f,
        animationSpec = tween(500),
        label = "splashAlpha"
    )

    LaunchedEffect(Unit) {
        startAnim = true
        delay(1100L)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(JiaNightDeep, Color(0xFF0B1F40), JiaNightDeep)
                )
            )
            .testTag("splash_screen"),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(32.dp)
                .scale(scale)
                .alpha(alpha)
        ) {
            JiaLogoBadge(size = 116.dp, animatedGlow = true)
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "JACQUES INFORMATIQUE ACADEMY",
                style = MaterialTheme.typography.headlineMedium,
                color = JiaWhite,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "LA CONNAISSANCE INFORMATIQUE À PORTÉE DE MAIN.",
                style = MaterialTheme.typography.labelMedium,
                color = JiaCyan,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Apprendre, pratiquer et maîtriser l'informatique.",
                style = MaterialTheme.typography.bodyMedium,
                color = JiaWhite.copy(alpha = 0.78f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun NetworkStatusPill(
    isOnline: Boolean,
    modifier: Modifier = Modifier
) {
    val bgColor = if (isOnline) JiaSuccess.copy(alpha = 0.16f) else JiaWarning.copy(alpha = 0.18f)
    val contentColor = if (isOnline) JiaSuccess else JiaWarning
    Surface(
        modifier = modifier,
        color = bgColor,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, contentColor.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = if (isOnline) Icons.Rounded.CloudDone else Icons.Rounded.CloudOff,
                contentDescription = if (isOnline) "En ligne" else "Hors connexion",
                tint = contentColor,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = if (isOnline) "En ligne" else "Hors ligne",
                style = MaterialTheme.typography.labelSmall,
                color = contentColor
            )
        }
    }
}

@Composable
fun WarningBanner(
    text: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = JiaWarning.copy(alpha = 0.14f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, JiaWarning.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Warning,
                contentDescription = "Avertissement",
                tint = JiaWarning,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun CodeLineByLineViewer(
    codeExample: CodeExample,
    modifier: Modifier = Modifier
) {
    var selectedLine by remember(codeExample.title) { mutableIntStateOf(0) }
    var showSolution by remember(codeExample.title) { mutableStateOf(false) }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Rounded.Code, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                Column {
                    Text(codeExample.title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Langage : ${codeExample.language} • Touchez une ligne pour l'explication",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(JiaNightDeep)
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                codeExample.lines.forEachIndexed { idx, line ->
                    val isSelected = idx == selectedLine
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (isSelected) JiaElectricBlue.copy(alpha = 0.32f) else Color.Transparent)
                            .clickable { selectedLine = idx }
                            .padding(horizontal = 6.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${line.lineNumber}".padStart(2, ' '),
                            style = MaterialTheme.typography.labelSmall,
                            color = JiaCyan,
                            modifier = Modifier.width(24.dp)
                        )
                        Text(
                            text = line.code,
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = JiaWhite
                        )
                    }
                }
            }

            codeExample.lines.getOrNull(selectedLine)?.let { line ->
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "Ligne ${line.lineNumber} : ${line.explanation}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            if (codeExample.exercisePrompt.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text("Exercice pratique :", style = MaterialTheme.typography.titleSmall)
                Text(codeExample.exercisePrompt, style = MaterialTheme.typography.bodySmall)
                if (codeExample.exerciseSolution.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (showSolution) "Masquer le corrigé" else "Afficher le corrigé",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier
                            .clickable { showSolution = !showSolution }
                            .padding(vertical = 4.dp)
                    )
                    if (showSolution) {
                        Text(
                            text = codeExample.exerciseSolution,
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NetworkTopologyCanvas(
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = JiaNightDeep),
        border = BorderStroke(1.dp, JiaElectricBlue.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                "Schéma Topologie LAN / VLAN + Routeur (192.168.10.0/24 & .20.0/24)",
                style = MaterialTheme.typography.titleSmall,
                color = JiaCyan
            )
            Spacer(modifier = Modifier.height(8.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            ) {
                val w = size.width
                val h = size.height
                val routerCenter = Offset(w * 0.5f, h * 0.22f)
                val switchCenter = Offset(w * 0.5f, h * 0.56f)
                val pc1 = Offset(w * 0.2f, h * 0.86f)
                val pc2 = Offset(w * 0.5f, h * 0.86f)
                val pc3 = Offset(w * 0.8f, h * 0.86f)

                // Links
                drawLine(JiaCyan, routerCenter, switchCenter, strokeWidth = 5f, cap = StrokeCap.Round)
                drawLine(JiaElectricBlue, switchCenter, pc1, strokeWidth = 4f)
                drawLine(JiaElectricBlue, switchCenter, pc2, strokeWidth = 4f)
                drawLine(JiaElectricBlue, switchCenter, pc3, strokeWidth = 4f)

                // Router circle
                drawCircle(JiaElectricBlue, radius = 26f, center = routerCenter)
                drawCircle(JiaWhite, radius = 26f, center = routerCenter, style = Stroke(3f))

                // Switch rectangle
                drawRoundRect(
                    color = JiaNightElevated,
                    topLeft = Offset(switchCenter.x - 62f, switchCenter.y - 18f),
                    size = Size(124f, 36f),
                    cornerRadius = CornerRadius(10f, 10f)
                )
                drawRoundRect(
                    color = JiaCyan,
                    topLeft = Offset(switchCenter.x - 62f, switchCenter.y - 18f),
                    size = Size(124f, 36f),
                    cornerRadius = CornerRadius(10f, 10f),
                    style = Stroke(3f)
                )

                // PCs
                listOf(pc1, pc2, pc3).forEach { center ->
                    drawRoundRect(
                        color = JiaElectricBlue,
                        topLeft = Offset(center.x - 24f, center.y - 16f),
                        size = Size(48f, 32f),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("PC1 .10 (VLAN10)", style = MaterialTheme.typography.labelSmall, color = JiaWhite)
                Text("Trunk 802.1Q", style = MaterialTheme.typography.labelSmall, color = JiaCyan)
                Text("PC3 .20 (VLAN20)", style = MaterialTheme.typography.labelSmall, color = JiaWhite)
            }
        }
    }
}

@Composable
fun Rj45PinoutDiagram(
    useT568B: Boolean,
    modifier: Modifier = Modifier
) {
    val pins = if (useT568B) {
        listOf(
            "1 Blanc-Orange" to Color(0xFFFFB74D),
            "2 Orange" to Color(0xFFEF6C00),
            "3 Blanc-Vert" to Color(0xFFA5D6A7),
            "4 Bleu" to Color(0xFF1E88E5),
            "5 Blanc-Bleu" to Color(0xFF90CAF9),
            "6 Vert" to Color(0xFF2E7D32),
            "7 Blanc-Marron" to Color(0xFFBCAAA4),
            "8 Marron" to Color(0xFF5D4037)
        )
    } else {
        listOf(
            "1 Blanc-Vert" to Color(0xFFA5D6A7),
            "2 Vert" to Color(0xFF2E7D32),
            "3 Blanc-Orange" to Color(0xFFFFB74D),
            "4 Bleu" to Color(0xFF1E88E5),
            "5 Blanc-Bleu" to Color(0xFF90CAF9),
            "6 Orange" to Color(0xFFEF6C00),
            "7 Blanc-Marron" to Color(0xFFBCAAA4),
            "8 Marron" to Color(0xFF5D4037)
        )
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(JiaNightDeep)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = if (useT568B) "Brochage RJ45 — Norme T568B (Standard)" else "Brochage RJ45 — Norme T568A",
            style = MaterialTheme.typography.labelLarge,
            color = JiaCyan
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            pins.forEachIndexed { idx, (_, color) ->
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(34.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(color)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("${idx + 1}", style = MaterialTheme.typography.labelSmall, color = JiaWhite)
                }
            }
        }
        pins.chunked(2).forEach { pair ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                pair.forEach { (label, color) ->
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(color))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(label, style = MaterialTheme.typography.labelSmall, color = JiaWhite)
                    }
                }
            }
        }
    }
}
