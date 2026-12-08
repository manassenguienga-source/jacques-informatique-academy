package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.components.NetworkTopologyCanvas
import com.example.ui.components.Rj45PinoutDiagram
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.JiaCyan
import com.example.ui.theme.JiaNightDeep
import com.example.ui.theme.JiaSuccess
import com.example.ui.theme.JiaWhite

@Composable
fun LabSimulatorsPanel(
    initialTag: String = ""
) {
    var selectedSim by remember(initialTag) {
        mutableIntStateOf(
            when (initialTag) {
                "SIM_NETWORK" -> 1
                "SIM_RJ45" -> 2
                "SIM_LINUX" -> 3
                else -> 0
            }
        )
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            itemsIndexed(listOf("PC Diag", "IPv4 CIDR", "RJ45", "Linux CLI")) { index, label ->
                FilterChip(
                    selected = selectedSim == index,
                    onClick = { selectedSim = index },
                    label = { Text(label) },
                    modifier = Modifier.testTag("sim_chip_$index")
                )
            }
        }

        when (selectedSim) {
            0 -> HardwareDiagnosticSimulator()
            1 -> SubnetCidrSimulator()
            2 -> Rj45CrimpingSimulator()
            3 -> LinuxTerminalSandbox()
        }
    }
}

@Composable
private fun HardwareDiagnosticSimulator() {
    var scenarioIdx by remember { mutableIntStateOf(0) }
    var feedback by remember(scenarioIdx) { mutableStateOf<String?>(null) }

    val scenarios = listOf(
        Triple(
            "Panne 1 : PC s'allume, ventilateurs actifs, écran noir + LED DRAM allumée",
            listOf(
                "Couper le secteur, retirer et réinsérer 1 barrette RAM dans le slot A2",
                "Formater le SSD NVMe depuis un autre PC",
                "Remplacer le câble Ethernet RJ45"
            ),
            0 to "Exact ! La LED DRAM signale un défaut d'initialisation mémoire. Réinsérer/nettoyer la RAM est le premier réflexe."
        ),
        Triple(
            "Panne 2 : PC très lent en jeu, CPU à 98°C puis extinction brutale",
            listOf(
                "Installer un second antivirus",
                "Dépoussiérer le ventirad et remplacer la pâte thermique sèche",
                "Changer le mot de passe Windows"
            ),
            1 to "Exact ! À 98°C le CPU active le thermal throttling puis la coupure de sécurité."
        ),
        Triple(
            "Panne 3 : 'Reboot and Select proper Boot Device' sur SSD UEFI/GPT",
            listOf(
                "Vérifier l'ordre de boot UEFI / réparer le magasin BCD",
                "Changer la carte graphique",
                "Ajouter 16 Go de RAM"
            ),
            0 to "Exact ! L'UEFI ne trouve pas de chargeur EFI valide ou le bon disque dans la séquence de démarrage."
        )
    )

    val (title, choices, answerPair) = scenarios[scenarioIdx]

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Simulateur Atelier Maintenance", style = MaterialTheme.typography.titleMedium)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(scenarios.indices.toList()) { i ->
                    FilterChip(
                        selected = scenarioIdx == i,
                        onClick = { scenarioIdx = i },
                        label = { Text("Cas ${i + 1}") }
                    )
                }
            }
            Text(title, style = MaterialTheme.typography.titleSmall)
            choices.forEachIndexed { idx, action ->
                Button(
                    onClick = {
                        feedback = if (idx == answerPair.first) {
                            "✓ ${answerPair.second}"
                        } else {
                            "✗ Ce geste ne cible pas la cause racine. Observez les symptômes."
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(action)
                }
            }
            feedback?.let { msg ->
                Surface(
                    color = if (msg.startsWith("✓")) JiaSuccess.copy(alpha = 0.15f) else MaterialTheme.colorScheme.errorContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(msg, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
                }
            }
        }
    }
}

