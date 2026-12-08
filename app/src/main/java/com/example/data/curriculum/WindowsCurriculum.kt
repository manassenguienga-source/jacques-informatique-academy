package com.example.data.curriculum

import com.example.domain.model.AcademyCourse
import com.example.domain.model.CourseChapter
import com.example.domain.model.CourseDiagramType
import com.example.domain.model.CourseErrorSolution
import com.example.domain.model.CourseLevel
import com.example.domain.model.CourseProcedure
import com.example.domain.model.CourseSubChapter
import com.example.domain.model.Department
import com.example.domain.model.GlossaryTerm
import com.example.domain.model.OsGuideStep
import com.example.domain.model.PracticalExercise
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizExam
import com.example.domain.model.QuizQuestion

object WindowsCurriculum {
    val courses: List<AcademyCourse> by lazy {
        listOf(
        AcademyCourse(
            id = "os_windows_install",
            title = "Windows 1 : Clé USB Bootable, UEFI/GPT & Installation complète",
            department = Department.OS,
            level = CourseLevel.DEBUTANT,
            subjectCategory = "Systèmes Windows",
            durationMinutes = 50,
            summary = "BIOS vs UEFI, MBR vs GPT, création d'une clé USB bootable avec Rufus/Media Creation Tool, partitionnement sécurisé et post-installation Windows 10/11.",
            introduction = "Savoir installer proprement Windows 10 ou Windows 11 est la compétence de base de tout technicien support. Ce cours vous guide pas à pas depuis le choix de l'ISO officielle jusqu'à la configuration UEFI/GPT, le partitionnement disque sans perte de données et l'installation des pilotes.",
            objectives = listOf(
                "Distinguer microprogramme BIOS Legacy / UEFI et tables de partitionnement MBR / GPT.",
                "Créer une clé USB d'installation bootable fiable (UEFI + GPT).",
                "Partitionner proprement un SSD/HDD lors de l'assistant d'installation Windows.",
                "Finaliser la post-installation : pilotes, mises à jour et point de restauration."
            ),
            prerequisites = listOf(
                "Disposer d'une clé USB de 8 Go minimum et d'une sauvegarde préalable des données du PC cible."
            ),
            diagramType = CourseDiagramType.PC_BOOT_POST,
            diagramCaption = "Chaîne de démarrage UEFI : Microprogramme UEFI -> Partition EFI (FAT32) -> bootmgfw.efi -> Noyau Windows.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "BIOS Legacy vs UEFI & MBR vs GPT",
                    overview = "Comprendre l'architecture logique d'amorçage et de partitionnement.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Pourquoi l'UEFI et le GPT sont indispensables aujourd'hui",
                            beginnerExplanation = "L'UEFI est le remplaçant moderne du vieux BIOS bleu/gris : il démarre plus vite, gère la souris et sécurise le démarrage. GPT est le format moderne de disque qui permet de dépasser 2 To.",
                            proDeepDive = "Le couple Legacy BIOS + MBR limite les disques à 2 To (adressage LBA 32 bits) et 4 partitions primaires. Le couple UEFI + GPT supporte les disques jusqu'à 9.4 Zo, jusqu'à 128 partitions primaires et stocke une copie redondante de l'en-tête GPT en fin de disque. Windows 11 exige officiellement UEFI, Secure Boot et TPM 2.0.",
                            warning = "Convertir un disque MBR en GPT avec diskpart clean efface toutes les données. Pour convertir sans perte sous Windows 10/11, utilisez mbr2gpt /validate puis mbr2gpt /convert après sauvegarde."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Création de la clé USB et Installation propre",
                    overview = "Préparer le média d'installation et configurer les partitions système.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Rufus vs Media Creation Tool et Partitionnement",
                            beginnerExplanation = "Téléchargez toujours l'image ISO officielle depuis le site Microsoft. Ensuite, Rufus prépare votre clé USB en quelques minutes.",
                            proDeepDive = "Dans Rufus : sélectionnez l'ISO Windows, Schéma de partition = GPT, Système de destination = UEFI (non CSM), Système de fichiers = NTFS ou FAT32 (Rufus gère le split/boot UEFI:NTFS pour install.wim > 4 Go). Lors de l'installation personnalisée sur un SSD vierge, laissez l'espace non alloué : Windows crée automatiquement EFI (100 Mo), MSR (16 Mo), Principale NTFS et Récupération WinRE."
                        )
                    )
                )
            ),
            sections = emptyList(),
            osSteps = listOf(
                OsGuideStep(1, "Préparer la clé USB bootable (8 Go min)", "Téléchargez l'ISO officielle Microsoft et gravez-la avec Rufus en mode GPT / UEFI.", riskWarning = "Tout le contenu de la clé USB sera effacé."),
                OsGuideStep(2, "Régler l'UEFI et l'ordre de boot", "Touchez F2/F12/Suppr au démarrage, activez UEFI + AHCI et placez la clé USB en priorité."),
                OsGuideStep(3, "Installer sur l'espace cible", "Choisissez 'Personnalisé : installer uniquement Windows', sélectionnez le SSD cible et lancez la copie.", riskWarning = "Vérifiez le numéro de lecteur (Lecteur 0 vs Lecteur 1) pour ne pas formater un disque de sauvegarde !"),
                OsGuideStep(4, "Post-installation et point de restauration", "Installez Windows Update, les pilotes chipset/GPU officiels et créez un point de restauration.")
            ),
            toolsRequired = listOf("Clé USB ≥ 8 Go", "ISO officielle Microsoft Windows 10/11", "Utilitaire Rufus ou Media Creation Tool"),
            procedures = listOf(
                CourseProcedure(1, "Vérifier la sauvegarde des données", "Copier Bureau, Documents et Images du client sur support externe débranché."),
                CourseProcedure(2, "Créer la clé Rufus GPT/UEFI", "Choisir Schéma GPT + UEFI (non CSM) dans Rufus et démarrer l'écriture."),
                CourseProcedure(3, "Amorcer sur la clé via Boot Menu", "Appuyer sur F12/F11/F8/Esc au logo constructeur et choisir 'UEFI: <Nom_Cle_USB>'."),
                CourseProcedure(4, "Installation & OOBE", "Installer sur le SSD NVMe/SATA, configurer compte/langue puis installer les pilotes.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Windows ne peut pas être installé sur ce disque (style MBR)", "Message bloquant à l'étape de choix de partition.", "Clé démarrée en UEFI alors que le disque cible est partitionné en MBR.", "Après sauvegarde, ouvrir Shift+F10 -> diskpart -> select disk 0 -> clean -> convert gpt (ou booter en Legacy si ancien PC).")
            ),
            courseSummary = "Une installation Windows moderne associe UEFI + GPT, ISO officielle Microsoft, clé USB préparée en GPT/UEFI et vérification stricte du disque cible avant formatage.",
            courseGlossary = listOf(
                GlossaryTerm("UEFI", "Microprogramme", "Unified Extensible Firmware Interface : successeur moderne et sécurisé du BIOS."),
                GlossaryTerm("GPT", "Stockage", "GUID Partition Table : table de partitionnement moderne requise par l'UEFI et disques > 2 To."),
                GlossaryTerm("TPM 2.0", "Sécurité", "Puce cryptographique matérielle protégeant clés BitLocker et exigée par Windows 11.")
            ),
            practicalExercise = PracticalExercise(
                title = "Préparation d'un poste neuf pour installation Windows 11",
                scenario = "Vous recevez un PC avec un SSD NVMe de 1 To neuf (vierge) et un HDD de 2 To contenant déjà les archives de l'entreprise. Au démarrage sur la clé USB, Windows demande sur quel lecteur s'installer.",
                tasks = listOf(
                    "1. Quel réglage Rufus avez-vous utilisé pour créer la clé USB ?",
                    "2. Comment distinguer à coup sûr le SSD NVMe 1 To du HDD archives 2 To dans l'assistant ?",
                    "3. Que faire si vous avez le message 'style de partition MBR' sur un ancien SSD réutilisé ?"
                ),
                detailedSolution = "1. Schéma GPT + Système cible UEFI (non CSM).\n2. Par la taille affichée (Lecteur ~931.5 Go non alloué vs Lecteur ~1863 Go avec partitions existantes). Par sécurité maximale, débranchez le HDD 2 To pendant l'installation puis rebranchez-le après !\n3. Vérifier la sauvegarde, ouvrir l'invite Shift+F10, lancer diskpart, sélectionner uniquement le SSD cible et exécuter 'clean' puis 'convert gpt'."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_win_1",
                title = "Quiz Évaluation — Windows Installation & UEFI/GPT",
                department = Department.OS,
                level = CourseLevel.DEBUTANT,
                timeLimitMinutes = 10,
                questions = listOf(
                    QuizQuestion("qw1_1", QuestionType.QCM, "Quelle table de partition doit être associée au mode UEFI ?", listOf("MBR", "GPT", "FAT12", "ISO9660"), 1, explanation = "UEFI fonctionne nativement avec la table de partitionnement GPT.", topicTag = "UEFI/GPT"),
                    QuizQuestion("qw1_2", QuestionType.QCM, "Quelle capacité minimale de clé USB est recommandée pour Windows 10/11 ?", listOf("1 Go", "2 Go", "8 Go", "128 Go"), 2, explanation = "L'image ISO dépasse 5 Go, une clé de 8 Go (ou 16 Go) est requise.", topicTag = "USB Bootable"),
                    QuizQuestion("qw1_3", QuestionType.QCM, "Quelle limite de taille de disque impose l'ancien format MBR ?", listOf("500 Go", "2 To", "10 To", "Aucune limite"), 1, explanation = "MBR ne peut pas adresser au-delà de 2 To.", topicTag = "MBR/GPT"),
                    QuizQuestion("qw1_4", QuestionType.QCM, "Quel raccourci ouvre l'invite de commandes pendant l'assistant d'installation Windows ?", listOf("Ctrl + C", "Maj (Shift) + F10", "Alt + F4", "Win + R"), 1, explanation = "Maj + F10 ouvre CMD pour lancer diskpart ou des diagnostics.", topicTag = "Installation"),
                    QuizQuestion("qw1_5", QuestionType.VRAI_FAUX, "Windows 11 exige officiellement UEFI, Secure Boot et TPM 2.0.", listOf("Vrai", "Faux"), 0, explanation = "Vrai, ce sont les prérequis de sécurité officiels de Windows 11.", topicTag = "Windows 11"),
                    QuizQuestion("qw1_6", QuestionType.QCM, "Quel outil gratuit permet de graver proprement une ISO Windows en GPT/UEFI ?", listOf("Rufus", "WinRAR", "VLC", "Audacity"), 0, explanation = "Rufus est la référence technique pour créer des clés USB bootables UEFI/GPT.", topicTag = "Outils"),
                    QuizQuestion("qw1_7", QuestionType.QCM, "Combien de partitions principales au maximum supporte MBR ?", listOf("4", "16", "64", "128"), 0, explanation = "MBR est limité à 4 partitions primaires contre 128 en GPT.", topicTag = "Partitionnement"),
                    QuizQuestion("qw1_8", QuestionType.QCM, "Dans quel système de fichiers est formatée la partition système EFI ?", listOf("NTFS", "FAT32", "ext4", "exFAT"), 1, explanation = "Le microprogramme UEFI lit nativement FAT32 pour lancer bootmgfw.efi.", topicTag = "EFI"),
                    QuizQuestion("qw1_9", QuestionType.VRAI_FAUX, "Débrancher les disques secondaires de données pendant l'installation évite toute erreur de formatage.", listOf("Vrai", "Faux"), 0, explanation = "Vrai ! C'est un excellent réflexe de sécurité en atelier.", topicTag = "Précaution"),
                    QuizQuestion("qw1_10", QuestionType.QCM, "Quelle commande diskpart efface toutes les partitions d'un disque sélectionné ?", listOf("clean", "list disk", "help", "exit"), 0, explanation = "'clean' supprime la table de partitions du disque sélectionné.", topicTag = "Diskpart")
                )
            )
        ),
        AcademyCourse(
            id = "os_windows_admin",
            title = "Windows 2 : CMD, PowerShell, Utilisateurs, Disques & Pilotes",
            department = Department.OS,
            level = CourseLevel.INTERMEDIAIRE,
            subjectCategory = "Systèmes Windows",
            durationMinutes = 50,
            summary = "Administration intermédiaire Windows : Invite de commandes, PowerShell orienté objet, gestion des utilisateurs/droits NTFS, gestion des disques et stratégies pilotes.",
            introduction = "Un administrateur Windows ne se limite pas aux clics graphiques. La maîtrise de CMD et de PowerShell permet d'automatiser les diagnostics réseau, gérer les comptes locaux, inspecter les disques et résoudre les conflits de pilotes en quelques secondes.",
            objectives = listOf(
                "Utiliser CMD pour le diagnostic réseau et système (ipconfig, netstat, sfc, chkdsk).",
                "Manipuler les pipelines PowerShell (Get-Service, Get-Process, Get-Disk, Get-LocalUser).",
                "Gérer les comptes utilisateurs locaux, groupes et permissions NTFS.",
                "Administrer les partitions et volumes via diskmgmt.msc et PowerShell."
            ),
            prerequisites = listOf("Connaître l'utilisation générale de Windows 10/11 et les bases matériel/installation."),
            diagramType = CourseDiagramType.PC_PSU_RAILS,
            diagramCaption = "Architecture d'administration Windows : Console CMD / PowerShell -> Services & WMI/CIM -> Matériel & Disques.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "CMD vs PowerShell : La puissance de l'objet",
                    overview = "Comprendre pourquoi PowerShell surpasse le batch classique.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Commandes CMD incontournables & Syntaxe PowerShell Verbe-Nom",
                            beginnerExplanation = "CMD exécute des commandes texte simples comme 'ipconfig' ou 'ping'. PowerShell suit toujours une logique claire Verbe-Nom, par exemple Get-Service pour lire les services ou Restart-Service pour en relancer un.",
                            proDeepDive = "Contrairement à CMD qui manipule du texte brut, PowerShell passe des objets .NET structurés dans le pipeline '|'. Cela permet de filtrer sur des propriétés exactes avec Where-Object et formater avec Select-Object ou Export-Csv.",
                            commandOrCode = "Get-Service | Where-Object { \$_.Status -eq 'Running' } | Select-Object -First 10\nGet-NetIPConfiguration\nGet-Disk | Get-Partition"
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Gestion des utilisateurs, Groupes et Disques",
                    overview = "Contrôler les accès et l'espace de stockage en entreprise.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Comptes locaux et Principe du moindre privilège",
                            beginnerExplanation = "Au quotidien, utilisez un compte Standard plutôt qu'un compte Administrateur afin d'empêcher les logiciels malveillants de modifier le système sans autorisation.",
                            proDeepDive = "Gérez les utilisateurs via lusrmgr.msc (éditions Pro) ou en PowerShell (New-LocalUser, Add-LocalGroupMember). Appliquez les permissions NTFS (Lecture, Modification, Contrôle total) sur les dossiers partagés plutôt que de donner des droits Administrateur.",
                            commandOrCode = "net user\nGet-LocalUser\ndiskmgmt.msc"
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("Windows Terminal / PowerShell (Administrateur)", "Consoles MMC : compmgmt.msc, diskmgmt.msc, services.msc"),
            procedures = listOf(
                CourseProcedure(1, "Ouvrir PowerShell en Administrateur", "Clic droit sur Démarrer > Terminal (Administrateur)."),
                CourseProcedure(2, "Auditer services et réseau", "Exécuter Get-NetIPAddress et lister les services critiques en échec.", "Get-Service | Where-Object { \$_.StartType -eq 'Automatic' -and \$_.Status -ne 'Running' }"),
                CourseProcedure(3, "Vérifier disques et partitions", "Lancer Get-Disk et Get-Volume pour inspecter l'état de santé et l'espace libre.", "Get-Volume"),
                CourseProcedure(4, "Auditer les comptes locaux", "Lister les utilisateurs actifs et vérifier les membres du groupe Administrateurs.", "net localgroup Administrateurs")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Accès refusé dans CMD / PowerShell", "Message 'Cette opération nécessite une élévation'.", "Le terminal a été ouvert avec des privilèges standard.", "Fermer et relancer via clic droit > Exécuter en tant qu'administrateur.")
            ),
            courseSummary = "CMD reste parfait pour le diagnostic rapide, tandis que PowerShell (Verbe-Nom + pipeline d'objets) automatise l'administration des services, disques et utilisateurs sous Windows.",
            courseGlossary = listOf(
                GlossaryTerm("PowerShell", "Administration", "Shell et langage de script Microsoft manipulant des objets .NET via des cmdlets Verbe-Nom."),
                GlossaryTerm("NTFS", "Système fichiers", "Système de fichiers Windows gérant droits d'accès (ACL), journalisation et gros fichiers."),
                GlossaryTerm("Cmdlet", "PowerShell", "Commande native PowerShell respectant la convention Verbe-Nom (ex. Get-Process).")
            ),
            practicalExercise = PracticalExercise(
                title = "Audit rapide d'un poste Windows en PowerShell",
                scenario = "Vous devez vérifier à l'aide du terminal quels volumes disque sont sous 15% d'espace libre et quels utilisateurs font partie du groupe Administrateurs.",
                tasks = listOf(
                    "1. Quelle commande PowerShell affiche l'espace total et restant de tous les volumes ?",
                    "2. Quelle commande affiche les membres du groupe local Administrateurs ?",
                    "3. Quelle commande CMD affiche toutes les configurations IP, passerelle, DNS et adresses MAC ?"
                ),
                detailedSolution = "1. Get-Volume\n2. Get-LocalGroupMember -Group \"Administrateurs\" (ou 'net localgroup Administrateurs')\n3. ipconfig /all"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_win_2",
                title = "Quiz Évaluation — Administration Windows & PowerShell",
                department = Department.OS,
                level = CourseLevel.INTERMEDIAIRE,
                timeLimitMinutes = 10,
                questions = listOf(
                    QuizQuestion("qw2_1", QuestionType.QCM, "Quelle convention de nommage suivent les cmdlets PowerShell ?", listOf("Nom_Verbe", "Verbe-Nom (ex. Get-Service)", "Verbe.Nom", "Uniquement 3 lettres"), 1, explanation = "PowerShell utilise systématiquement Verbe-Nom (Get-Process, Stop-Service...).", topicTag = "PowerShell"),
                    QuizQuestion("qw2_2", QuestionType.QCM, "Que fait le symbole '|' (pipe) en PowerShell ?", listOf("Il efface l'écran", "Il transmet les objets en sortie vers la commande suivante", "Il arrête le PC", "Il commente une ligne"), 1, explanation = "Le pipeline chaîne les commandes en passant directement des objets structurés.", topicTag = "PowerShell"),
                    QuizQuestion("qw2_3", QuestionType.QCM, "Quelle commande CMD affiche la configuration IP complète, DNS et adresse MAC ?", listOf("ipconfig /all", "dir /w", "cls", "ver"), 0, explanation = "ipconfig /all détaille chaque carte réseau, DHCP, DNS et MAC.", topicTag = "Réseau Windows"),
                    QuizQuestion("qw2_4", QuestionType.QCM, "Pourquoi utiliser un compte Standard au quotidien plutôt qu'Administrateur ?", listOf("Pour accélérer la RAM", "Pour limiter l'impact des malwares et erreurs critiques (moindre privilège)", "Pour supprimer les pilotes", "Pour désactiver l'UEFI"), 1, explanation = "Le moindre privilège bloque les modifications système non autorisées.", topicTag = "Sécurité"),
                    QuizQuestion("qw2_5", QuestionType.QCM, "Quelle commande PowerShell liste les utilisateurs locaux ?", listOf("Get-LocalUser", "Show-Users", "ls /users", "cat passwd"), 0, explanation = "Get-LocalUser retourne les comptes utilisateurs locaux Windows.", topicTag = "Utilisateurs"),
                    QuizQuestion("qw2_6", QuestionType.QCM, "Quelle console gère graphiquement les services d'arrière-plan Windows ?", listOf("services.msc", "calc.exe", "notepad", "regedit"), 0, explanation = "services.msc permet de démarrer, arrêter et configurer le démarrage des services.", topicTag = "Services"),
                    QuizQuestion("qw2_7", QuestionType.VRAI_FAUX, "PowerShell manipule des objets structurés alors que CMD manipule surtout du texte.", listOf("Vrai", "Faux"), 0, explanation = "Vrai, c'est l'avantage majeur de PowerShell.", topicTag = "PowerShell"),
                    QuizQuestion("qw2_8", QuestionType.QCM, "Quel système de fichiers Windows supporte les droits d'accès détaillés (ACL) et fichiers > 4 Go ?", listOf("FAT32", "NTFS", "FAT16", "ext2"), 1, explanation = "NTFS est le standard système Windows pour la sécurité ACL et la journalisation.", topicTag = "Stockage"),
                    QuizQuestion("qw2_9", QuestionType.QCM, "Quelle commande PowerShell affiche l'état des disques physiques ?", listOf("Get-Disk", "Read-Drive", "Show-HDD", "Disk-Info"), 0, explanation = "Get-Disk affiche taille, style de partition (GPT/MBR) et état de santé.", topicTag = "Disques"),
                    QuizQuestion("qw2_10", QuestionType.QCM, "Comment tester la connectivité vers 8.8.8.8 dans CMD ?", listOf("ping 8.8.8.8", "format 8.8.8.8", "sfc 8.8.8.8", "cd 8.8.8.8"), 0, explanation = "ping envoie des requêtes ICMP Echo Request pour tester l'atteignabilité.", topicTag = "Réseau")
                )
            )
        ),
        AcademyCourse(
            id = "os_win_avance",
            title = "Windows 3 : Réparation Boot BCD/WinRE, Services & Sauvegarde Pro",
            department = Department.OS,
            level = CourseLevel.AVANCE,
            subjectCategory = "Systèmes Windows",
            durationMinutes = 55,
            summary = "Récupération avancée d'un Windows qui ne démarre plus : WinRE, reconstruction BCD UEFI avec bcdboot/diskpart, chkdsk avancé, Registre et sauvegarde système.",
            introduction = "Lorsqu'un Windows refuse de démarrer après une coupure de courant ou une mise à jour ratée ('Automatic Repair loop' ou 'Boot Configuration Data missing'), réinstaller n'est pas toujours acceptable si des logiciels métiers sont présents. Ce niveau avancé enseigne la réparation chirurgicale du démarrage UEFI/BCD et la gestion de crise WinRE.",
            objectives = listOf(
                "Accéder à l'environnement de récupération WinRE et utiliser ses outils de dépannage.",
                "Réparer un chargeur de démarrage UEFI corrompu avec diskpart et bcdboot.",
                "Diagnostiquer les boucles de démarrage et utiliser les journaux SrtTrail.txt.",
                "Sauvegarder et restaurer le Registre et des images système complètes."
            ),
            prerequisites = listOf("Maîtriser UEFI/GPT, diskpart et les bases CMD/PowerShell."),
            diagramType = CourseDiagramType.PC_BOOT_POST,
            diagramCaption = "Point de rupture typique : Partition EFI -> BCD -> winload.efi. bcdboot recrée proprement ces fichiers depuis C:\\Windows.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Réparation du démarrage UEFI & BCD (WinRE)",
                    overview = "Reconstruire la partition EFI sans toucher aux données C:\\.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Pourquoi bootrec /fixboot échoue souvent en UEFI et comment utiliser bcdboot",
                            beginnerExplanation = "Si Windows affiche un écran bleu au tout début en disant qu'il manque des fichiers de démarrage (BCD), il suffit souvent de recréer le petit menu de démarrage caché sur le disque.",
                            proDeepDive = "Sur les systèmes GPT/UEFI modernes, 'bootrec /fixboot' renvoie souvent 'Accès refusé'. La vraie méthode pro dans WinRE (Invite de commandes) consiste à monter la partition EFI FAT32 (~100 Mo) dans diskpart avec une lettre temporaire (ex. S:), puis exécuter bcdboot C:\\Windows /s S: /f UEFI pour réécrire entièrement les fichiers EFI et le magasin BCD.",
                            commandOrCode = "diskpart\nlist disk -> select disk 0 -> list vol\nselect vol <num_EFI_FAT32> -> assign letter=S -> exit\nbcdboot C:\\Windows /s S: /f UEFI",
                            warning = "N'assignez jamais et ne formatez jamais la partition C: par erreur dans diskpart !"
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Mode sans échec, Registre et Sauvegarde Image",
                    overview = "Désactiver un pilote fautif qui empêche le boot normal.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Démarrage minimal et export Registre",
                            beginnerExplanation = "Le Mode sans échec lance Windows avec le strict minimum de pilotes afin de pouvoir désinstaller un programme ou pilote qui fait planter le PC.",
                            proDeepDive = "Consultez C:\\Windows\\System32\\Logfiles\\Srt\\SrtTrail.txt depuis WinRE pour lire la cause exacte de l'échec de réparation automatique. Avant toute modification de regedit, exportez la ruche ou la clé concernée (.reg)."
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("Clé USB d'installation Windows (pour lancer WinRE)", "Sauvegarde externe préalable si données sensibles"),
            procedures = listOf(
                CourseProcedure(1, "Booter en WinRE", "Démarrer sur clé USB Windows -> Suivant -> Réparer l'ordinateur -> Dépannage -> Invite de commandes."),
                CourseProcedure(2, "Repérer les volumes réels", "Dans WinRE, C: peut changer de lettre : utiliser 'diskpart > list vol' pour identifier Windows et la partition EFI (FAT32 ~100 Mo)."),
                CourseProcedure(3, "Réécrire le magasin BCD UEFI", "Assigner S: à la partition EFI et lancer bcdboot.", "bcdboot C:\\Windows /s S: /f UEFI"),
                CourseProcedure(4, "Vérifier disque & fichiers", "Exécuter chkdsk C: /f puis sfc /scannow /offbootdir=C:\\ /offwindir=C:\\Windows et redémarrer.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("bootrec /fixboot : Accès refusé", "Échec classique lors d'une réparation boot sur Windows 10/11 UEFI.", "Bug/limitation connue de bootrec sur les partitions EFI récentes.", "Utiliser 'bcdboot C:\\Windows /s S: /f UEFI' après montage de la partition EFI sous la lettre S:.")
            ),
            courseSummary = "Sous Windows UEFI/GPT, la réparation de démarrage fiable passe par WinRE, l'identification des volumes dans diskpart et la reconstruction propre via bcdboot.",
            courseGlossary = listOf(
                GlossaryTerm("WinRE", "Récupération", "Windows Recovery Environment : mini-système de secours indépendant de l'OS principal."),
                GlossaryTerm("BCD", "Démarrage", "Boot Configuration Data : base de données indiquant à Windows quel noyau charger."),
                GlossaryTerm("bcdboot", "Outil", "Utilitaire copiant les fichiers d'amorçage critiques depuis Windows vers la partition système.")
            ),
            practicalExercise = PracticalExercise(
                title = "Dépannage 'Your PC/Device needs to be repaired (0xc000000f)'",
                scenario = "Un PC Windows 11 UEFI ne démarre plus avec l'erreur 0xc000000f (BCD manquant ou endommagé). La partition Windows est sur D: dans WinRE et la partition EFI FAT32 de 100 Mo est le volume 3.",
                tasks = listOf(
                    "1. Écrire la séquence diskpart exacte pour monter la partition EFI sous la lettre Z:.",
                    "2. Écrire la commande bcdboot exacte adaptée au fait que Windows soit vu sur D: dans WinRE.",
                    "3. Quelle commande permet de vérifier s'il y a des erreurs de système de fichiers sur D: ?"
                ),
                detailedSolution = "1. diskpart -> select vol 3 -> assign letter=Z -> exit\n2. bcdboot D:\\Windows /s Z: /f UEFI\n3. chkdsk D: /f"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_win_3",
                title = "Quiz Évaluation — Windows Avancé & Réparation Boot",
                department = Department.OS,
                level = CourseLevel.AVANCE,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("qw3_1", QuestionType.QCM, "Que signifie l'acronyme WinRE ?", listOf("Windows Registry Editor", "Windows Recovery Environment", "Windows Remote Engine", "Win32 Runtime Execution"), 1, explanation = "WinRE est l'environnement de récupération hors-OS de Windows.", topicTag = "WinRE"),
                    QuizQuestion("qw3_2", QuestionType.QCM, "Quelle commande remplace avantageusement 'bootrec /fixboot' en mode UEFI ?", listOf("bcdboot C:\\Windows /s S: /f UEFI", "format S:", "ipconfig /renew", "netsh winsock reset"), 0, explanation = "bcdboot recrée proprement le chargeur EFI et la base BCD.", topicTag = "Boot UEFI"),
                    QuizQuestion("qw3_3", QuestionType.QCM, "Dans WinRE, pourquoi doit-on vérifier les lettres de lecteurs via diskpart > list vol ?", listOf("Car Windows peut apparaître sous D: ou E: au lieu de C:", "Pour changer le mot de passe", "Pour activer le Wi-Fi", "Pour formater la clé USB"), 0, explanation = "L'environnement WinRE attribue ses propres lettres temporaires aux partitions.", topicTag = "Diskpart"),
                    QuizQuestion("qw3_4", QuestionType.QCM, "Quel fichier log résume les échecs de la réparation automatique Windows ?", listOf("SrtTrail.txt", "hosts.txt", "boot.ini", "readme.md"), 0, explanation = "C:\\Windows\\System32\\Logfiles\\Srt\\SrtTrail.txt détaille le diagnostic de démarrage.", topicTag = "Logs"),
                    QuizQuestion("qw3_5", QuestionType.QCM, "Quelle est la taille et le format habituels de la partition EFI Windows ?", listOf("100 Mo en FAT32", "50 Go en ext4", "10 Mo en NTFS", "1 To en exFAT"), 0, explanation = "Windows crée par défaut une partition EFI FAT32 de 100 Mo.", topicTag = "EFI"),
                    QuizQuestion("qw3_6", QuestionType.VRAI_FAUX, "Le Mode sans échec charge uniquement les pilotes et services essentiels.", listOf("Vrai", "Faux"), 0, explanation = "Vrai, ce qui permet de contourner un pilote tiers défectueux.", topicTag = "Dépannage"),
                    QuizQuestion("qw3_7", QuestionType.QCM, "Quelle commande lance sfc sur un Windows hors-ligne depuis WinRE ?", listOf("sfc /scannow /offbootdir=C:\\ /offwindir=C:\\Windows", "sfc /online", "sfc /delete", "sfc /format"), 0, explanation = "Les options /offbootdir et /offwindir ciblent l'installation Windows sur disque.", topicTag = "SFC"),
                    QuizQuestion("qw3_8", QuestionType.QCM, "Que doit-on faire avant toute modification directe dans regedit ?", listOf("Exporter une sauvegarde (.reg) de la clé", "Supprimer System32", "Formater D:", "Désactiver le ventilateur"), 0, explanation = "Une exportation .reg permet de revenir en arrière immédiatement.", topicTag = "Registre"),
                    QuizQuestion("qw3_9", QuestionType.QCM, "Quelle option chkdsk répare les erreurs logiques du système de fichiers ?", listOf("/f", "/delete", "/wipe", "/zero"), 0, explanation = "chkdsk C: /f corrige les erreurs du système de fichiers NTFS.", topicTag = "Disques"),
                    QuizQuestion("qw3_10", QuestionType.VRAI_FAUX, "Recréer le magasin BCD avec bcdboot efface les documents de l'utilisateur.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! bcdboot ne touche qu'aux fichiers d'amorçage dans la partition EFI.", topicTag = "BCD")
                )
            )
        )
    )
    }
}
