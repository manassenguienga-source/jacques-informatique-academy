package com.example.data.curriculum

import com.example.domain.model.BadgeDefinition
import com.example.domain.model.CourseLevel
import com.example.domain.model.Department
import com.example.domain.model.GlossaryTerm
import com.example.domain.model.LibraryResource
import com.example.domain.model.PracticalLabTp
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizExam
import com.example.domain.model.QuizQuestion

object LabsQuizzesAndLibraryCatalog {

    val practicalLabs: List<PracticalLabTp> by lazy {
        listOf(
        PracticalLabTp(
            id = "tp_1_components",
            title = "TP 1 : Identifier les composants d'un ordinateur",
            department = Department.MAINTENANCE,
            level = CourseLevel.DEBUTANT,
            objective = "Reconnaître visuellement et fonctionnellement chaque composant interne et connecteur d'une unité centrale.",
            materials = listOf("Unité centrale ouverte (ou simulateur PC JIA)", "Bracelet antistatique", "Lampe torche"),
            prerequisites = listOf("Cours A1 : Architecture d'un ordinateur"),
            instructions = "Observez la carte mère, repérez le socket CPU, les slots RAM, les ports PCIe/SATA/M.2 et les connecteurs d'alimentation.",
            detailedSteps = listOf(
                "Couper l'alimentation et toucher une partie métallique reliée à la terre (ESD).",
                "Localiser le socket processeur sous le ventirad et vérifier le verrouillage.",
                "Identifier les slots DIMM DDR4/DDR5 (slots A2/B2 pour le Dual-Channel).",
                "Repérer le connecteur ATX 24 broches et EPS 4+4 CPU de l'alimentation.",
                "Distinguer un port SATA III d'un emplacement M.2 NVMe."
            ),
            expectedResult = "Tableau complet identifiant le nom, le rôle et le type de connecteur de 8 composants clés.",
            commonErrors = listOf("Confondre le câble EPS 8 broches CPU avec le câble PCIe 6+2 GPU", "Insérer la RAM à l'envers"),
            correction = "Le câble CPU est marqué CPU (4+4), le câble GPU est marqué PCIe (6+2). L'encoche de la RAM impose un seul sens d'insertion.",
            validationQuestions = listOf("Quelle est la différence entre mémoire volatile (RAM) et stockage permanent (SSD) ?", "À quoi sert le connecteur ATX 24 broches ?"),
            simulatorTag = "SIM_HARDWARE"
        ),
        PracticalLabTp(
            id = "tp_2_diagnose",
            title = "TP 2 : Diagnostiquer une panne matérielle (Écran noir)",
            department = Department.MAINTENANCE,
            level = CourseLevel.INTERMEDIAIRE,
            objective = "Appliquer la méthode par élimination sur un PC qui s'allume sans affichage vidéo.",
            materials = listOf("PC en panne simulée", "Barrette RAM de test", "Écran et câble HDMI fonctionnels"),
            prerequisites = listOf("Cours D1 : Dépannage écran noir"),
            instructions = "Procédez étape par étape sans remplacer les pièces au hasard.",
            detailedSteps = listOf(
                "Vérifier l'alimentation murale, le câble vidéo et l'entrée HDMI du moniteur.",
                "Lire les LED de diagnostic (CPU, DRAM, VGA, BOOT) sur la carte mère.",
                "Débrancher les périphériques non essentiels (disques, USB).",
                "Tester une seule barrette RAM dans le slot A2 puis nettoyer les contacts.",
                "Effectuer un Clear CMOS si l'affichage reste absent."
            ),
            expectedResult = "Identification précise de l'étage fautif et retour à l'affichage du logo BIOS/UEFI.",
            commonErrors = listOf("Oublier de couper le secteur avant de manipuler la RAM", "Laisser un câble vidéo branché sur la carte mère alors qu'un GPU dédié est installé"),
            correction = "Avec un GPU dédié installé, l'affichage sort exclusivement par les ports du GPU (sauf réglage multi-écran UEFI).",
            validationQuestions = listOf("Que signifie une LED DRAM allumée fixe ?", "Pourquoi tester en configuration minimale ?"),
            simulatorTag = "SIM_HARDWARE"
        ),
        PracticalLabTp(
            id = "tp_3_install_win",
            title = "TP 3 : Installer Windows 10/11 en mode UEFI/GPT",
            department = Department.OS,
            level = CourseLevel.INTERMEDIAIRE,
            objective = "Réaliser une installation propre de Windows 10/11 sur un SSD configuré en GPT.",
            materials = listOf("Clé USB Windows bootable (8 Go+)", "PC ou VM avec UEFI activé"),
            prerequisites = listOf("Cours Windows 10 & 11 : UEFI/GPT"),
            instructions = "Démarrez sur la clé USB et vérifiez l'absence d'erreur de partitionnement.",
            detailedSteps = listOf(
                "Entrer dans le menu Boot (F12/F8) et sélectionner 'UEFI: NomDeLaCléUSB'.",
                "Choisir la langue (Français) puis cliquer sur 'Installer maintenant'.",
                "Sélectionner l'édition puis 'Installation personnalisée'.",
                "Supprimer les anciennes partitions système uniquement après sauvegarde et installer sur l'espace non alloué.",
                "Finaliser la configuration OOBE et installer les pilotes constructeurs."
            ),
            expectedResult = "Windows démarre en mode UEFI avec table GPT (vérifiable via msinfo32).",
            commonErrors = listOf("Booter la clé en mode Legacy alors que le disque est en GPT", "Formater le mauvais disque dur"),
            correction = "Ouvrir l'invite (Shift+F10) pendant l'installation et vérifier les disques avec 'diskpart -> list disk'.",
            validationQuestions = listOf("Quelle commande vérifie si Windows est installé en UEFI ?", "Quel est le rôle de la partition EFI ?")
        ),
        PracticalLabTp(
            id = "tp_4_install_linux",
            title = "TP 4 : Installer Ubuntu / Linux Mint en Machine Virtuelle ou Dual Boot",
            department = Department.OS,
            level = CourseLevel.INTERMEDIAIRE,
            objective = "Déployer une distribution Linux fonctionnelle avec point de montage racine / et gestionnaire GRUB.",
            materials = listOf("Clé USB Linux ou VM VirtualBox", "ISO Ubuntu LTS / Linux Mint"),
            prerequisites = listOf("Cours Linux : Distributions et FHS"),
            instructions = "Testez d'abord en session Live avant de lancer l'installateur Ubiquity/Calamares.",
            detailedSteps = listOf(
                "Démarrer sur l'image ISO et sélectionner 'Essayer Ubuntu/Mint'.",
                "Vérifier le réseau et lancer l'assistant d'installation.",
                "Choisir le partitionnement manuel : / en ext4 (30 Go+) et /boot/efi partagé sans formatage si Dual Boot.",
                "Créer l'utilisateur administrateur (sudo) et mot de passe fort.",
                "Redémarrer, retirer la clé USB et exécuter 'sudo apt update'."
            ),
            expectedResult = "Menu GRUB opérationnel et système Linux mis à jour.",
            commonErrors = listOf("Cocher 'Formater' sur la partition EFI Windows existante"),
            correction = "Conserver la partition EFI existante intacte permet à GRUB de détecter Windows via os-prober.",
            validationQuestions = listOf("Quel système de fichiers est utilisé par défaut sous Ubuntu ?", "À quoi sert GRUB ?"),
            simulatorTag = "SIM_LINUX"
        ),
        PracticalLabTp(
            id = "tp_5_usb_boot",
            title = "TP 5 : Créer une clé USB bootable avec Rufus / Ventoy",
            department = Department.OS,
            level = CourseLevel.DEBUTANT,
            objective = "Créer un média d'installation fiable compatible UEFI et/ou Legacy.",
            materials = listOf("Clé USB 8 Go ou 16 Go", "Fichier ISO officiel", "Logiciel Rufus ou Ventoy"),
            prerequisites = listOf("Notions BIOS/UEFI et GPT/MBR"),
            instructions = "Sauvegardez le contenu de la clé USB avant toute écriture.",
            detailedSteps = listOf(
                "Vérifier l'empreinte SHA-256 de l'ISO téléchargée.",
                "Sélectionner le périphérique USB exact dans Rufus.",
                "Choisir l'ISO et définir Schéma de partition = GPT, Système cible = UEFI.",
                "Lancer la création et attendre le statut 'PRÊT'.",
                "Éjecter proprement la clé avant de la débrancher."
            ),
            expectedResult = "Clé USB reconnue au menu Boot UEFI de la machine cible.",
            commonErrors = listOf("Choisir MBR pour un PC moderne en Secure Boot pur"),
            correction = "Utiliser GPT + FAT32 (ou Ventoy) pour compatibilité UEFI optimale.",
            validationQuestions = listOf("Pourquoi vérifier le hash SHA-256 d'une ISO ?", "Quelle différence entre Rufus et Ventoy ?")
        ),
        PracticalLabTp(
            id = "tp_6_partition",
            title = "TP 6 : Partitionner un disque dur / SSD sans perte de données",
            department = Department.OS,
            level = CourseLevel.INTERMEDIAIRE,
            objective = "Réduire un volume principal et créer une partition dédiée aux données (D:).",
            materials = listOf("PC Windows (Gestion des disques) ou Linux (GParted)"),
            prerequisites = listOf("Sauvegarde préalable obligatoire"),
            instructions = "Séparez le système (C:) des documents personnels (D:) pour faciliter les réinstallations.",
            detailedSteps = listOf(
                "Ouvrir diskmgmt.msc (Windows) ou GParted (Linux).",
                "Cliquer droit sur C: -> 'Réduire le volume'.",
                "Saisir l'espace à libérer en Mo (ex. 51200 Mo pour 50 Go).",
                "Cliquer droit sur l'espace non alloué -> 'Nouveau volume simple'.",
                "Formater en NTFS (Windows) ou ext4 (Linux) avec étiquette 'DATA'."
            ),
            expectedResult = "Nouvelle partition DATA prête et système C: intact.",
            commonErrors = listOf("Confondre 'Supprimer le volume' avec 'Réduire le volume'"),
            correction = "Toujours utiliser 'Réduire' (Shrink) pour libérer de l'espace sans effacer les fichiers existants.",
            validationQuestions = listOf("Combien de Mo font 10 Go ?", "Pourquoi séparer la partition système des données ?")
        ),
        PracticalLabTp(
            id = "tp_7_ip_config",
            title = "TP 7 : Configurer une adresse IP statique et tester le réseau",
            department = Department.RESEAUX,
            level = CourseLevel.DEBUTANT,
            objective = "Attribuer une adresse IPv4 statique, un masque, une passerelle et un DNS puis valider par ping.",
            materials = listOf("PC Windows ou Linux", "Simulateur IP JIA"),
            prerequisites = listOf("Cours IPv4 & Masques"),
            instructions = "Utilisez le réseau 192.168.10.0/24 avec passerelle 192.168.10.1.",
            detailedSteps = listOf(
                "Ouvrir les paramètres de la carte réseau (ncpa.cpl ou nmcli).",
                "Passer IPv4 de DHCP à Manuel.",
                "Entrer IP: 192.168.10.25, Masque: 255.255.255.0, Passerelle: 192.168.10.1.",
                "Renseigner DNS primaire: 192.168.10.1 et secondaire: 8.8.8.8.",
                "Vérifier avec 'ipconfig /all' (ou 'ip addr') puis 'ping 192.168.10.1'."
            ),
            expectedResult = "0% de perte de paquets lors du ping vers la passerelle et résolution DNS fonctionnelle.",
            commonErrors = listOf("Conflit d'adresse IP (deux PC avec la même IP)", "Masque incorrect empêchant de joindre la passerelle"),
            correction = "Vérifier que l'IP choisie est hors de la plage d'attribution automatique du serveur DHCP.",
            validationQuestions = listOf("Que signifie 127.0.0.1 ?", "Quel utilitaire affiche la route prise par un paquet ?"),
            simulatorTag = "SIM_NETWORK"
        ),
        PracticalLabTp(
            id = "tp_8_lan",
            title = "TP 8 : Créer un réseau local (LAN) entre plusieurs postes",
            department = Department.RESEAUX,
            level = CourseLevel.INTERMEDIAIRE,
            objective = "Interconnecter 3 PC via un Switch sur le même sous-réseau et valider la communication.",
            materials = listOf("1 Switch 8 ports", "3 PC", "3 câbles RJ45 droits"),
            prerequisites = listOf("TP 7 : Configuration IP"),
            instructions = "Planifiez le plan d'adressage 192.168.50.0/24 avant de câbler.",
            detailedSteps = listOf(
                "Relier chaque PC à un port du Switch avec un câble RJ45 droit.",
                "Vérifier l'allumage des voyants Link (verts/ambre) sur les ports du Switch.",
                "Configurer PC1 (.10), PC2 (.11), PC3 (.12) avec masque 255.255.255.0.",
                "Désactiver temporairement le blocage ICMP dans le pare-feu si nécessaire.",
                "Tester les pings croisés entre PC1, PC2 et PC3."
            ),
            expectedResult = "Tous les postes communiquent en LAN avec une latence < 2 ms.",
            commonErrors = listOf("Oublier que le pare-feu Windows bloque les pings entrants par défaut (Profil Public)"),
            correction = "Basculer le profil réseau sur 'Privé' ou autoriser ICMPv4-In.",
            validationQuestions = listOf("Quelle adresse identifie les cartes réseau au niveau 2 ?", "Faut-il obligatoirement un routeur pour 3 PC sur un même Switch ?"),
            simulatorTag = "SIM_NETWORK"
        ),
        PracticalLabTp(
            id = "tp_9_rj45",
            title = "TP 9 : Réaliser un câblage RJ45 (Norme T568B)",
            department = Department.RESEAUX,
            level = CourseLevel.DEBUTANT,
            objective = "Sertir un câble Ethernet Cat5e/Cat6 conforme à la norme T568B et le tester.",
            materials = listOf("Câble UTP Cat6", "2 connecteurs RJ45", "Pince à sertir", "Testeur RJ45"),
            prerequisites = listOf("Cours Câblage RJ45 T568A/T568B"),
            instructions = "Respectez scrupuleusement l'ordre des 8 fils de gauche à droite, clip vers le bas.",
            detailedSteps = listOf(
                "Dénuder la gaine extérieure sur 2,5 cm sans entailler les paires torsadées.",
                "Détorsader et aligner les fils selon T568B : BO, O, BV, B, BB, V, BM, M.",
                "Couper bien droit à 1,3 cm de la gaine.",
                "Insérer jusqu'au fond du connecteur RJ45 (la gaine entre dans le serre-câble).",
                "Sertir fermement avec la pince puis vérifier la séquence 1 à 8 sur le testeur."
            ),
            expectedResult = "Les LEDs 1 à 8 s'allument dans l'ordre exact aux deux extrémités du testeur.",
            commonErrors = listOf("Inverser les fils Blanc-Vert (3) et Blanc-Bleu (5)", "Gaine non maintenue dans le connecteur"),
            correction = "Utiliser le simulateur RJ45 JIA pour mémoriser l'ordre des 8 couleurs avant de sertir.",
            validationQuestions = listOf("Quelles broches assurent la transmission et réception en 100BASE-TX ?", "Quand utilise-t-on un câble croisé ?"),
            simulatorTag = "SIM_RJ45"
        ),
        PracticalLabTp(
            id = "tp_10_router",
            title = "TP 10 : Configurer un routeur et une passerelle inter-réseaux",
            department = Department.RESEAUX,
            level = CourseLevel.AVANCE,
            objective = "Configurer les interfaces LAN/WAN d'un routeur et activer le routage + DHCP.",
            materials = listOf("Routeur Cisco (ou Packet Tracer)", "Câble console / Terminal"),
            prerequisites = listOf("TP 8 + Cours Cisco Packet Tracer"),
            instructions = "Interconnectez le réseau 192.168.1.0/24 (G0/0) et 192.168.2.0/24 (G0/1).",
            detailedSteps = listOf(
                "Passer en mode privilégié puis configuration globale (enable -> conf t).",
                "Configurer G0/0 : ip address 192.168.1.1 255.255.255.0 + no shutdown.",
                "Configurer G0/1 : ip address 192.168.2.1 255.255.255.0 + no shutdown.",
                "Vérifier la table de routage avec 'show ip route'.",
                "Sauvegarder la configuration en NVRAM ('copy running-config startup-config')."
            ),
            expectedResult = "Les PC du réseau .1.0/24 pingent ceux du réseau .2.0/24 via le routeur.",
            commonErrors = listOf("Oublier la commande 'no shutdown' sur les interfaces routeur", "Oublier la passerelle par défaut sur les PC"),
            correction = "Sur un routeur Cisco, toutes les interfaces sont éteintes (administratively down) par défaut.",
            validationQuestions = listOf("Quelle commande affiche l'état de toutes les interfaces ?", "Pourquoi sauvegarder dans startup-config ?"),
            simulatorTag = "SIM_NETWORK"
        ),
        PracticalLabTp(
            id = "tp_11_prog_c",
            title = "TP 11 : Écrire et compiler un programme en C",
            department = Department.PROGRAMMATION,
            level = CourseLevel.INTERMEDIAIRE,
            objective = "Créer un programme C calculant la moyenne d'une classe avec fonctions et pointeurs.",
            materials = listOf("Compilateur GCC", "Éditeur VS Code ou Code::Blocks"),
            prerequisites = listOf("Cours Langage C"),
            instructions = "Respectez le typage strict et testez les cas limites (N=0).",
            detailedSteps = listOf(
                "Créer le fichier moyenne.c et inclure <stdio.h>.",
                "Déclarer une fonction float calculerMoyenne(float t[], int n).",
                "Lire N notes saisies par l'utilisateur avec scanf.",
                "Compiler avec 'gcc -Wall moyenne.c -o moyenne'.",
                "Exécuter ./moyenne et vérifier la sortie."
            ),
            expectedResult = "Compilation sans avertissement (-Wall) et affichage exact de la moyenne.",
            commonErrors = listOf("Oublier '&' dans scanf(\"%f\", &note)", "Division entière au lieu de division flottante"),
            correction = "Utiliser 0.0f ou caster (float)somme / n pour éviter la troncature entière.",
            validationQuestions = listOf("À quoi sert le drapeau -Wall dans gcc ?", "Que fait l'opérateur & dans scanf ?"),
            simulatorTag = "SIM_CODE"
        ),
        PracticalLabTp(
            id = "tp_12_html",
            title = "TP 12 : Créer une page web HTML5/CSS3 responsive",
            department = Department.PROGRAMMATION,
            level = CourseLevel.DEBUTANT,
            objective = "Construire une page de présentation JIA structurée avec formulaire et mise en page Flexbox.",
            materials = listOf("Navigateur web", "Éditeur de code"),
            prerequisites = listOf("Cours Développement Web"),
            instructions = "Utilisez des balises sémantiques et vérifiez l'affichage sur mobile.",
            detailedSteps = listOf(
                "Créer index.html avec <!DOCTYPE html>, <meta viewport> et <title>.",
                "Structurer <header>, <nav>, <main> avec 3 cartes et <footer>.",
                "Lier style.css et utiliser display: flex; flex-wrap: wrap; gap: 16px.",
                "Ajouter un formulaire de contact avec champs email et message.",
                "Ouvrir dans le navigateur et tester le mode responsive (F12)."
            ),
            expectedResult = "Page claire qui s'adapte sans défilement horizontal sur écran mobile.",
            commonErrors = listOf("Oublier <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">"),
            correction = "Sans la balise viewport, les navigateurs mobiles dézooment la page bureau.",
            validationQuestions = listOf("Quelle propriété CSS aligne des cartes horizontalement ?", "Pourquoi utiliser <main> plutôt que <div> partout ?"),
            simulatorTag = "SIM_CODE"
        ),
        PracticalLabTp(
            id = "tp_13_python",
            title = "TP 13 : Écrire un programme Python d'analyse de notes",
            department = Department.PROGRAMMATION,
            level = CourseLevel.DEBUTANT,
            objective = "Manipuler listes, dictionnaires et fichiers en Python pour gérer un relevé scolaire H4.",
            materials = listOf("Python 3.x", "Éditeur VS Code / Thonny"),
            prerequisites = listOf("Cours Python"),
            instructions = "Générez un rapport texte automatique des résultats.",
            detailedSteps = listOf(
                "Créer un dictionnaire associant chaque matière H4 à sa note.",
                "Calculer la moyenne générale via sum() et len().",
                "Identifier la matière la plus forte et celle à renforcer.",
                "Enregistrer le bilan dans bilan_h4.txt avec 'with open(...)'.",
                "Exécuter 'python3 bilan.py' et relire le fichier généré."
            ),
            expectedResult = "Fichier bilan_h4.txt créé avec succès contenant la moyenne et les recommandations.",
            commonErrors = listOf("Erreur d'indentation (mélange espaces/tabulations)"),
            correction = "Configurer l'éditeur pour insérer 4 espaces par tabulation.",
            validationQuestions = listOf("Pourquoi utiliser 'with open(...)' ?", "Quelle méthode retourne les paires clé/valeur d'un dictionnaire ?"),
            simulatorTag = "SIM_CODE"
        )
    )
    }

    val quizzes: List<QuizExam> by lazy {
        listOf(
        QuizExam(
            id = "quiz_maint_diag",
            title = "Évaluation Maintenance & Dépannage PC",
            department = Department.MAINTENANCE,
            level = CourseLevel.INTERMEDIAIRE,
            timeLimitMinutes = 10,
            questions = listOf(
                QuizQuestion(
                    id = "qm1",
                    type = QuestionType.QCM,
                    prompt = "Un PC démarre (ventilateurs actifs) mais n'affiche rien à l'écran et la LED DRAM reste allumée. Quelle est la première vérification pertinente ?",
                    options = listOf(
                        "Formater immédiatement le disque dur",
                        "Tester une barrette de RAM à la fois et nettoyer ses contacts",
                        "Remplacer le câble Ethernet RJ45",
                        "Flasher l'UEFI sans affichage"
                    ),
                    correctOptionIndex = 1,
                    explanation = "La LED DRAM signale un problème d'initialisation de la mémoire vive : réinsérer ou tester une seule barrette résout la majorité des cas.",
                    topicTag = "Diagnostic RAM / POST"
                ),
                QuizQuestion(
                    id = "qm2",
                    type = QuestionType.VRAI_FAUX,
                    prompt = "Vrai ou Faux : Un SSD NVMe M.2 utilise le bus PCIe pour atteindre des débits nettement supérieurs au SATA III (600 Mo/s).",
                    options = listOf("Vrai", "Faux"),
                    correctOptionIndex = 0,
                    explanation = "Vrai ! Le protocole NVMe sur lignes PCIe supprime le goulot d'étranglement AHCI/SATA.",
                    topicTag = "Stockage SSD NVMe"
                ),
                QuizQuestion(
                    id = "qm3",
                    type = QuestionType.QCM,
                    prompt = "Quelle commande Windows répare les fichiers système protégés corrompus ?",
                    options = listOf("ipconfig /flushdns", "sfc /scannow", "ping 127.0.0.1", "mkdir repair"),
                    correctOptionIndex = 1,
                    explanation = "System File Checker (sfc /scannow) vérifie l'intégrité des fichiers système Windows et remplace ceux qui sont endommagés.",
                    topicTag = "Maintenance logicielle Windows"
                ),
                QuizQuestion(
                    id = "qm4",
                    type = QuestionType.OUVERT,
                    prompt = "Question ouverte : Citez 3 précautions indispensables avant de dépoussiérer l'intérieur d'un ordinateur de bureau.",
                    options = emptyList(),
                    correctOptionIndex = 0,
                    openSampleAnswer = "1) Débrancher le câble secteur et décharger les condensateurs (appui 5s sur Power). 2) Se décharger de l'électricité statique (ESD). 3) Bloquer les pales des ventilateurs avant d'utiliser de l'air sec.",
                    explanation = "Ces 3 règles évitent les courts-circuits, les décharges électrostatiques et l'usure prématurée des ventilateurs.",
                    topicTag = "Sécurité ESD & Entretien"
                )
            )
        ),
        QuizExam(
            id = "quiz_ccna_prep",
            title = "Prépa Certification Cisco CCNA : Réseaux & Sous-réseaux",
            department = Department.RESEAUX,
            level = CourseLevel.AVANCE,
            timeLimitMinutes = 15,
            isCertificationPrep = true,
            certificationLabel = "Prépa Cisco CCNA (Entraînement non officiel)",
            questions = listOf(
                QuizQuestion(
                    id = "qccna1",
                    type = QuestionType.QCM,
                    prompt = "Combien d'adresses IP d'hôtes utilisables offre un sous-réseau /26 (255.255.255.192) ?",
                    options = listOf("30", "62", "64", "126"),
                    correctOptionIndex = 1,
                    explanation = "32 - 26 = 6 bits hôtes. 2^6 - 2 = 64 - 2 = 62 adresses utilisables.",
                    topicTag = "Calcul CIDR / Sous-réseaux"
                ),
                QuizQuestion(
                    id = "qccna2",
                    type = QuestionType.QCM,
                    prompt = "À quelle couche du modèle OSI opère un commutateur (Switch) Ethernet classique ?",
                    options = listOf("Couche 1 - Physique", "Couche 2 - Liaison de données", "Couche 3 - Réseau", "Couche 4 - Transport"),
                    correctOptionIndex = 1,
                    explanation = "Le Switch lit les adresses MAC (couche 2) dans sa table CAM pour acheminer les trames.",
                    topicTag = "Modèle OSI"
                ),
                QuizQuestion(
                    id = "qccna3",
                    type = QuestionType.QCM,
                    prompt = "Quelle commande Cisco IOS configure un port de switch pour transporter plusieurs VLAN vers un routeur ?",
                    options = listOf("switchport mode access", "switchport mode trunk", "no ip routing", "ip dhcp excluded-address"),
                    correctOptionIndex = 1,
                    explanation = "Le mode trunk (802.1Q) ajoute une étiquette VLAN aux trames pour multiplexer plusieurs VLAN sur un seul lien.",
                    topicTag = "VLAN & Trunk 802.1Q"
                ),
                QuizQuestion(
                    id = "qccna4",
                    type = QuestionType.VRAI_FAUX,
                    prompt = "Vrai ou Faux : Dans la norme RJ45 T568B, la broche 1 est Blanc-Orange et la broche 2 est Orange.",
                    options = listOf("Vrai", "Faux"),
                    correctOptionIndex = 0,
                    explanation = "Vrai ! T568B commence par la paire Orange (Blanc-Orange en 1, Orange en 2).",
                    topicTag = "Câblage RJ45"
                )
            )
        ),
        QuizExam(
            id = "quiz_comptia_a_plus",
            title = "Prépa CompTIA A+ & Linux Essentials",
            department = Department.OS,
            level = CourseLevel.INTERMEDIAIRE,
            timeLimitMinutes = 12,
            isCertificationPrep = true,
            certificationLabel = "Prépa CompTIA A+ / Linux Essentials",
            questions = listOf(
                QuizQuestion(
                    id = "qca1",
                    type = QuestionType.QCM,
                    prompt = "Quelle commande Linux attribue les droits rwxr-x--- (lecture/écriture/exécution propriétaire, lecture/exécution groupe, aucun droit autres) ?",
                    options = listOf("chmod 777 fichier", "chmod 750 fichier", "chmod 644 fichier", "chown 750 fichier"),
                    correctOptionIndex = 1,
                    explanation = "rwx = 4+2+1 = 7, r-x = 4+0+1 = 5, --- = 0 -> 750.",
                    topicTag = "Permissions Linux"
                ),
                QuizQuestion(
                    id = "qca2",
                    type = QuestionType.QCM,
                    prompt = "Quel duo microprogramme / table de partition est requis pour Windows 11 avec Secure Boot ?",
                    options = listOf("BIOS Legacy + MBR", "UEFI + GPT", "BIOS Legacy + FAT16", "MBR + EXT4"),
                    correctOptionIndex = 1,
                    explanation = "Windows 11 requiert UEFI, GPT, TPM 2.0 et Secure Boot.",
                    topicTag = "UEFI & GPT"
                ),
                QuizQuestion(
                    id = "qca3",
                    type = QuestionType.VRAI_FAUX,
                    prompt = listOf("Vrai ou Faux : Le protocole DHCP fonctionne selon la séquence DORA (Discover, Offer, Request, Acknowledge).").first(),
                    options = listOf("Vrai", "Faux"),
                    correctOptionIndex = 0,
                    explanation = "Vrai ! DORA décrit les 4 échanges entre le client et le serveur DHCP.",
                    topicTag = "Services Réseau"
                )
            )
        ),
        QuizExam(
            id = "quiz_prog_h4",
            title = "Examen Blanc H4 : Algorithmique, C & Python",
            department = Department.PROGRAMMATION,
            level = CourseLevel.H4,
            timeLimitMinutes = 15,
            questions = listOf(
                QuizQuestion(
                    id = "qp1",
                    type = QuestionType.QCM,
                    prompt = "En langage C, que permet l'opérateur '&' placé devant une variable (ex. &x) ?",
                    options = listOf(
                        "Lire le contenu pointé par x",
                        "Obtenir l'adresse mémoire de la variable x",
                        "Multiplier x par 2",
                        "Libérer la mémoire"
                    ),
                    correctOptionIndex = 1,
                    explanation = "& est l'opérateur d'adresse en C ; * est l'opérateur de déréférencement.",
                    topicTag = "Pointeurs en C"
                ),
                QuizQuestion(
                    id = "qp2",
                    type = QuestionType.QCM,
                    prompt = "En Python, quel mot-clé définit le constructeur d'une classe ?",
                    options = listOf("construct", "__init__", "new", "init()"),
                    correctOptionIndex = 1,
                    explanation = "En Python, __init__(self, ...) initialise les attributs d'une nouvelle instance.",
                    topicTag = "POO Python"
                ),
                QuizQuestion(
                    id = "qp3",
                    type = QuestionType.PRATIQUE,
                    prompt = "Exercice pratique : Quelle est la sortie du code Python : notes = [12, 16, 14]; print(sum(notes)//len(notes)) ?",
                    options = listOf("14", "14.0", "42", "Erreur de syntaxe"),
                    correctOptionIndex = 0,
                    explanation = "sum(notes) = 42, len(notes) = 3, et // effectue une division entière -> 14.",
                    topicTag = "Opérateurs Python"
                )
            )
        )
    )
    }

    val libraryResources: List<LibraryResource> by lazy {
        listOf(
        LibraryResource(
            id = "lib_fiche_osi",
            title = "Fiche de Révision : Modèle OSI vs TCP/IP & Ports Usuels",
            category = "Réseaux",
            level = CourseLevel.INTERMEDIAIRE,
            docType = "Fiche de révision",
            summary = "Synthèse complète des 7 couches OSI, PDU associées et ports TCP/UDP à connaître (22, 53, 80, 443, 67/68).",
            content = """
                FICHE DE RÉVISION JIA — MODÈLE OSI & PORTS CLÉS
                ================================================
                7. Application  | Données  | HTTP(80), HTTPS(443), DNS(53), SSH(22), DHCP(67/68)
                6. Présentation | Données  | Chiffrement TLS, encodage UTF-8, compression
                5. Session      | Données  | Ouverture/Maintien/Fermeture de session
                4. Transport    | Segment  | TCP (fiable, 3-way handshake) / UDP (rapide)
                3. Réseau       | Paquet   | IPv4, IPv6, ICMP (ping), Routeurs
                2. Liaison      | Trame    | Adresses MAC (48 bits), Switch, VLAN 802.1Q
                1. Physique     | Bits     | Câble RJ45, Fibre optique, Ondes Wi-Fi

                Astuce mnémotechnique (bas -> haut) :
                Pour La Réseau Toujours S'appuyer Sur La Pratique Et L'Application.
            """.trimIndent()
        ),
        LibraryResource(
            id = "lib_guide_linux",
            title = "Aide-mémoire Terminal Linux (Ubuntu / Mint / Kali)",
            category = "Systèmes OS",
            level = CourseLevel.DEBUTANT,
            docType = "Guide technique",
            summary = "Les 25 commandes Linux indispensables pour administrer fichiers, droits, paquets et services.",
            content = """
                AIDE-MÉMOIRE TERMINAL LINUX — JIA
                =================================
                Fichiers : ls -la, cd, pwd, mkdir -p, cp -r, mv, rm -i, cat, less, grep -rn
                Droits   : chmod 755 <fichier>, chown user:group <fichier>
                Paquets  : sudo apt update && sudo apt upgrade -y, sudo apt install <pkg>
                Réseau   : ip a, ip route, ping -c 4 8.8.8.8, ss -tulnp, dig google.com
                Services : sudo systemctl status <svc>, sudo systemctl restart <svc>, journalctl -xe
                Disques  : lsblk, df -h, free -h, top / htop
            """.trimIndent()
        ),
        LibraryResource(
            id = "lib_fiche_maint",
            title = "Check-list Diagnostic Matériel & Codes Bips BIOS",
            category = "Maintenance",
            level = CourseLevel.INTERMEDIAIRE,
            docType = "Schéma & Check-list",
            summary = "Procédure d'intervention en atelier, mesures PSU et lecture des voyants POST.",
            content = """
                PROTOCOLE D'ATELIER JIA — DIAGNOSTIC PC
                =======================================
                1. Sécurité ESD + déconnexion secteur + décharge condensateurs.
                2. Inspection visuelle : condensateurs gonflés, traces de surchauffe, broches tordues.
                3. Mesures alimentation : +12V (jaune), +5V (rouge), +3.3V (orange).
                4. Test minimal : Carte mère + CPU + 1 RAM + Alimentation.
                5. Santé Disque : vérifier 'Reallocated Sectors Count' dans S.M.A.R.T.
            """.trimIndent()
        ),
        LibraryResource(
            id = "lib_guide_c",
            title = "Mémento Langage C & Algorithmique H3/H4/H5",
            category = "Programmation",
            level = CourseLevel.H4,
            docType = "Cours PDF (Texte structuré)",
            summary = "Types de base, printf/scanf, boucles, tableaux et pointeurs pour les séries techniques.",
            content = """
                MÉMENTO LANGAGE C — JIA
                =======================
                Types    : int (%d), float (%f), double (%lf), char (%c), char[] (%s)
                Pointeur : int x = 10; int *p = &x; // *p vaut 10
                Boucle   : for(int i = 0; i < n; i++) { ... }
                Fonction : int somme(int a, int b) { return a + b; }
                Compilation : gcc -Wall -Wextra programme.c -o programme
            """.trimIndent()
        )
    )
    }

    val glossaryTerms: List<GlossaryTerm> by lazy {
        listOf(
        GlossaryTerm("BIOS / UEFI", "Architecture & OS", "Microprogramme stocké sur la carte mère qui initialise le matériel (POST) et lance le système d'exploitation."),
        GlossaryTerm("CIDR", "Réseaux", "Classless Inter-Domain Routing : notation (/24, /26) indiquant le nombre de bits réseau du masque IPv4."),
        GlossaryTerm("DHCP", "Réseaux", "Dynamic Host Configuration Protocol : attribue automatiquement IP, masque, passerelle et DNS aux clients."),
        GlossaryTerm("DNS", "Réseaux", "Domain Name System : annuaire traduisant un nom de domaine (ex. google.com) en adresse IP."),
        GlossaryTerm("ESD", "Maintenance", "Electrostatic Discharge : décharge électrostatique pouvant détruire les circuits intégrés sans précaution."),
        GlossaryTerm("GPT", "Systèmes OS", "GUID Partition Table : table de partition moderne associée à l'UEFI, supportant les disques > 2 To."),
        GlossaryTerm("NVMe", "Maintenance", "Non-Volatile Memory Express : protocole haute vitesse exploitant directement le bus PCIe pour les SSD M.2."),
        GlossaryTerm("Pointeur", "Programmation", "Variable contenant l'adresse mémoire d'une autre variable (essentiel en Langage C)."),
        GlossaryTerm("S.M.A.R.T.", "Maintenance", "Système d'autosurveillance intégré aux HDD/SSD permettant d'anticiper les pannes disque."),
        GlossaryTerm("VLAN", "Réseaux", "Virtual LAN (IEEE 802.1Q) : segmentation logique d'un commutateur en plusieurs réseaux isolés.")
    )
    }

    val badges: List<BadgeDefinition> by lazy {
        listOf(
            BadgeDefinition("welcome_jia", "Pionnier JIA", "A rejoint Jacques Informatique Academy", 0),
            BadgeDefinition("first_course", "Premier Module", "A terminé sa première formation", 50),
            BadgeDefinition("lab_builder", "Technicien Lab", "A réussi un TP du JIA Practical Lab", 150),
            BadgeDefinition("net_architect", "Architecte Réseau", "Score >= 80% sur un quiz Réseaux/CCNA", 300),
            BadgeDefinition("jia_master", "Maître JIA", "A cumulé plus de 500 XP dans l'académie", 500)
        )
    }
}
