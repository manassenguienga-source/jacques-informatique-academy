package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.domain.model.CourseDiagramType
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.JiaCyan
import com.example.ui.theme.JiaDanger
import com.example.ui.theme.JiaElectricBlue
import com.example.ui.theme.JiaNightDeep
import com.example.ui.theme.JiaNightElevated
import com.example.ui.theme.JiaSuccess
import com.example.ui.theme.JiaViolet
import com.example.ui.theme.JiaWarning
import com.example.ui.theme.JiaWhite

@Composable
fun CourseDiagramCard(
    diagramType: CourseDiagramType,
    caption: String,
    modifier: Modifier = Modifier
) {
    if (diagramType == CourseDiagramType.NONE) return

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = JiaNightDeep),
        border = BorderStroke(1.dp, JiaElectricBlue.copy(alpha = 0.55f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "SCHÉMA TECHNIQUE & ILLUSTRATION",
                style = MaterialTheme.typography.labelMedium,
                color = JiaCyan
            )

            when (diagramType) {
                CourseDiagramType.VON_NEUMANN -> VonNeumannDiagram()
                CourseDiagramType.PC_BOOT_POST -> BootPostSequenceDiagram()
                CourseDiagramType.PC_PSU_RAILS -> PsuRailsDiagram()
                CourseDiagramType.THERMAL_COOLING -> ThermalAirflowDiagram()
                CourseDiagramType.OSI_ENCAPSULATION -> OsiEncapsulationDiagram()
                CourseDiagramType.CISCO_VLAN_TRUNK -> NetworkTopologyCanvas()
                CourseDiagramType.RJ45_T568B -> Rj45PinoutDiagram(useT568B = true)
                CourseDiagramType.C_MEMORY_LAYOUT -> CMemoryLayoutDiagram()
                CourseDiagramType.WEB_BOX_MODEL -> CssBoxModelDiagram()
                CourseDiagramType.LINUX_FHS_PERMS -> LinuxPermsDiagram()
                CourseDiagramType.CYBER_CIA_DEFENSE -> CyberDefenseLayersDiagram()
                CourseDiagramType.NONE -> Unit
            }

            if (caption.isNotBlank()) {
                Text(
                    text = caption,
                    style = MaterialTheme.typography.bodySmall,
                    color = JiaWhite.copy(alpha = 0.85f)
                )
            }
        }
    }
}

@Composable
private fun VonNeumannDiagram() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            DiagramBox("ENTRÉES\nClavier / SSD", JiaElectricBlue, Modifier.weight(1f))
            Column(
                modifier = Modifier
                    .weight(1.4f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(JiaNightElevated)
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("PROCESSEUR (CPU)", style = MaterialTheme.typography.labelSmall, color = JiaCyan)
                DiagramBox("Unité de Commande (CU)", JiaViolet, Modifier.fillMaxWidth())
                DiagramBox("UAL (Calcul & Logique)", JiaElectricBlue, Modifier.fillMaxWidth())
                DiagramBox("Registres & Cache L1/L2", Color(0xFF1565C0), Modifier.fillMaxWidth())
            }
            DiagramBox("SORTIES\nÉcran / Réseau", JiaSuccess, Modifier.weight(1f))
        }
        Surface(
            color = JiaCyan.copy(alpha = 0.14f),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, JiaCyan.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "BUS SYSTÈME (Données ↔ Adresses → Contrôle) ↔ MÉMOIRE CENTRALE (RAM / ROM UEFI)",
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                color = JiaWhite,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
private fun BootPostSequenceDiagram() {
    val stages = listOf(
        "1. Power Good (PSU +12V/+5V/+3.3V)" to JiaWarning,
        "2. CPU Reset -> Lecture UEFI/BIOS (ROM)" to JiaElectricBlue,
        "3. POST (Test CPU -> DRAM -> VGA -> BOOT)" to JiaCyan,
        "4. Chargeur EFI / MBR -> Noyau OS (Win/Linux)" to JiaSuccess
    )
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        stages.forEach { (label, accent) ->
            Surface(
                color = accent.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, accent.copy(alpha = 0.65f)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                    color = JiaWhite,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                )
            }
        }
    }
}

@Composable
private fun PsuRailsDiagram() {
    val rails = listOf(
        Triple("+12V DC", "CPU (EPS 4+4), GPU (PCIe 6+2), Ventilateurs", JiaElectricBlue),
        Triple("+5V DC", "Ports USB, Logique SSD/HDD, Périphériques", JiaCyan),
        Triple("+3.3V DC", "Chipset Carte Mère, Slots M.2 NVMe, RAM", JiaSuccess),
        Triple("+5VSB", "Veille / Bouton Power_SW (ATX Pin 9)", JiaWarning)
    )
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("220V AC Secteur ──► [ ALIMENTATION PSU ATX 80+ ] ──► Rails DC :", style = MaterialTheme.typography.labelSmall, color = JiaCyan)
        rails.forEach { (volt, target, col) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(JiaNightElevated)
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(volt, style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily), color = col)
                Text(target, style = MaterialTheme.typography.bodySmall, color = JiaWhite, modifier = Modifier.padding(start = 10.dp))
            }
        }
    }
}

