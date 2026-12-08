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
import com.example.domain.model.PracticalExercise
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizExam
import com.example.domain.model.QuizQuestion
import com.example.domain.model.TroubleshootingCase

object MaintenanceSwAndDiagCourses {
    val courses: List<AcademyCourse> by lazy {
        listOf(
        AcademyCourse(
            id = "maint_diag_black",
            title = "4. Dépannage matériel : Écran noir, POST & Alimentation",
            department = Department.MAINTENANCE,
            level = CourseLevel.INTERMEDIAIRE,
            subjectCategory = "Maintenance Informatique",
            durationMinutes = 45,
            summary = "Méthodologie d'atelier face à un PC qui ne démarre pas ou reste sur écran noir : diagnostic électrique PSU, bips POST, LED EZ-Debug et isolation minimale.",
            introduction = "Un PC qui refuse de démarrer ou reste muet sur un écran noir impressionne souvent les débutants, alors qu'une méthode logique par élimination permet de trouver le composant coupable en moins de 15 minutes. Ce cours vous apprend à lire la séquence POST, mesurer l'alimentation et isoler une panne matérielle avec précision.",
            objectives = listOf(
                "Distinguer une panne 'No Power' (aucune réaction) d'une panne 'No POST / No Video'.",
                "Utiliser les LED de diagnostic (CPU, DRAM, VGA, BOOT) et les bips de la carte mère.",
                "Isoler un composant fautif grâce à la méthode de configuration minimale.",
                "Effectuer un Clear CMOS sécurisé et tester les tensions d'une alimentation."
            ),
            prerequisites = listOf(
                "Notions d'architecture PC (PSU, ATX 24 broches, RAM, GPU) et règles ESD."
            ),
            diagramType = CourseDiagramType.PC_PSU_RAILS,
            diagramCaption = "Distribution des tensions DC depuis l'alimentation vers la carte mère, le CPU, les disques et les ports USB.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Arbre de diagnostic : No Power vs No POST",
                    overview = "Orienter immédiatement la recherche selon les symptômes initiaux.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Cas A : Aucune réaction au bouton Power (No Power)",
                            beginnerExplanation = "Rien ne tourne, aucune lumière ne s'allume. Vérifiez d'abord la prise murale, la multiprise, le câble secteur et l'interrupteur 0/I à l'arrière du PC.",
                            proDeepDive = "Vérifiez la présence du +5VSB (standby) qui alimente le circuit de démarrage. Testez le bouton façade en court-circuitant brièvement les deux broches PWR_SW sur le connecteur F_PANEL avec un tournevis isolé : si le PC démarre, l'interrupteur du boîtier est défectueux. Sinon, réalisez le test PSU hors charge (broche verte PS_ON vers masse noire COM).",
                            warning = "N'ouvrez JAMAIS le boîtier d'une alimentation : les condensateurs primaires restent chargés à plus de 300V même débranchés !"
                        ),
                        CourseSubChapter(
                            title = "1.2 Cas B : Ventilateurs actifs mais écran noir (No Video / No POST)",
                            beginnerExplanation = "Le PC s'allume mais l'écran reste noir. Vérifiez d'abord l'écran, le câble HDMI/DisplayPort et assurez-vous qu'il est branché sur la carte graphique.",
                            proDeepDive = "Observez les 4 LED EZ-Debug sur la carte mère : CPU (socket/EPS 4+4/BIOS incompatible), DRAM (barrette mal enfichée ou défectueuse), VGA (GPU non alimenté PCIe 6+2 ou délogé), BOOT (aucun OS détecté, mais POST réussi). Testez en configuration minimale : CM + CPU + 1 barrette RAM + PSU (sans SSD ni périphériques USB)."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Clear CMOS et Récupération matérielle",
                    overview = "Réinitialiser les paramètres BIOS/UEFI instables.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Procédure de Clear CMOS",
                            beginnerExplanation = "Un réglage BIOS erroné (fréquence RAM trop haute, ordre de boot cassé) peut empêcher l'affichage. Retirer la petite pile plate CR2032 réinitialise le BIOS aux réglages d'usine.",
                            proDeepDive = "Coupez le secteur, appuyez 5s sur Power pour décharger les condensateurs, puis court-circuitez les broches JBAT1/CLR_CMOS pendant 10 secondes ou retirez la pile CR2032 pendant 2 minutes. Profitez-en pour mesurer la pile au multimètre : une pile saine affiche ≥ 3.0V (remplacer sous 2.7V)."
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf(
                "Tournevis cruciforme isolé",
                "Testeur PSU ou multimètre numérique",
                "Alcool isopropylique 99% & gomme blanche douce",
                "Pile CR2032 neuve de secours et buzzer PC speaker"
            ),
            procedures = listOf(
                CourseProcedure(1, "Contrôle externe rapide", "Tester la prise murale, l'interrupteur arrière PSU sur I, un autre câble vidéo et la source HDMI/DP du moniteur."),
                CourseProcedure(2, "Lecture des LED / Bips POST", "Démarrer et noter sur quelle phase (CPU, DRAM, VGA, BOOT) la carte mère bloque."),
                CourseProcedure(3, "Test en configuration minimale", "Débrancher disques, lecteurs et cartes secondaires ; ne laisser que CPU + 1 barrette RAM en A2."),
                CourseProcedure(4, "Nettoyage RAM & Clear CMOS", "Nettoyer les contacts RAM à l'alcool isopropylique, réinsérer fermement et effectuer un Clear CMOS si nécessaire.")
            ),
            commonErrors = listOf(
                CourseErrorSolution(
                    errorTitle = "Tester les barrettes RAM sans débrancher le secteur",
                    symptom = "Étincelle sur le slot DIMM et destruction de la barrette ou du contrôleur mémoire.",
                    rootCause = "Les slots RAM conservent des tensions de veille si l'alimentation reste branchée.",
                    solution = "Toujours débrancher le cordon secteur 220V et décharger avant d'extraire la RAM."
                )
            ),
            troubleshooting = TroubleshootingCase(
                title = "Écran noir au démarrage / Absence d'affichage POST",
                symptoms = listOf(
                    "Ventilateurs et LED allumés mais écran reste noir ('No Signal')",
                    "Ou aucune réaction au bouton Power",
                    "Bips d'erreur carte mère ou LED DRAM/VGA allumée"
                ),
                causes = listOf(
                    "Barrette RAM mal enclenchée ou contacts oxydés",
                    "Câble HDMI/DisplayPort branché sur la carte mère au lieu du GPU dédié",
                    "Alimentation défectueuse ou câble EPS CPU 4+4 oublié",
                    "Carte graphique délogée ou BIOS corrompu"
                ),
                toolsRequired = listOf(
                    "Tournevis cruciforme isolé",
                    "Testeur d'alimentation PSU ou multimètre",
                    "Alcool isopropylique 99% et pile CR2032"
                ),
                diagnosisSteps = listOf(
                    "1. Vérifier la tension secteur et l'interrupteur 0/I à l'arrière de l'alimentation.",
                    "2. Tester avec un autre câble vidéo et vérifier la source sélectionnée sur le moniteur.",
                    "3. Observer les LED de diagnostic (EZ Debug LED) ou écouter les bips POST.",
                    "4. Isoler en configuration minimale : débrancher disques, GPU dédié et tester une seule barrette RAM."
                ),
                solutions = listOf(
                    "Nettoyer les contacts dorés de la RAM et réinsérer fermement dans le slot A2.",
                    "Effectuer un Clear CMOS (retirer la pile CR2032 2 minutes PC débranché).",
                    "Rebrancher correctement les connecteurs ATX 24 broches et CPU 8 broches.",
                    "Remplacer l'alimentation si le test multimètre montre des rails hors tolérance (±5%)."
                ),
                precautions = listOf(
                    "Toujours couper l'alimentation et débrancher le cordon secteur avant toute manipulation interne.",
                    "Ne jamais ouvrir le boîtier métallique d'une alimentation."
                )
            ),
            courseSummary = "Le dépannage d'un PC sans affichage suit un entonnoir logique : vérification externe, lecture des LED/bips POST, passage en configuration minimale (CPU + 1 RAM + PSU), nettoyage des contacts et Clear CMOS.",
            courseGlossary = listOf(
                GlossaryTerm("POST", "Démarrage", "Power-On Self-Test : auto-test matériel exécuté par l'UEFI avant de lancer le système."),
                GlossaryTerm("Clear CMOS", "BIOS", "Réinitialisation de la mémoire conservant les paramètres BIOS/UEFI et l'horloge."),
                GlossaryTerm("EZ-Debug LED", "Diagnostic", "Quatre témoins lumineux (CPU, DRAM, VGA, BOOT) indiquant l'étape qui bloque.")
            ),
            practicalExercise = PracticalExercise(
                title = "Cas pratique : Écran noir avec LED DRAM fixe",
                scenario = "Après un transport en voiture, un PC fixe s'allume : tous les ventilateurs tournent, la LED blanche 'DRAM' reste allumée fixe sur la carte mère et l'écran reste noir.",
                tasks = listOf(
                    "1. Que signifie la LED DRAM fixe pendant la phase POST ?",
                    "2. Citer les 3 étapes d'intervention sécurisées à effectuer dans l'ordre.",
                    "3. Si le PC dispose de 2 barrettes et qu'une seule fonctionne dans le slot A2, quelle est votre conclusion ?"
                ),
                detailedSolution = "1. Le BIOS bloque sur l'initialisation de la mémoire vive (RAM délogée pendant le transport, contact sale ou barrette HS).\n2. (a) Couper l'interrupteur PSU et débrancher le secteur + vider les condensateurs ; (b) Retirer les barrettes, inspecter les contacts dorés et tester 1 seule barrette bien clipsée en A2 ; (c) Effectuer un Clear CMOS si nécessaire.\n3. La seconde barrette est défectueuse (ou son slot DIMM si testée ailleurs) ; il faut la remplacer par un module compatible."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_maint_black",
                title = "Quiz Évaluation — Dépannage Écran Noir & POST",
                department = Department.MAINTENANCE,
                level = CourseLevel.INTERMEDIAIRE,
                timeLimitMinutes = 10,
                questions = listOf(
                    QuizQuestion("q_blk_1", QuestionType.QCM, "Que signifie l'acronyme POST au démarrage ?", listOf("Power-On Self-Test", "Port Output System Transfer", "Primary OS Tool", "Processor Overclock Safe Time"), 0, explanation = "Le POST vérifie CPU, RAM, vidéo et périphériques avant de charger l'OS.", topicTag = "POST"),
                    QuizQuestion("q_blk_2", QuestionType.QCM, "Quelle LED EZ-Debug indique un problème mémoire au démarrage ?", listOf("BOOT", "VGA", "DRAM", "PWR"), 2, explanation = "La LED DRAM s'allume quand la carte mère échoue à initialiser la RAM.", topicTag = "Diagnostic"),
                    QuizQuestion("q_blk_3", QuestionType.QCM, "Quelle tension minimale doit afficher une pile CMOS CR2032 saine au multimètre ?", listOf("0.5 V", "1.2 V", "Environ 3.0 V", "12.0 V"), 2, explanation = "Une pile CR2032 nominale fait 3V ; sous 2.7V elle provoque des pertes d'heure et erreurs BIOS.", topicTag = "CMOS"),
                    QuizQuestion("q_blk_4", QuestionType.QCM, "En quoi consiste la méthode de configuration minimale ?", listOf("Tester avec tous les disques externes branchés", "Ne garder que Carte Mère + CPU + 1 RAM + PSU", "Retirer le processeur pour démarrer", "Formater le SSD"), 1, explanation = "On isole le noyau minimum nécessaire au POST pour éliminer les périphériques coupables.", topicTag = "Méthodologie"),
                    QuizQuestion("q_blk_5", QuestionType.VRAI_FAUX, "Ouvrir le bloc d'alimentation pour dépanner un PC est une pratique recommandée aux étudiants.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! Risque électrique mortel dû aux condensateurs haute tension.", topicTag = "Sécurité"),
                    QuizQuestion("q_blk_6", QuestionType.QCM, "Si la LED BOOT reste allumée avec image BIOS à l'écran, qu'est-ce que cela signifie ?", listOf("La RAM est grillée", "Le POST matériel a réussi mais aucun OS amorçable n'est trouvé", "Le CPU surchauffe", "La carte graphique est absente"), 1, explanation = "BOOT indique que le BIOS cherche un disque contenant un chargeur d'amorçage valide.", topicTag = "POST"),
                    QuizQuestion("q_blk_7", QuestionType.QCM, "Comment tester rapidement si le bouton Power du boîtier est cassé ?", listOf("Remplacer l'écran", "Relier brièvement les broches PWR_SW sur la carte mère avec un tournevis isolé", "Débrancher la RAM", "Souffler sur le GPU"), 1, explanation = "Si le PC démarre en pontant PWR_SW, le bouton du boîtier ou son fil est coupé.", topicTag = "Alimentation"),
                    QuizQuestion("q_blk_8", QuestionType.QCM, "Quelle tolérance maximale est admise sur le rail +12V ATX ?", listOf("±5% (11.40V à 12.60V)", "±30%", "±50%", "0.1V fixe"), 0, explanation = "La norme ATX autorise ±5% sur les rails positifs principaux (+12V, +5V, +3.3V).", topicTag = "PSU"),
                    QuizQuestion("q_blk_9", QuestionType.VRAI_FAUX, "Un Clear CMOS efface les données utilisateur stockées sur le disque dur.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! Il réinitialise uniquement les réglages du microprogramme BIOS/UEFI.", topicTag = "CMOS"),
                    QuizQuestion("q_blk_10", QuestionType.QCM, "Quel élément nettoyer avec précaution lorsqu'un PC bippe pour erreur RAM ?", listOf("Les contacts dorés de la barrette RAM", "L'intérieur du bloc secteur", "Le câble HDMI", "Les pales du ventilateur"), 0, explanation = "L'oxydation des contacts DIMM est une cause classique de faux contact RAM.", topicTag = "RAM")
                )
            )
        ),
        AcademyCourse(
            id = "maint_diag_bsod",
            title = "5. Maintenance avancée : BSOD, S.M.A.R.T., Thermique & Récupération",
            department = Department.MAINTENANCE,
            level = CourseLevel.AVANCE,
            subjectCategory = "Maintenance Informatique",
            durationMinutes = 55,
            summary = "Analyse professionnelle des écrans bleus (BSOD), diagnostics mémoire MemTest86, état S.M.A.R.T. des disques, thermal throttling et récupération de données.",
            introduction = "Ce niveau avancé forme le technicien aux pannes intermittentes les plus complexes : plantages aléatoires sous charge, écrans bleus BSOD, dégradation silencieuse de SSD/HDD et étranglement thermique (Thermal Throttling). Vous maîtriserez l'interprétation des métriques matérielles pour intervenir avant la perte totale de données.",
            objectives = listOf(
                "Interpréter les principaux Stop Codes BSOD Windows (MEMORY_MANAGEMENT, VIDEO_TDR_FAILURE, INACCESSIBLE_BOOT_DEVICE).",
                "Lire et évaluer les attributs S.M.A.R.T. critiques (secteurs réalloués, usure SSD, erreurs CRC).",
                "Diagnostiquer un Thermal Throttling CPU/GPU/VRM et un rail d'alimentation instable sous charge.",
                "Appliquer une procédure sûre de clonage et sauvegarde avant le remplacement d'un disque défaillant."
            ),
            prerequisites = listOf(
                "Avoir suivi les modules de maintenance matérielle, logicielle et dépannage écran noir."
            ),
            diagramType = CourseDiagramType.THERMAL_COOLING,
            diagramCaption = "Évacuation thermique : lorsque la température jonction dépasse TjMax (~95-100°C), le CPU abaisse brutalement sa fréquence (throttling) puis coupe.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Analyse experte des écrans bleus (BSOD)",
                    overview = "Traduire les codes d'arrêt du noyau en actions concrètes.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Principaux Stop Codes et diagnostic Minidump",
                            beginnerExplanation = "Un écran bleu (BSOD) apparaît quand Windows rencontre une erreur si grave qu'il doit s'arrêter pour protéger vos données.",
                            proDeepDive = "Les fichiers C:\\Windows\\Minidump\\*.dmp enregistrent le module fautif (ex. nvlddmkm.sys = pilote NVIDIA). Codes clés : MEMORY_MANAGEMENT (tester la RAM avec MemTest86 ou désactiver un profil XMP/EXPO instable), INACCESSIBLE_BOOT_DEVICE (mode SATA AHCI/RAID modifié dans le BIOS ou SSD défaillant), VIDEO_TDR_FAILURE (pilote GPU ou GPU défectueux), WHEA_UNCORRECTABLE_ERROR (panne matérielle CPU/VRM/overclocking).",
                            commandOrCode = "mdsched.exe\neventvwr.msc"
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Santé des disques (S.M.A.R.T.) et Thermique avancée",
                    overview = "Détecter les signes avant-coureurs de défaillance.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Attributs S.M.A.R.T. et politique d'urgence",
                            beginnerExplanation = "Les disques modernes surveillent eux-mêmes leur état de santé grâce au système S.M.A.R.T. Si un logiciel affiche 'Prudence' ou 'Critique', sauvegardez tout immédiatement.",
                            proDeepDive = "Sur HDD, surveillez ID 05 (Reallocated Sectors Count), C5 (Current Pending Sector) et C6 (Uncorrectable Sector Count) : toute valeur brute > 0 annonce une dégradation mécanique. Sur SSD NVMe, surveillez 'Percentage Used' (usure NAND) et 'Media and Data Integrity Errors'. Pour les erreurs C7 (UltraDMA CRC), remplacez d'abord le câble SATA !",
                            warning = "Ne lancez jamais une défragmentation ni un chkdsk /r lourd sur un disque en train de mourir mécaniquement avant d'avoir copié les données vitales !"
                        ),
                        CourseSubChapter(
                            title = "2.2 Thermal Throttling et Test de charge",
                            beginnerExplanation = "Si un PC portable ou fixe devient très lent pendant un jeu ou un calcul alors qu'il souffle fort, le processeur freine volontairement pour ne pas brûler.",
                            proDeepDive = "Utilisez HWiNFO64 pour observer simultanément la fréquence effective, la puissance package (Watts) et la température Tdie/Core. Un CPU qui chute de 4.2 GHz à 0.8 GHz à 98°C souffre de throttling thermique. Vérifiez aussi la température des SSD M.2 NVMe (throttling >75°C)."
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf(
                "Outils de diagnostic : CrystalDiskInfo, HWiNFO64, MemTest86 (clé USB)",
                "Adaptateur USB-vers-SATA/NVMe pour clonage/sauvegarde externe",
                "Kit nettoyage thermique complet + pads thermiques si portable"
            ),
            procedures = listOf(
                CourseProcedure(1, "Relever les preuves logicielles", "Consulter l'Observateur d'événements (eventvwr.msc > Journaux Windows > Système) et les Minidumps."),
                CourseProcedure(2, "Contrôler l'état S.M.A.R.T. en priorité", "Avant tout stress-test, vérifier l'état S.M.A.R.T. ; si dégradé, sauvegarder immédiatement les données utilisateur."),
                CourseProcedure(3, "Tester la RAM hors OS", "Booter sur clé USB MemTest86 (au moins 1 passe complète sans erreur) ou exécuter mdsched.exe."),
                CourseProcedure(4, "Remise en état thermique & validation", "Nettoyer radiateurs, remplacer pâte thermique, vérifier températures en charge < 82°C.")
            ),
            commonErrors = listOf(
                CourseErrorSolution(
                    errorTitle = "Lancer chkdsk /r avant de sauvegarder un disque agonisant",
                    symptom = "Le disque se bloque définitivement pendant l'analyse et devient illisible.",
                    rootCause = "Les lectures répétées épuisent les têtes de lecture déjà endommagées.",
                    solution = "Extraire le disque, le connecter en secondaire sur un poste sain et copier les données vitales en priorité (ou cloner secteur par secteur avec ddrescue)."
                )
            ),
            troubleshooting = TroubleshootingCase(
                title = "Écran bleu BSOD, ralentissements sévères et surchauffe",
                symptoms = listOf(
                    "Redémarrages soudains avec écran bleu (Stop Code)",
                    "Ventilateurs à vitesse maximale et coupure thermique en charge",
                    "Disque à 100% dans le Gestionnaire des tâches, freeze prolongés"
                ),
                causes = listOf(
                    "Pilote graphique ou réseau incompatible / corrompu",
                    "Secteurs défectueux sur HDD/SSD ou RAM instable",
                    "Poussière bloquant le radiateur ou pâte thermique sèche (> 85-95°C)",
                    "Malware ou trop de programmes actifs en arrière-plan"
                ),
                toolsRequired = listOf(
                    "CrystalDiskInfo (S.M.A.R.T.) et HWiNFO64",
                    "mdsched.exe ou MemTest86",
                    "Air sec, alcool isopropylique, pâte thermique"
                ),
                diagnosisSteps = listOf(
                    "1. Noter le Stop Code BSOD exact et vérifier C:\\Windows\\Minidump.",
                    "2. Contrôler températures CPU/GPU/SSD au repos (<45°C) et en charge (<85°C).",
                    "3. Vérifier S.M.A.R.T. et tester la RAM avec MemTest86 / mdsched.",
                    "4. Vérifier l'Observateur d'événements et restaurer tout pilote instable."
                ),
                solutions = listOf(
                    "Dépoussiérer complètement le radiateur et renouveler la pâte thermique.",
                    "Mettre à jour ou réinstaller proprement le pilote fautif.",
                    "Remplacer la barrette RAM en erreur ou désactiver un XMP instable.",
                    "Cloner/sauvegarder tout disque en alerte S.M.A.R.T. et le remplacer par un SSD sain."
                ),
                precautions = listOf(
                    "Sauvegarder d'abord les données avant toute réparation invasive sur un disque suspect.",
                    "Bloquer les ventilateurs lors du soufflage."
                )
            ),
            courseSummary = "La maintenance avancée associe lecture des codes BSOD/Minidump, audit S.M.A.R.T., tests mémoire hors OS (MemTest86) et analyse thermique en charge. La sauvegarde préalable reste la règle d'or devant toute suspicion de panne disque.",
            courseGlossary = listOf(
                GlossaryTerm("BSOD", "Windows", "Blue Screen of Death : arrêt d'urgence du noyau Windows affichant un code d'erreur."),
                GlossaryTerm("S.M.A.R.T.", "Stockage", "Self-Monitoring, Analysis and Reporting Technology : télémétrie interne des HDD/SSD."),
                GlossaryTerm("Thermal Throttling", "Thermique", "Réduction automatique de fréquence du processeur pour limiter son échauffement.")
            ),
            practicalExercise = PracticalExercise(
                title = "Diagnostic complet sur poste instable (BSOD + Lenteur)",
                scenario = "Un PC portable professionnel plante avec le code BSOD 'MEMORY_MANAGEMENT' toutes les 20 minutes, son disque affiche 140 secteurs réalloués (S.M.A.R.T. Prudence) et le CPU monte à 97°C.",
                tasks = listOf(
                    "1. Classer les 3 actions d'intervention par ordre de priorité absolue (sécurité des données en premier).",
                    "2. Expliquer quel outil permet de confirmer si la panne MEMORY_MANAGEMENT vient d'une barrette RAM.",
                    "3. Indiquer comment résoudre durablement les 3 problèmes."
                ),
                detailedSolution = "1. Priorité 1 : Sauvegarder immédiatement les données utilisateur sur support externe (le disque a 140 secteurs réalloués et risque une panne totale). Priorité 2 : Tester la RAM avec MemTest86/mdsched. Priorité 3 : Traiter la surchauffe.\n2. MemTest86 (bootable sur clé USB) permet de tester chaque barrette individuellement sans intervention de Windows.\n3. Remplacer la barrette RAM défectueuse (si soudée + slot, retirer la barrette amovible fautive), remplacer le disque dégradé par un SSD neuf avec réinstallation propre/restauration, puis dépoussiérer le ventilateur radial du portable et changer la pâte thermique."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_maint_diag_bsod",
                title = "Quiz Évaluation — Maintenance Avancée & BSOD",
                department = Department.MAINTENANCE,
                level = CourseLevel.AVANCE,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("q_adv_1", QuestionType.QCM, "Quel Stop Code pointe typiquement vers un souci de barrette mémoire ou profil XMP instable ?", listOf("INACCESSIBLE_BOOT_DEVICE", "MEMORY_MANAGEMENT", "PRINTER_OFFLINE", "DNS_PROBE_FINISHED"), 1, explanation = "MEMORY_MANAGEMENT signale une corruption ou erreur d'adressage mémoire.", topicTag = "BSOD"),
                    QuizQuestion("q_adv_2", QuestionType.QCM, "Où Windows stocke-t-il les petits rapports d'erreur après un BSOD ?", listOf("C:\\Windows\\Minidump", "C:\\Program Files\\Logs", "Dans le cache navigateur", "Dans la corbeille"), 0, explanation = "Les fichiers .dmp de C:\\Windows\\Minidump identifient le pilote ou processus en cause.", topicTag = "BSOD"),
                    QuizQuestion("q_adv_3", QuestionType.QCM, "Que faire en PREMIER face à un disque dur affichant S.M.A.R.T. 'Critique' avec secteurs réalloués ?", listOf("Lancer une défragmentation complète", "Sauvegarder immédiatement les données vitales", "Formater en bas niveau", "Overclocker le CPU"), 1, explanation = "Tout stress disque avant sauvegarde peut achever un support mourant.", topicTag = "S.M.A.R.T."),
                    QuizQuestion("q_adv_4", QuestionType.QCM, "Que provoque le Thermal Throttling sur un processeur à 98°C ?", listOf("Il augmente sa fréquence à 6 GHz", "Il abaisse sa fréquence et tension pour éviter la destruction thermique", "Il double la capacité RAM", "Il répare Windows"), 1, explanation = "La protection thermique réduit fortement la cadence CPU, causant des ralentissements brutaux.", topicTag = "Thermique"),
                    QuizQuestion("q_adv_5", QuestionType.QCM, "Quel attribut S.M.A.R.T. (C7) invite à vérifier/changer d'abord le câble SATA ?", listOf("Température", "UltraDMA CRC Error Count", "Heures de fonctionnement", "Cycle d'allumage"), 1, explanation = "Les erreurs CRC viennent très souvent d'un câble SATA plié, lâche ou oxydé.", topicTag = "S.M.A.R.T."),
                    QuizQuestion("q_adv_6", QuestionType.QCM, "Quel outil démarre depuis une clé USB pour tester la RAM indépendamment de Windows ?", listOf("MemTest86", "CrystalDiskInfo", "Paint", "ipconfig"), 0, explanation = "MemTest86 teste toute la plage RAM hors OS.", topicTag = "RAM"),
                    QuizQuestion("q_adv_7", QuestionType.QCM, "Que signifie généralement WHEA_UNCORRECTABLE_ERROR ?", listOf("Mot de passe expiré", "Erreur matérielle fatale (CPU, VRM, overclocking instable)", "Fichier PDF manquant", "Port USB débranché"), 1, explanation = "WHEA (Windows Hardware Error Architecture) signale une anomalie matérielle basse couche.", topicTag = "BSOD"),
                    QuizQuestion("q_adv_8", QuestionType.VRAI_FAUX, "Changer le mode SATA de AHCI à RAID/IDE dans le BIOS peut provoquer INACCESSIBLE_BOOT_DEVICE.", listOf("Vrai", "Faux"), 0, explanation = "Vrai ! Windows n'a plus le pilote contrôleur correspondant au démarrage.", topicTag = "BIOS"),
                    QuizQuestion("q_adv_9", QuestionType.QCM, "Quelle console Windows regroupe les erreurs critiques du système et des pilotes ?", listOf("Observateur d'événements (eventvwr.msc)", "Calculatrice", "Magnifier", "WordPad"), 0, explanation = "eventvwr.msc enregistre tous les événements Kernel-Power, Disk, Driver, etc.", topicTag = "Diagnostic"),
                    QuizQuestion("q_adv_10", QuestionType.QCM, "À partir de quelle température approximative un SSD NVMe sans dissipateur commence-t-il à throttling ?", listOf("25°C", "40°C", "75-80°C", "150°C"), 2, explanation = "Les contrôleurs NVMe limitent les débits vers 75-80°C pour se protéger.", topicTag = "Thermique")
                )
            )
        )
    )
    }
}
