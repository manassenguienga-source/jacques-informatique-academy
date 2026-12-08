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
import com.example.domain.model.LessonSection
import com.example.domain.model.PracticalExercise
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizExam
import com.example.domain.model.QuizQuestion

object MaintenanceArchAndHwCourses {
    val courses: List<AcademyCourse> by lazy {
        listOf(
        AcademyCourse(
            id = "maint_arch_1",
            title = "1. Architecture complète d'un PC & Fonctionnement matériel",
            department = Department.MAINTENANCE,
            level = CourseLevel.DEBUTANT,
            subjectCategory = "Maintenance Informatique",
            durationMinutes = 55,
            summary = "De l'architecture de Von Neumann aux composants modernes : carte mère, CPU, RAM/ROM, HDD/SSD/NVMe, GPU, PSU et connectique complète.",
            introduction = "Avant de démonter ou réparer un ordinateur, un technicien doit comprendre comment chaque composant dialogue avec les autres. Ce cours complet vous fait passer d'une vision globale accessible aux débutants jusqu'aux subtilités matérielles utilisées par les techniciens professionnels (bus PCIe, dual-channel, rails d'alimentation ATX et séquences de démarrage UEFI).",
            objectives = listOf(
                "Expliquer le cycle Fetch-Decode-Execute et l'architecture de Von Neumann.",
                "Identifier tous les composants d'une carte mère (socket, chipset, VRM, slots DIMM, PCIe, M.2).",
                "Différencier RAM volatile (DDR4/DDR5), ROM/Flash UEFI et supports de stockage (HDD, SSD SATA, NVMe).",
                "Choisir et vérifier une alimentation (PSU) et reconnaître chaque connecteur interne et externe."
            ),
            prerequisites = listOf(
                "Aucun prérequis technique avancé : curiosité et bases d'utilisation d'un ordinateur.",
                "Notions élémentaires d'électricité (tension en Volts, puissance en Watts) utiles mais réexpliquées."
            ),
            diagramType = CourseDiagramType.VON_NEUMANN,
            diagramCaption = "Flux d'instructions et de données entre Entrées/Sorties, Unité de Commande, UAL et Mémoire via les 3 bus système.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Fondements : Modèle de Von Neumann et Cycle d'exécution",
                    overview = "Comment un ordinateur exécute des milliards d'instructions par seconde.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Les 4 blocs de Von Neumann et les 3 bus",
                            beginnerExplanation = "Un ordinateur reçoit des informations (clavier, souris), les traite dans le processeur (le cerveau), utilise une mémoire de travail rapide (RAM) et affiche le résultat (écran, imprimante). Tout circule sur des autoroutes électriques appelées bus.",
                            proDeepDive = "L'architecture de Von Neumann unifie données et instructions en mémoire centrale. Le Bus d'Adresses (unidirectionnel CPU -> RAM) sélectionne la cellule mémoire ; le Bus de Données (bidirectionnel, 64 bits sur x86_64) transporte l'octet ou le mot ; le Bus de Contrôle véhicule les signaux R/W, horloge (CLK) et interruptions (IRQ).",
                            concreteExample = "Quand vous cliquez sur une icône, le contrôleur USB génère une IRQ, le CPU lit l'instruction depuis la RAM via le bus de données et exécute l'affichage."
                        ),
                        CourseSubChapter(
                            title = "1.2 Cycle Fetch - Decode - Execute",
                            beginnerExplanation = "À chaque battement d'horloge (ex. 3,5 milliards par seconde pour 3,5 GHz), le processeur cherche une instruction, la décode puis l'exécute.",
                            proDeepDive = "Le registre PC (Program Counter) pointe sur l'instruction suivante. Phase Fetch : chargement dans l'IR (Instruction Register). Phase Decode : l'unité de commande génère les micro-opérations. Phase Execute : l'UAL réalise l'opération arithmétique/logique ou le chargement registre. Les CPU modernes utilisent le pipeline et l'exécution spéculative (Out-of-Order)."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Carte mère, Processeur (CPU) et Mémoires (RAM / ROM)",
                    overview = "Le cœur de calcul et d'interconnexion du PC.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Carte mère : Formatos, Chipset, Socket et VRM",
                            beginnerExplanation = "La carte mère est la grande plaque qui relie toutes les pièces. Son format (ATX, Micro-ATX, Mini-ITX) détermine sa taille et le nombre de cartes qu'on peut y brancher.",
                            proDeepDive = "Le Socket (LGA chez Intel où les broches sont sur la carte mère, AM4/AM5 chez AMD) impose une compatibilité mécanique et électrique stricte. Les VRM (Voltage Regulator Modules) convertissent le +12V EPS en ~1,1–1,35V stable pour le CPU. Le Chipset (ex. B760, X670) gère les lignes PCIe secondaires, USB, SATA et audio.",
                            warning = "Ne touchez jamais les broches dorées d'un socket LGA avec les doigts : une seule broche tordue empêche le démarrage ou désactive un canal RAM."
                        ),
                        CourseSubChapter(
                            title = "2.2 RAM (DDR4 / DDR5) vs ROM / Flash UEFI",
                            beginnerExplanation = "La RAM est la mémoire temporaire ultra-rapide qui s'efface quand on éteint le PC. La ROM/Flash garde en permanence le petit programme de démarrage (BIOS/UEFI).",
                            proDeepDive = "La DDR4 (288 broches, 1.2V) et la DDR5 (288 broches mais encoche différente, 1.1V, gestion PMIC intégrée sur la barrette) ne sont pas interchangeables. Installer 2 barrettes identiques sur les slots A2/B2 active le mode Dual-Channel, doublant la bande passante mémoire (ex. 64 bits -> 128 bits).",
                            concreteExample = "Sur une carte mère à 4 slots (A1, A2, B1, B2), placer 2x8 Go dans A2 et B2 offre de meilleures performances que 1x16 Go en Single-Channel."
                        )
                    )
                ),
                CourseChapter(
                    number = 3,
                    title = "Stockage, Carte Graphique (GPU) et Alimentation (PSU)",
                    overview = "Conserver les données, accélérer l'affichage et alimenter en toute sécurité.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "3.1 HDD vs SSD SATA vs SSD M.2 NVMe",
                            beginnerExplanation = "Le HDD utilise des disques magnétiques qui tournent (lent mais économique pour archiver). Le SSD utilise des puces mémoire flash rapides. Le SSD NVMe se branche directement sur la carte mère et est jusqu'à 10 fois plus rapide qu'un SSD SATA.",
                            proDeepDive = "Le HDD plafonne à ~150 Mo/s (temps d'accès ~12 ms). Le SSD SATA III AHCI est bridé à 6 Gbps (~550 Mo/s). Le SSD M.2 NVMe utilise le protocole PCIe (Gen3 x4 ~3500 Mo/s, Gen4 x4 ~7000 Mo/s) avec files parallèles jusqu'à 64K queues. Attention : certains ports M.2 n'acceptent que NVMe (Key M), d'autres aussi SATA.",
                            commandOrCode = "wmic diskdrive get model,interfacetype,size"
                        ),
                        CourseSubChapter(
                            title = "3.2 PSU (Alimentation) et Connectique complète",
                            beginnerExplanation = "L'alimentation transforme le courant de la prise murale (220V) en petites tensions sûres pour le PC. Plus la certification (80+ Bronze, Gold) est élevée, moins elle chauffe et gaspille d'électricité.",
                            proDeepDive = "Une PSU fournit +12V (CPU EPS 4+4 pins, GPU PCIe 6+2 ou 12VHPWR), +5V (USB, logique disques) et +3.3V (M.2, RAM, chipset) via le connecteur ATX 24 broches. Calculez le TDP total (CPU + GPU) avec 30% de marge pour travailler dans la plage d'efficacité optimale (50-70% de charge).",
                            warning = "Ne jamais réutiliser les câbles modulaires d'une marque d'alimentation sur une autre marque : les brochages côté PSU ne sont pas standardisés et peuvent détruire vos disques."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Synthèse architecture matérielle",
                    body = "L'équilibre d'un PC repose sur la cohérence entre CPU, RAM dual-channel, SSD NVMe pour l'OS et une alimentation certifiée dimensionnée avec marge.",
                    keyPoints = listOf(
                        "ATX 24 broches = carte mère | EPS 4+4 = processeur | PCIe 6+2 = carte graphique",
                        "USB 3.2 (bleu/rouge), HDMI/DisplayPort (vidéo), RJ45 (Ethernet Gigabit)"
                    )
                )
            ),
            toolsRequired = listOf(
                "Bracelet antistatique (ESD) relié à la terre",
                "Tournevis cruciforme PH2 magnétique isolé",
                "Multimètre numérique ou testeur d'alimentation ATX",
                "Fiche technique (manuel) de la carte mère"
            ),
            procedures = listOf(
                CourseProcedure(1, "Sécuriser le poste", "Éteignez le PC, débranchez le câble 220V et appuyez 5 secondes sur le bouton Power pour vider les condensateurs."),
                CourseProcedure(2, "Identifier la carte mère et le socket", "Relevez la référence sérigraphiée sur le PCB (ex. ASUS PRIME B550M) et vérifiez le socket CPU."),
                CourseProcedure(3, "Contrôler les slots RAM et stockage", "Repérez les slots A2/B2 (souvent colorés différemment) et le slot M.2 principal câblé au CPU."),
                CourseProcedure(4, "Vérifier tous les câbles d'alimentation", "Contrôlez ATX 24 pins, EPS 4+4 en haut à gauche de la carte mère, SATA data/power et connecteurs façade (PWR_SW, RESET_SW).")
            ),
            commonErrors = listOf(
                CourseErrorSolution(
                    errorTitle = "Câble écran branché sur la carte mère avec GPU dédié",
                    symptom = "Le PC s'allume, les ventilateurs tournent mais l'écran affiche 'No Signal'.",
                    rootCause = "La sortie vidéo intégrée de la carte mère est désactivée automatiquement lorsqu'une carte graphique PCIe est détectée.",
                    solution = "Brancher le câble HDMI ou DisplayPort directement sur les ports horizontaux de la carte graphique dédiée."
                ),
                CourseErrorSolution(
                    errorTitle = "Oubli du câble EPS 4+4 CPU",
                    symptom = "Les LED de la carte mère s'allument 1 seconde puis s'éteignent ou aucun signal vidéo.",
                    rootCause = "Le connecteur ATX 24 broches ne suffit pas à alimenter le processeur.",
                    solution = "Brancher fermement le câble CPU 4+4 broches en haut à gauche de la carte mère."
                )
            ),
            courseSummary = "Un ordinateur fonctionne selon le modèle de Von Neumann en exécutant des instructions via CPU, RAM et bus système. La carte mère relie CPU, RAM dual-channel, stockage NVMe/SATA et GPU, tous alimentés par des rails DC régulés (+12V, +5V, +3.3V). Maîtriser cette cartographie est le socle de toute maintenance.",
            courseGlossary = listOf(
                GlossaryTerm("Von Neumann", "Architecture", "Modèle informatique unifiant données et instructions dans une mémoire centrale reliée au CPU."),
                GlossaryTerm("Socket", "Matériel", "Support physique sur la carte mère accueillant le processeur (ex. LGA1700, AM5)."),
                GlossaryTerm("NVMe", "Stockage", "Protocole rapide exploitant directement le bus PCIe pour les SSD M.2."),
                GlossaryTerm("VRM", "Alimentation", "Étage d'alimentation sur la carte mère régulant la tension exacte du CPU.")
            ),
            practicalExercise = PracticalExercise(
                title = "Audit complet d'une configuration PC de bureau",
                scenario = "Un client souhaite moderniser un PC lent équipé d'un processeur Intel Core i5 (LGA1200), 1 barrette de 4 Go DDR4, un HDD mécanique de 1 To et une alimentation générique sans marque de 350W. Son budget permet d'ajouter un composant de stockage et de la RAM.",
                tasks = listOf(
                    "1. Identifier le goulot d'étranglement principal rendant Windows très lent.",
                    "2. Proposer un upgrade RAM optimal en tenant compte du Dual-Channel.",
                    "3. Indiquer comment vérifier si la carte mère supporte un SSD M.2 NVMe et quelle précaution prendre pour l'alimentation."
                ),
                detailedSolution = "1. Le goulot d'étranglement majeur est le HDD mécanique (120 Mo/s) couplé aux 4 Go de RAM saturant le fichier d'échange.\n2. Ajouter une barrette DDR4 identique (ou remplacer par 2x8 Go DDR4 en slots A2/B2) pour activer le Dual-Channel (16 Go au total).\n3. Vérifier sur la carte mère (ou son manuel) la présence d'un port M.2 Key M PCIe ; si absent, utiliser un SSD SATA 2.5 pouces (550 Mo/s). Remplacer l'alimentation générique 350W par une alimentation certifiée 80+ Bronze (450W-550W) pour sécuriser l'ensemble contre les surtensions."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_maint_arch_1",
                title = "Quiz Évaluation — Architecture d'un ordinateur",
                department = Department.MAINTENANCE,
                level = CourseLevel.DEBUTANT,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("q_ma_1", QuestionType.QCM, "Quel composant exécute le cycle Fetch-Decode-Execute ?", listOf("Le disque SSD", "Le processeur (CPU)", "L'alimentation PSU", "Le câble SATA"), 1, explanation = "Le CPU récupère l'instruction en mémoire (Fetch), la décode (Decode) et l'exécute (Execute).", topicTag = "CPU"),
                    QuizQuestion("q_ma_2", QuestionType.QCM, "Laquelle de ces mémoires est volatile (effacée à l'extinction) ?", listOf("ROM UEFI", "SSD NVMe", "RAM DDR4/DDR5", "Disque HDD"), 2, explanation = "La RAM perd son contenu dès que l'alimentation électrique est coupée.", topicTag = "Mémoires"),
                    QuizQuestion("q_ma_3", QuestionType.QCM, "Quel connecteur alimente directement la carte mère ?", listOf("ATX 24 broches", "SATA 15 broches", "RJ45 8 broches", "USB Type-C"), 0, explanation = "Le grand connecteur ATX 24 broches fournit les tensions +3.3V, +5V et +12V à la carte mère.", topicTag = "Alimentation"),
                    QuizQuestion("q_ma_4", QuestionType.VRAI_FAUX, "Une barrette DDR4 peut s'insérer dans un slot DDR5 si on appuie assez fort.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! L'encoche mécanique (détrompeur) est placée différemment et la gestion électrique diffère.", topicTag = "RAM"),
                    QuizQuestion("q_ma_5", QuestionType.QCM, "Quel format de carte mère est le plus compact parmi les trois ?", listOf("ATX", "Micro-ATX", "Mini-ITX", "E-ATX"), 2, explanation = "Le Mini-ITX mesure 17x17 cm, plus compact que le Micro-ATX (24.4x24.4 cm) et l'ATX.", topicTag = "Carte mère"),
                    QuizQuestion("q_ma_6", QuestionType.QCM, "Quel type de stockage offre les meilleurs débits grâce au bus PCIe ?", listOf("HDD 7200 tr/min", "SSD SATA 2.5\"", "SSD M.2 NVMe", "Lecteur optique DVD"), 2, explanation = "NVMe communique directement via les lignes PCIe (3500 à 7000+ Mo/s).", topicTag = "Stockage"),
                    QuizQuestion("q_ma_7", QuestionType.QCM, "À quoi sert le câble EPS 4+4 broches ?", listOf("Alimenter le processeur (CPU)", "Alimenter les ventilateurs RGB", "Transférer les données USB", "Connecter le bouton Power"), 0, explanation = "Le câble EPS 4+4 (ou 8 broches) fournit le +12V dédié aux VRM du processeur.", topicTag = "Alimentation"),
                    QuizQuestion("q_ma_8", QuestionType.QCM, "Que permet l'installation de 2 barrettes RAM identiques dans les slots A2 et B2 ?", listOf("Doubler la tension à 2.4V", "Activer le mode Dual-Channel", "Convertir la RAM en SSD", "Désactiver le BIOS"), 1, explanation = "Le Dual-Channel double la largeur du bus mémoire entre le contrôleur CPU et la RAM.", topicTag = "RAM"),
                    QuizQuestion("q_ma_9", QuestionType.QCM, "Quel bus transporte uniquement les signaux de lecture/écriture et d'horloge ?", listOf("Bus de données", "Bus d'adresses", "Bus de contrôle", "Bus USB"), 2, explanation = "Le bus de contrôle synchronise les échanges (R/W, IRQ, CLK).", topicTag = "Von Neumann"),
                    QuizQuestion("q_ma_10", QuestionType.VRAI_FAUX, "Les câbles modulaires d'une alimentation sont universels entre toutes les marques.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! Le brochage côté bloc PSU varie selon les fabricants ; mélanger des câbles peut griller les composants.", topicTag = "Sécurité PSU")
                )
            )
        ),
        AcademyCourse(
            id = "maint_hw_2",
            title = "2. Maintenance matérielle : Montage PC, ESD, Refroidissement & Upgrade",
            department = Department.MAINTENANCE,
            level = CourseLevel.INTERMEDIAIRE,
            subjectCategory = "Maintenance Informatique",
            durationMinutes = 60,
            summary = "Montage et démontage complet d'un PC, protection ESD, pose de pâte thermique, flux d'air, upgrade RAM/SSD et maintenance préventive vs corrective.",
            introduction = "Passer de la théorie à l'atelier demande de la méthode, de la rigueur et des réflexes de sécurité. Ce module intermédiaire détaille la chronologie exacte d'assemblage d'un PC sans risque électrostatique, les bonnes pratiques d'upgrade RAM/NVMe et l'entretien thermique préventif d'un parc informatique.",
            objectives = listOf(
                "Appliquer le protocole complet de protection contre les décharges électrostatiques (ESD).",
                "Assembler hors-boîtier puis en boîtier une configuration complète sans erreur de câblage.",
                "Réaliser une mise à niveau RAM et SSD M.2 NVMe et vérifier la détection UEFI.",
                "Planifier un calendrier de maintenance préventive et calculer le bilan thermique d'un boîtier."
            ),
            prerequisites = listOf(
                "Avoir validé le cours 1 (Architecture complète d'un PC).",
                "Savoir identifier les connecteurs ATX, EPS, SATA et M.2."
            ),
            diagramType = CourseDiagramType.THERMAL_COOLING,
            diagramCaption = "Flux d'air idéal en pression légèrement positive : aspiration fraîche à l'avant, dissipation via pâte thermique, extraction arrière/haute.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Sécurité ESD et Préparation de l'atelier",
                    overview = "Protéger les circuits intégrés sensibles aux décharges invisibles.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Comprendre le risque ESD",
                            beginnerExplanation = "En marchant sur un sol sec ou un tapis, votre corps accumule de l'électricité statique. Une petite étincelle invisible suffit à endommager une barrette RAM ou une carte mère.",
                            proDeepDive = "Une décharge humaine inférieure à 3000V est imperceptible au toucher mais détruit les oxydes de grille CMOS submicroniques (seuil ~50–100V). Utilisez un bracelet relié à une prise de terre via résistance de sécurité 1 MΩ et posez les cartes sur un tapis dissipatif ou le carton de la carte mère (jamais sur l'extérieur conducteur d'un sachet antistatique !).",
                            warning = "Débranchez toujours la prise secteur avant toute intervention interne."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Assemblage méthodique et Upgrade RAM / SSD",
                    overview = "L'ordre optimal de montage pour éviter tout démontage inutile.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Montage hors-boîtier (Bench test) puis en châssis",
                            beginnerExplanation = "On installe d'abord le processeur, la RAM et le SSD M.2 sur la carte mère posée sur sa boîte en carton, car on a plus d'espace et de visibilité.",
                            proDeepDive = "Alignez le repère triangulaire du CPU avec celui du socket sans jamais exercer de pression verticale. Fermez le levier de rétention. Insérez les barrettes RAM dans A2/B2 jusqu'au double clic des loquets. Installez le SSD M.2 à 30° dans son connecteur et vissez sur l'entretoise M.2 (sans trop serrer). Posez les entretoises laiton du boîtier UNIQUEMENT aux trous correspondant à votre format ATX/mATX.",
                            concreteExample = "Une entretoise oubliée sous le PCB de la carte mère crée un court-circuit franc sur les pistes arrière +12V."
                        ),
                        CourseSubChapter(
                            title = "2.2 Application de la pâte thermique et refroidissement",
                            beginnerExplanation = "La pâte thermique comble les microscopiques défauts entre le processeur et le radiateur afin que la chaleur passe vite vers le ventilateur.",
                            proDeepDive = "Nettoyez l'ancienne pâte à l'alcool isopropylique ≥ 90%. Déposez un grain de riz (~4 mm) au centre de l'IHS (ou une croix fine sur les grands CPU AM5/LGA1700). Serrez les vis du ventirad en croix progressivement pour répartir la pression. Orientez les ventilateurs façade en aspiration (intake) et arrière/haut en extraction (exhaust)."
                        )
                    )
                ),
                CourseChapter(
                    number = 3,
                    title = "Maintenance préventive vs Maintenance corrective",
                    overview = "Anticiper la panne avant qu'elle n'immobilise l'utilisateur.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "3.1 Plan d'entretien périodique professionnel",
                            beginnerExplanation = "Nettoyer la poussière régulièrement évite que le PC chauffe, ralentisse ou s'éteigne brutalement.",
                            proDeepDive = "Maintenance préventive (tous les 3 à 6 mois) : soufflage à air sec en bloquant impérativement les pales des ventilateurs (un ventilateur qui tourne vite agit comme une dynamo et injecte une surtension inverse sur la carte mère !), contrôle des courbes de ventilation, vérification S.M.A.R.T. des SSD et renouvellement pâte thermique tous les 18-24 mois."
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf(
                "Bracelet et tapis antistatique ESD",
                "Alcool isopropylique 99% et chiffon microfibre non pelucheux",
                "Seringue de pâte thermique non conductrice",
                "Bombe à air sec ou souffleur électrique basse pression",
                "Jeu de tournevis de précision (PH0, PH1, PH2)"
            ),
            procedures = listOf(
                CourseProcedure(1, "Décharge complète et ouverture", "Couper l'interrupteur PSU, retirer le câble secteur, maintenir Power 5s, ouvrir le panneau latéral."),
                CourseProcedure(2, "Montage CPU + RAM + M.2 sur table", "Poser la CM sur carton sec, aligner triangle CPU, clipser RAM en A2/B2, visser SSD M.2."),
                CourseProcedure(3, "Installation carte mère & flux d'air", "Vérifier les entretoises châssis, insérer l'I/O shield, visser la CM sans forcer, brancher les ventilateurs sur SYS_FAN."),
                CourseProcedure(4, "Câblage final & premier POST", "Brancher ATX 24p, EPS 4+4, PCIe GPU, panneau avant (PWR_SW), puis tester l'accès UEFI et la température CPU au repos (<45°C).")
            ),
            commonErrors = listOf(
                CourseErrorSolution(
                    errorTitle = "Film plastique oublié sous la base du ventirad",
                    symptom = "Le processeur atteint 95-100°C dès le bureau Windows puis se coupe.",
                    rootCause = "L'autocollant de protection 'Remove before install' bloque le transfert thermique.",
                    solution = "Démonter le ventirad, retirer le film plastique, nettoyer et réappliquer de la pâte thermique."
                ),
                CourseErrorSolution(
                    errorTitle = "Barrette RAM partiellement clipsée",
                    symptom = "Écran noir ou 8 Go détectés au lieu de 16 Go.",
                    rootCause = "Un des deux côtés de la barrette DDR4/DDR5 n'est pas verrouillé au fond du slot.",
                    solution = "Appuyer fermement aux deux extrémités jusqu'au clic net des loquets latéraux."
                )
            ),
            courseSummary = "Un montage réussi respecte la sécurité ESD, l'assemblage préliminaire hors-boîtier, la gestion stricte des entretoises, une pose homogène de pâte thermique et un flux d'air équilibré. La maintenance préventive prolonge la durée de vie des composants de plusieurs années.",
            courseGlossary = listOf(
                GlossaryTerm("ESD", "Sécurité", "Electrostatic Discharge : décharge électrostatique dangereuse pour les composants électroniques."),
                GlossaryTerm("Entretoise", "Mécanique", "Pièce métallique isolant et maintenant la carte mère au-dessus du châssis du boîtier."),
                GlossaryTerm("IHS", "Thermique", "Integrated Heat Spreader : couvercle métallique du processeur en contact avec le ventirad.")
            ),
            practicalExercise = PracticalExercise(
                title = "Planification d'un montage et diagnostic thermique d'atelier",
                scenario = "Un technicien junior vient d'assembler un PC fixe. Au démarrage, la température CPU dans le BIOS grimpe à 88°C en 30 secondes et le ventilateur du boîtier arrière souffle vers l'intérieur.",
                tasks = listOf(
                    "1. Citer 3 causes possibles à la montée rapide à 88°C.",
                    "2. Corriger l'erreur de flux d'air constatée sur le ventilateur arrière.",
                    "3. Indiquer comment vérifier la bonne installation du ventilateur CPU."
                ),
                detailedSolution = "1. Causes probables : film plastique laissé sous le radiateur, absence/manque de pâte thermique, ou ventirad mal serré ne faisant pas contact sur l'IHS.\n2. Retourner le ventilateur arrière afin qu'il extraie l'air chaud vers l'extérieur (la flèche sur le cadre du ventilateur indique le sens du flux).\n3. Vérifier que le ventilateur CPU tourne et est branché sur le connecteur CPU_FAN (et non SYS_FAN), puis serrer les vis en croix et contrôler la température sous 40-45°C au repos dans l'UEFI."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_maint_hw_2",
                title = "Quiz Évaluation — Maintenance Matérielle & Montage",
                department = Department.MAINTENANCE,
                level = CourseLevel.INTERMEDIAIRE,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("q_hw_1", QuestionType.QCM, "Avant de toucher la carte mère, quelle est la première action de sécurité ?", listOf("Allumer le PC à pleine puissance", "Débrancher le secteur et vider les condensateurs", "Mouiller ses doigts", "Retirer la pile BIOS en marche"), 1, explanation = "On coupe toujours l'alimentation secteur et on appuie 5s sur Power pour décharger les condensateurs.", topicTag = "Sécurité ESD"),
                    QuizQuestion("q_hw_2", QuestionType.QCM, "À quel angle insère-t-on généralement un SSD M.2 avant de le visser ?", listOf("90 degrés", "30 degrés", "0 degré à plat en force", "180 degrés"), 1, explanation = "Un SSD M.2 s'insère à environ 25-30° dans son slot puis est abaissé sur l'entretoise.", topicTag = "Stockage"),
                    QuizQuestion("q_hw_3", QuestionType.QCM, "Pourquoi bloquer les pales d'un ventilateur lors d'un soufflage à l'air sec ?", listOf("Pour qu'il fasse moins de bruit", "Pour éviter d'endommager le roulement et générer un courant induit", "Pour refroidir la bombe à air", "Pour augmenter les RPM"), 1, explanation = "Une rotation forcée rapide abîme le palier et peut renvoyer une tension parasite sur la carte mère.", topicTag = "Préventif"),
                    QuizQuestion("q_hw_4", QuestionType.VRAI_FAUX, "On peut visser une carte mère directement sur la tôle du boîtier sans entretoises.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! Sans entretoises, les soudures arrière touchent la masse métallique et provoquent un court-circuit.", topicTag = "Montage"),
                    QuizQuestion("q_hw_5", QuestionType.QCM, "Quel solvant utilise-t-on pour nettoyer une ancienne pâte thermique ?", listOf("Eau du robinet", "Alcool isopropylique (IPA 90-99%)", "Huile minérale", "Acétone pure sur plastique"), 1, explanation = "L'alcool isopropylique dissout la pâte, s'évapore vite et ne laisse aucun résidu conducteur.", topicTag = "Thermique"),
                    QuizQuestion("q_hw_6", QuestionType.QCM, "À quoi sert principalement la pâte thermique ?", listOf("Coller le processeur", "Combler les micro-aspérités pour améliorer la conduction thermique", "Isoler le CPU électriquement du socket", "Lubrifier le ventilateur"), 1, explanation = "L'air est un mauvais conducteur : la pâte remplace l'air entre l'IHS et la semelle du ventirad.", topicTag = "Thermique"),
                    QuizQuestion("q_hw_7", QuestionType.QCM, "Sur quel connecteur doit être branché le ventilateur du processeur ?", listOf("CPU_FAN", "JFP1", "USB3_HEADER", "SATA_1"), 0, explanation = "CPU_FAN permet à la carte mère de réguler la vitesse selon la sonde CPU et d'alerter en cas de panne.", topicTag = "Câblage"),
                    QuizQuestion("q_hw_8", QuestionType.QCM, "Comment doit être serré un ventirad à 4 vis ?", listOf("Une vis à fond puis les autres", "Progressivement en diagonale (en croix)", "Uniquement deux vis", "À la pince multiprise"), 1, explanation = "Le serrage en croix garantit une pression uniforme sur l'IHS et évite de tordre le socket.", topicTag = "Montage"),
                    QuizQuestion("q_hw_9", QuestionType.QCM, "Quelle action relève de la maintenance préventive ?", listOf("Remplacer une carte mère grillée", "Dépoussiérer et vérifier la santé S.M.A.R.T. tous les 6 mois", "Récupérer un disque tombé en panne", "Changer un écran cassé"), 1, explanation = "Le préventif agit avant la panne pour maintenir la fiabilité du matériel.", topicTag = "Préventif"),
                    QuizQuestion("q_hw_10", QuestionType.VRAI_FAUX, "L'extérieur d'un sachet antistatique métallisé peut être conducteur.", listOf("Vrai", "Faux"), 0, explanation = "Vrai ! La couche externe dissipative/conductrice ne doit pas servir de support sous tension ; posez la CM sur du carton sec.", topicTag = "ESD")
                )
            )
        ),
        AcademyCourse(
            id = "maint_sw_3",
            title = "3. Maintenance logicielle : Pilotes, Optimisation, Réparation & Sauvegarde",
            department = Department.MAINTENANCE,
            level = CourseLevel.DEBUTANT,
            subjectCategory = "Maintenance Informatique",
            durationMinutes = 45,
            summary = "Installation propre des logiciels, gestion des pilotes (Hardware IDs), Gestionnaire des tâches, Gestion des disques, réparation SFC/DISM et stratégie de sauvegarde.",
            introduction = "Près de la moitié des interventions en atelier de maintenance proviennent de pannes logicielles : pilotes corrompus, logiciels publicitaires au démarrage, fichiers système endommagés ou absence de sauvegarde. Ce cours vous donne les outils natifs et réflexes professionnels pour assainir, accélérer et sécuriser un système d'exploitation.",
            objectives = listOf(
                "Diagnostiquer un périphérique non reconnu via son Hardware ID (PCI\\VEN_...&DEV_...).",
                "Analyser la charge CPU, RAM et Disque dans le Gestionnaire des tâches.",
                "Réparer l'image système Windows avec les commandes SFC et DISM.",
                "Mettre en place une stratégie de sauvegarde fiable (règle 3-2-1 et points de restauration)."
            ),
            prerequisites = listOf(
                "Savoir naviguer dans l'interface de Windows 10 ou Windows 11."
            ),
            diagramType = CourseDiagramType.PC_BOOT_POST,
            diagramCaption = "De la détection matérielle UEFI au chargement des pilotes noyau : rôle clé des drivers et de l'intégrité des fichiers système.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Gestion professionnelle des pilotes et Périphériques",
                    overview = "Faire dialoguer parfaitement le système et chaque composant matériel.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Identifier un pilote manquant ou défaillant",
                            beginnerExplanation = "Si le Wi-Fi, le son ou la carte graphique ne fonctionnent pas après une installation, il manque souvent un pilote (driver). Le Gestionnaire de périphériques affiche alors un point d'exclamation jaune.",
                            proDeepDive = "Ouvrez devmgmt.msc, clic droit -> Propriétés -> Détails -> Numéros d'identification du matériel (ex. PCI\\VEN_8086&DEV_A0ED). VEN indique le fabricant (8086 = Intel, 10DE = NVIDIA, 10EC = Realtek) et DEV le modèle exact. Téléchargez toujours depuis le site officiel du constructeur (jamais depuis des installateurs tiers remplis de malwares).",
                            commandOrCode = "devmgmt.msc\npnputil /enum-drivers"
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Gestionnaire des tâches, Disques et Réparation SFC / DISM",
                    overview = "Diagnostiquer la lenteur et réparer le système sans tout formater.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Diagnostic de performance et nettoyage",
                            beginnerExplanation = "Le Gestionnaire des tâches (Ctrl+Maj+Échap) montre quel programme consomme trop de mémoire, de processeur ou de disque. L'onglet Démarrage permet de désactiver les logiciels inutiles qui ralentissent l'allumage.",
                            proDeepDive = "Un disque à 100% permanent révèle souvent un HDD mécanique saturé par Windows Search/Update ou un SSD défaillant. Utilisez diskmgmt.msc pour vérifier l'espace libre (laissez toujours au moins 15-20% libre sur un SSD pour le Wear Leveling et le TRIM).",
                            commandOrCode = "taskmgr\ndiskmgmt.msc\ncleanmgr"
                        ),
                        CourseSubChapter(
                            title = "2.2 Réparation d'intégrité système (DISM + SFC)",
                            beginnerExplanation = "Si des fichiers importants de Windows sont abîmés après une coupure de courant, deux commandes simples permettent de les vérifier et de les réparer automatiquement.",
                            proDeepDive = "Exécutez toujours DISM avant SFC en invité de commandes Administrateur : DISM répare d'abord le magasin de composants (WinSxS) à partir de Windows Update, puis sfc /scannow compare et restaure les fichiers système protégés.",
                            commandOrCode = "DISM /Online /Cleanup-Image /RestoreHealth\nsfc /scannow",
                            warning = "N'utilisez jamais de logiciels 'nettoyeurs de registre' automatiques agressifs : ils provoquent souvent des plantages système irréversibles."
                        )
                    )
                ),
                CourseChapter(
                    number = 3,
                    title = "Sauvegarde et Restauration (Règle 3-2-1)",
                    overview = "La seule protection infaillible contre les pannes et ransomwares.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "3.1 Appliquer la règle 3-2-1",
                            beginnerExplanation = "Ne gardez jamais vos documents importants à un seul endroit. Ayez une copie sur un disque externe débranché et/ou dans le cloud.",
                            proDeepDive = "Règle 3-2-1 : 3 copies de vos données, sur 2 supports différents (ex. SSD interne + disque dur externe), dont 1 copie hors site ou hors-ligne (air-gapped) contre les ransomwares et incendies/vols. Combinez avec la création d'une image système avant toute intervention lourde."
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf(
                "Compte Administrateur sur Windows",
                "Connexion Internet pour pilotes constructeurs et DISM",
                "Disque dur externe ou clé USB de sauvegarde"
            ),
            procedures = listOf(
                CourseProcedure(1, "Auditer les programmes au démarrage", "Ouvrir taskmgr (Ctrl+Maj+Échap) > Applications de démarrage, désactiver les lanceurs superflus.", "taskmgr"),
                CourseProcedure(2, "Contrôler les pilotes et matériel", "Lancer devmgmt.msc, inspecter les alertes jaunes et vérifier la version du pilote graphique/chipset.", "devmgmt.msc"),
                CourseProcedure(3, "Réparer l'image Windows", "Ouvrir CMD en Administrateur, lancer DISM puis SFC et redémarrer le PC.", "DISM /Online /Cleanup-Image /RestoreHealth && sfc /scannow"),
                CourseProcedure(4, "Créer un point de restauration & sauvegarde", "Activer la Protection du système sur C: et copier les dossiers critiques (Documents, Bureau, Projets) sur disque externe.")
            ),
            commonErrors = listOf(
                CourseErrorSolution(
                    errorTitle = "Installer des pilotes via des utilitaires douteux en ligne",
                    symptom = "Apparition de barres publicitaires, lenteurs ou écrans bleus après mise à jour.",
                    rootCause = "Les agrégateurs tiers installent souvent des pilotes génériques non signés ou des adwares.",
                    solution = "Désinstaller le pilote via devmgmt.msc et télécharger le paquet officiel directement chez Dell/HP/Lenovo/ASUS/Intel/AMD/NVIDIA."
                ),
                CourseErrorSolution(
                    errorTitle = "Disque C: saturé à 99%",
                    symptom = "Mises à jour impossibles et ralentissements extrêmes du SSD.",
                    rootCause = "Fichiers temporaires, dossiers Téléchargements volumineux et cache Windows Update.",
                    solution = "Utiliser le Nettoyage de disque (cleanmgr) avec 'Nettoyer les fichiers système' et libérer au moins 20% d'espace."
                )
            ),
            courseSummary = "La maintenance logicielle pro repose sur des pilotes officiels identifiés par Hardware ID, la surveillance des ressources via le Gestionnaire des tâches, la réparation native DISM/SFC et l'application rigoureuse de la sauvegarde 3-2-1.",
            courseGlossary = listOf(
                GlossaryTerm("Pilote (Driver)", "Logiciel", "Programme servant d'interprète entre le système d'exploitation et un composant matériel."),
                GlossaryTerm("SFC", "Windows", "System File Checker : utilitaire vérifiant et réparant les fichiers protégés de Windows."),
                GlossaryTerm("DISM", "Windows", "Outil de maintenance réparant le magasin d'images système Windows.")
            ),
            practicalExercise = PracticalExercise(
                title = "Intervention de maintenance logicielle sur poste bureautique lent",
                scenario = "Un poste Windows 11 met 3 minutes à démarrer, le Bluetooth ne fonctionne plus (icône jaune dans devmgmt.msc) et l'Explorateur plante fréquemment.",
                tasks = listOf(
                    "1. Quels outils natifs ouvrir en priorité et dans quel ordre ?",
                    "2. Comment identifier exactement le pilote Bluetooth manquant ?",
                    "3. Quelle séquence de commandes administrateur lancer pour réparer l'Explorateur ?"
                ),
                detailedSolution = "1. Ouvrir d'abord taskmgr (désactiver les programmes lourds au démarrage et vérifier l'utilisation disque/RAM), puis devmgmt.msc et enfin CMD en Administrateur.\n2. Dans devmgmt.msc > Propriétés du périphérique Bluetooth > Détails > Numéros d'identification du matériel (VEN_xxxx&DEV_xxxx) afin de télécharger le pilote exact sur le site du constructeur du PC.\n3. Lancer 'DISM /Online /Cleanup-Image /RestoreHealth' puis 'sfc /scannow', et redémarrer."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_maint_sw_3",
                title = "Quiz Évaluation — Maintenance Logicielle & Système",
                department = Department.MAINTENANCE,
                level = CourseLevel.DEBUTANT,
                timeLimitMinutes = 10,
                questions = listOf(
                    QuizQuestion("q_sw_1", QuestionType.QCM, "Quelle commande ouvre directement le Gestionnaire de périphériques Windows ?", listOf("devmgmt.msc", "notepad.exe", "ipconfig", "ping"), 0, explanation = "devmgmt.msc lance la console du Gestionnaire de périphériques.", topicTag = "Outils Windows"),
                    QuizQuestion("q_sw_2", QuestionType.QCM, "Quel raccourci clavier ouvre directement le Gestionnaire des tâches ?", listOf("Ctrl + Alt + F1", "Ctrl + Maj + Échap", "Win + L", "Alt + F4"), 1, explanation = "Ctrl + Maj + Échap ouvre immédiatement taskmgr sans passer par le menu sécurité.", topicTag = "Performance"),
                    QuizQuestion("q_sw_3", QuestionType.QCM, "Quelle commande répare les fichiers système protégés de Windows ?", listOf("sfc /scannow", "format C:", "ipconfig /flushdns", "dir /s"), 0, explanation = "sfc /scannow vérifie l'intégrité des fichiers protégés et restaure ceux qui sont corrompus.", topicTag = "Réparation"),
                    QuizQuestion("q_sw_4", QuestionType.QCM, "Dans la règle de sauvegarde 3-2-1, que signifie le '1' ?", listOf("1 seul mot de passe", "1 copie hors site ou hors-ligne", "1 heure de sauvegarde par an", "1 seul fichier zip"), 1, explanation = "3 copies, sur 2 supports différents, dont 1 hors site ou déconnectée contre vol/incendie/ransomware.", topicTag = "Sauvegarde"),
                    QuizQuestion("q_sw_5", QuestionType.QCM, "Quelle commande faut-il exécuter avant SFC pour réparer le magasin de composants Windows ?", listOf("DISM /Online /Cleanup-Image /RestoreHealth", "taskkill /f", "netstat -ano", "tree C:\\"), 0, explanation = "DISM répare l'image source utilisée ensuite par SFC.", topicTag = "Réparation"),
                    QuizQuestion("q_sw_6", QuestionType.VRAI_FAUX, "Un SSD doit idéalement conserver au moins 15 à 20% d'espace libre pour rester rapide et durable.", listOf("Vrai", "Faux"), 0, explanation = "Vrai ! Cet espace facilite l'équilibrage d'usure (Wear Leveling) et les performances d'écriture.", topicTag = "Stockage"),
                    QuizQuestion("q_sw_7", QuestionType.QCM, "Que permet d'identifier 'PCI\\VEN_8086&DEV_...' dans les propriétés d'un périphérique ?", listOf("Le mot de passe Wi-Fi", "Le fabricant exact et le modèle matériel pour trouver le pilote", "La température du SSD", "La clé de licence Office"), 1, explanation = "Le Hardware ID (Vendor + Device ID) identifie formellement la puce matérielle.", topicTag = "Pilotes"),
                    QuizQuestion("q_sw_8", QuestionType.QCM, "Où désactiver les applications inutiles qui ralentissent l'ouverture de session ?", listOf("Gestionnaire des tâches > Applications de démarrage", "Calculatrice", "Lecteur Windows Media", "Bloc-notes"), 0, explanation = "L'onglet Démarrage de taskmgr mesure l'impact et permet la désactivation sans désinstaller.", topicTag = "Optimisation"),
                    QuizQuestion("q_sw_9", QuestionType.VRAI_FAUX, "Télécharger des pilotes sur le site officiel du constructeur est plus sûr que d'utiliser des sites tiers inconnus.", listOf("Vrai", "Faux"), 0, explanation = "Vrai ! Les sites officiels garantissent des pilotes signés et exempts de malwares.", topicTag = "Sécurité"),
                    QuizQuestion("q_sw_10", QuestionType.QCM, "Quel utilitaire natif gère le partitionnement et les lettres de lecteurs sous Windows ?", listOf("diskmgmt.msc", "mspaint.exe", "calc.exe", "services.msc"), 0, explanation = "diskmgmt.msc ouvre la console Gestion des disques.", topicTag = "Disques")
                )
            )
        )
    )
    }
}