@Composable
private fun ThermalAirflowDiagram() {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Canvas(modifier = Modifier.fillMaxWidth().height(110.dp)) {
            val w = size.width
            val h = size.height
            drawRoundRect(
                color = JiaNightElevated,
                topLeft = Offset(w * 0.08f, h * 0.1f),
                size = Size(w * 0.84f, h * 0.8f),
                cornerRadius = CornerRadius(12f, 12f),
                style = Stroke(3f)
            )
            // Intake arrows (cool air left -> right)
            drawLine(JiaCyan, Offset(w * 0.02f, h * 0.65f), Offset(w * 0.36f, h * 0.65f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawLine(JiaCyan, Offset(w * 0.02f, h * 0.4f), Offset(w * 0.36f, h * 0.4f), strokeWidth = 6f, cap = StrokeCap.Round)
            // CPU heatsink block
            drawRoundRect(
                color = JiaElectricBlue,
                topLeft = Offset(w * 0.42f, h * 0.3f),
                size = Size(w * 0.18f, h * 0.4f),
                cornerRadius = CornerRadius(8f, 8f)
            )
            // Exhaust hot air (right & top)
            drawLine(JiaDanger, Offset(w * 0.62f, h * 0.42f), Offset(w * 0.98f, h * 0.42f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawLine(JiaWarning, Offset(w * 0.51f, h * 0.28f), Offset(w * 0.51f, h * 0.02f), strokeWidth = 5f, cap = StrokeCap.Round)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Air frais (Façade)", style = MaterialTheme.typography.labelSmall, color = JiaCyan)
            Text("CPU + Pâte thermique", style = MaterialTheme.typography.labelSmall, color = JiaWhite)
            Text("Extraction (Arrière/Haut)", style = MaterialTheme.typography.labelSmall, color = JiaDanger)
        }
    }
}

@Composable
private fun OsiEncapsulationDiagram() {
    val layers = listOf(
        "7-5. Application/Session (HTTP, DNS, SSH) -> Données" to JiaViolet,
        "4. Transport (TCP/UDP, Ports) -> Segment / Datagramme" to JiaElectricBlue,
        "3. Réseau (IPv4/IPv6, Routeur) -> Paquet" to JiaCyan,
        "2. Liaison (MAC, Switch, VLAN 802.1Q) -> Trame" to JiaSuccess,
        "1. Physique (RJ45, Fibre, Wi-Fi) -> Bits (0/1)" to JiaWarning
    )
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        layers.forEach { (text, col) ->
            Surface(
                color = col.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, col.copy(alpha = 0.6f)),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                    color = JiaWhite,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun CMemoryLayoutDiagram() {
    val segments = listOf(
        "STACK (Pile) ↓ : Variables locales, appels de fonctions" to JiaCyan,
        "HEAP (Tas) ↑ : Allocation dynamique malloc() / calloc() / free()" to JiaElectricBlue,
        "DATA / BSS : Variables globales et statiques" to JiaViolet,
        "TEXT (Code) : Instructions machine compilées (lecture seule)" to JiaSuccess
    )
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        segments.forEach { (label, col) ->
            Surface(
                color = col.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, col.copy(alpha = 0.6f)),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                    color = JiaWhite,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun CssBoxModelDiagram() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(JiaWarning.copy(alpha = 0.22f))
            .padding(10.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Text("MARGIN (Marge externe transparente)", style = MaterialTheme.typography.labelSmall, color = JiaWarning)
            Spacer(modifier = Modifier.height(6.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(JiaElectricBlue.copy(alpha = 0.35f))
                    .padding(10.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("BORDER (Bordure)", style = MaterialTheme.typography.labelSmall, color = JiaWhite)
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(6.dp))
                            .background(JiaSuccess.copy(alpha = 0.3f))
                            .padding(10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            Text("PADDING (Marge interne)", style = MaterialTheme.typography.labelSmall, color = JiaSuccess)
                            Spacer(modifier = Modifier.height(6.dp))
                            Surface(color = JiaCyan.copy(alpha = 0.28f), shape = RoundedCornerShape(6.dp)) {
                                Text(
                                    "CONTENT (width × height)",
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = JiaWhite,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LinuxPermsDiagram() {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = "- rwx r-x r--  (chmod 754 script.sh)",
            style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily),
            color = JiaCyan
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            DiagramBox("u (User)\nrwx = 4+2+1 = 7", JiaSuccess, Modifier.weight(1f))
            DiagramBox("g (Group)\nr-x = 4+0+1 = 5", JiaElectricBlue, Modifier.weight(1f))
            DiagramBox("o (Others)\nr-- = 4+0+0 = 4", JiaWarning, Modifier.weight(1f))
        }
    }
}

@Composable
private fun CyberDefenseLayersDiagram() {
    val layers = listOf(
        "Gouvernance & Sauvegarde 3-2-1 (Hors-ligne)" to JiaSuccess,
        "Identité : MFA + Mots de passe forts + Moindre privilège" to JiaCyan,
        "Réseau : Pare-feu UFW/ACL + Segmentation VLAN + TLS/SSH" to JiaElectricBlue,
        "Système : Mises à jour + Durcissement + Audit autorisé" to JiaViolet
    )
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        layers.forEach { (text, col) ->
            Surface(
                color = col.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, col.copy(alpha = 0.6f)),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelSmall,
                    color = JiaWhite,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun DiagramBox(
    label: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = accent.copy(alpha = 0.18f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.7f)),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = JiaWhite,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp)
        )
    }
}