@Composable
private fun SubnetCidrSimulator() {
    var ipInput by remember { mutableStateOf("192.168.10.75") }
    var prefixLen by remember { mutableIntStateOf(26) }

    val calcResult = remember(ipInput, prefixLen) { computeIpv4Cidr(ipInput, prefixLen) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Simulateur Calcul IPv4 & Sous-Réseaux (CIDR)", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = ipInput,
                    onValueChange = { ipInput = it },
                    label = { Text("Adresse IPv4") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text("Préfixe : /$prefixLen", style = MaterialTheme.typography.titleSmall)
                Slider(
                    value = prefixLen.toFloat(),
                    onValueChange = { prefixLen = it.toInt() },
                    valueRange = 8f..30f,
                    steps = 21
                )

                Surface(color = JiaNightDeep, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = calcResult,
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                        color = JiaCyan,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
        NetworkTopologyCanvas()
    }
}

private fun computeIpv4Cidr(ipStr: String, prefix: Int): String {
    val parts = ipStr.trim().split(".")
    if (parts.size != 4) return "Format IPv4 invalide (exemple : 192.168.10.75)"
    val octets = parts.map { it.toIntOrNull() }
    if (octets.any { it == null || it !in 0..255 }) return "Chaque octet doit être compris entre 0 et 255."

    val ipInt = (octets[0]!! shl 24) or (octets[1]!! shl 16) or (octets[2]!! shl 8) or octets[3]!!
    val maskInt = if (prefix == 0) 0 else (-1 shl (32 - prefix))
    val networkInt = ipInt and maskInt
    val broadcastInt = networkInt or maskInt.inv()
    val firstHost = if (prefix >= 31) networkInt else networkInt + 1
    val lastHost = if (prefix >= 31) broadcastInt else broadcastInt - 1
    val hostCount = if (prefix >= 31) 0L else ((1L shl (32 - prefix)) - 2L).coerceAtLeast(0L)

    fun Int.toIp(): String = listOf(
        (this ushr 24) and 0xFF,
        (this ushr 16) and 0xFF,
        (this ushr 8) and 0xFF,
        this and 0xFF
    ).joinToString(".")

    return """
        Adresse IP      : ${ipInt.toIp()} /$prefix
        Masque          : ${maskInt.toIp()}
        Adresse Réseau  : ${networkInt.toIp()}
        Premier Hôte    : ${firstHost.toIp()}
        Dernier Hôte    : ${lastHost.toIp()}
        Broadcast       : ${broadcastInt.toIp()}
        Hôtes utiles    : $hostCount
    """.trimIndent()
}

@Composable
private fun Rj45CrimpingSimulator() {
    var useT568B by remember { mutableStateOf(true) }
    var cableType by remember { mutableStateOf("Câble Droit (PC <-> Switch)") }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Simulateur Câblage RJ45 (T568A / T568B)", style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = useT568B, onClick = { useT568B = true }, label = { Text("Norme T568B") })
                FilterChip(selected = !useT568B, onClick = { useT568B = false }, label = { Text("Norme T568A") })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = cableType.startsWith("Câble Droit"),
                    onClick = { cableType = "Câble Droit (PC <-> Switch)" },
                    label = { Text("Droit") }
                )
                FilterChip(
                    selected = cableType.startsWith("Câble Croisé"),
                    onClick = { cableType = "Câble Croisé (T568A <-> T568B)" },
                    label = { Text("Croisé") }
                )
            }
            Rj45PinoutDiagram(useT568B = useT568B)
            Text(
                text = "Configuration active : $cableType. Testeur RJ45 : LEDs 1-2-3-4-5-6-7-8 OK.",
                style = MaterialTheme.typography.bodySmall,
                color = JiaSuccess
            )
        }
    }
}

@Composable
private fun LinuxTerminalSandbox() {
    var cmdInput by remember { mutableStateOf("") }
    val terminalLines = remember {
        mutableStateListOf(
            "jia@academy-lab:~$ # Tapez 'help' pour voir les commandes Linux disponibles"
        )
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Bac à sable Terminal Linux (Ubuntu Bash)", style = MaterialTheme.typography.titleMedium)
            Surface(
                color = JiaNightDeep,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    terminalLines.takeLast(10).forEach { line ->
                        Text(
                            text = line,
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = JiaWhite
                        )
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = cmdInput,
                    onValueChange = { cmdInput = it },
                    modifier = Modifier.weight(1f).testTag("linux_sim_input"),
                    placeholder = { Text("ex: ls -la, ip a, chmod 750, help") },
                    singleLine = true
                )
                Button(
                    onClick = {
                        val cmd = cmdInput.trim()
                        if (cmd.isNotBlank()) {
                            if (cmd.lowercase() == "clear") {
                                terminalLines.clear()
                                terminalLines.add("jia@academy-lab:~$ # Terminal réinitialisé (tapez 'help')")
                            } else {
                                terminalLines.add("jia@academy-lab:~$ $cmd")
                                terminalLines.add(executeSimulatedLinuxCommand(cmd))
                            }
                            cmdInput = ""
                        }
                    },
                    modifier = Modifier.testTag("linux_sim_run")
                ) {
                    Text("Exec")
                }
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(listOf("pwd", "ls -la", "ip a", "uname -a", "clear")) { quick ->
                    FilterChip(
                        selected = false,
                        onClick = {
                            if (quick == "clear") {
                                terminalLines.clear()
                                terminalLines.add("jia@academy-lab:~$ # Terminal réinitialisé (tapez 'help')")
                            } else {
                                terminalLines.add("jia@academy-lab:~$ $quick")
                                terminalLines.add(executeSimulatedLinuxCommand(quick))
                            }
                        },
                        label = { Text(quick) }
                    )
                }
            }
        }
    }
}

private fun executeSimulatedLinuxCommand(raw: String): String {
    val cmd = raw.trim().lowercase()
    return when {
        cmd == "help" -> "Commandes : pwd, ls, ls -la, whoami, uname -a, ip a, df -h, chmod 750 script.sh, clear"
        cmd == "pwd" -> "/home/jia/tp_linux"
        cmd.startsWith("ls") -> "drwxr-xr-x 2 jia jia 4096 tp_reseaux/\n-rw-r--r-- 1 jia jia  512 notes_h4.txt\n-rwxr-x--- 1 jia jia 1024 backup.sh"
        cmd == "whoami" -> "jia_apprenant"
        cmd == "uname -a" -> "Linux jia-academy 6.8.0-ubuntu #1 SMP x86_64 GNU/Linux"
        cmd.startsWith("ip a") -> "2: eth0: <BROADCAST,MULTICAST,UP>\n    inet 192.168.10.25/24 brd 192.168.10.255 scope global eth0"
        cmd.startsWith("df") -> "/dev/nvme0n1p2  120G   34G   80G  30% /"
        cmd.startsWith("chmod") -> "Permissions mises à jour sur la cible (simulation pédagogique)."
        cmd == "clear" -> "Terminal réinitialisé."
        else -> "bash: ${raw.substringBefore(" ")}: commande non reconnue dans le bac à sable (tapez 'help')."
    }
}
