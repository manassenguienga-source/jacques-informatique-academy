package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPolicyScreen(
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.privacy_policy_title), maxLines = 1) },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("privacy_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Retour"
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
                .testTag("privacy_policy_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Card(
                    modifier = Modifier
                        .widthIn(max = 760.dp)
                        .fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PrivacyTip,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary
                            )
                            Column {
                                Text(
                                    text = "Jacques Informatique Academy (JIA)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = "Dernière mise à jour : Décembre 2026 • Conforme Google Play",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                        Text(
                            text = "Votre vie privée est essentielle. Cette politique explique quelles données sont collectées, pourquoi elles sont utilisées, comment elles sont protégées et comment demander leur suppression.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            item {
                PrivacySectionCard(
                    icon = Icons.Rounded.Lock,
                    title = "1. Authentification & Données collectées",
                    bullets = listOf(
                        "Connexion sécurisée Google Sign-In (Jetpack Credential Manager & Firebase Authentication) : identifiant unique (UID), nom d'affichage, adresse e-mail (utilisée pour la gestion de compte et l'accès administrateur) et URL de photo de profil publique.",
                        "Données pédagogiques : filière technique sélectionnée (H3, H4, H5, Étudiant, Technicien, Pro), cours favoris, formations terminées, points XP, badges, progression des chapitres, résultats aux quiz et avancée des travaux pratiques.",
                        "Photo de profil personnalisée : choisie uniquement via le sélecteur système Android (Photo Picker). L'application ne demande jamais d'accès global à vos photos ou fichiers."
                    )
                )
            }

            item {
                PrivacySectionCard(
                    icon = Icons.Rounded.CloudDone,
                    title = "2. Stockage hors connexion & Synchronisation Cloud",
                    bullets = listOf(
                        "Sur votre appareil : Room et DataStore conservent localement vos cours téléchargés pour le mode hors connexion, vos préférences de thème (clair/sombre) et la file locale des quiz/TP réalisés sans Internet.",
                        "Dans le Cloud (Google Firebase Firestore) : votre profil et votre progression sont stockés sous votre espace privé (users/{uid}) avec chiffrement en transit (HTTPS/TLS) et au repos.",
                        "Contrôle d'accès : chaque utilisateur accède uniquement à ses propres données grâce aux règles de sécurité Firestore et à la protection Firebase App Check."
                    )
                )
            }

            item {
                PrivacySectionCard(
                    icon = Icons.Rounded.AutoAwesome,
                    title = "3. Assistant Pédagogique JIA AI (Gemini)",
                    bullets = listOf(
                        "Les questions que vous envoyez dans JIA AI sont transmises de façon sécurisée via Firebase AI Logic (Gemini) pour fournir des explications techniques, dépannages et quiz adaptés à votre niveau.",
                        "L'historique des échanges JIA AI est conservé localement sur votre appareil et vous pouvez l'effacer à tout moment depuis l'écran JIA AI.",
                        "Par mesure de prudence, ne saisissez jamais de mots de passe, numéros bancaires ou données personnelles sensibles dans l'assistant."
                    )
                )
            }

            item {
                PrivacySectionCard(
                    icon = Icons.Rounded.Shield,
                    title = "4. Permissions, Publicité & Partage de données",
                    bullets = listOf(
                        "Aucune publicité tierce et aucun suivi publicitaire : l'application n'utilise pas l'identifiant publicitaire (AD_ID) et ne vend ni ne loue jamais vos données.",
                        "Permissions strictement minimales : uniquement INTERNET et ACCESS_NETWORK_STATE pour la synchronisation cloud, l'état hors connexion et JIA AI."
                    )
                )
            }

            item {
                PrivacySectionCard(
                    icon = Icons.Rounded.DeleteForever,
                    title = "5. Conservation, Contrôle & Suppression des données",
                    bullets = listOf(
                        "Suppression locale : vous pouvez retirer vos cours hors connexion (Profil > Téléchargements Hors Connexion), effacer vos discussions JIA AI ou vous déconnecter à tout moment.",
                        "Suppression complète du compte : pour supprimer définitivement votre profil et toutes vos données stockées dans Firebase Firestore, envoyez un e-mail à manassenguienga@gmail.com avec l'objet « Suppression de compte JIA » et l'adresse Google associée."
                    )
                )
            }

            item {
                PrivacySectionCard(
                    icon = Icons.Rounded.School,
                    title = "6. Cadre pédagogique & Certifications",
                    bullets = listOf(
                        stringResource(R.string.cert_disclaimer),
                        stringResource(R.string.official_curriculum_notice)
                    )
                )
            }

            item {
                Card(
                    modifier = Modifier
                        .widthIn(max = 760.dp)
                        .fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Email,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text("Contact & Support Confidentialité", style = MaterialTheme.typography.titleSmall)
                            Text(
                                text = "Jacques Informatique Academy — manassenguienga@gmail.com",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PrivacySectionCard(
    icon: ImageVector,
    title: String,
    bullets: List<String>
) {
    Card(
        modifier = Modifier
            .widthIn(max = 760.dp)
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                Text(title, style = MaterialTheme.typography.titleMedium)
            }
            bullets.forEach { bullet ->
                Text(
                    text = "• $bullet",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
