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

object LinuxCurriculum {
    val courses: List<AcademyCourse> by lazy {
        listOf(
        AcademyCourse(
            id = "os_linux_distros",
            title = "Linux 1 : Distributions (Ubuntu, Mint, Zorin, Kali), FHS & Dual Boot",
            department = Department.OS,
            level = CourseLevel.DEBUTANT,
            subjectCategory = "Systèmes Linux",
            durationMinutes = 45,
            summary = "Découverte du monde Linux, choix de distribution, arborescence FHS (/etc, /home, /var, /bin), Live USB et installation Dual Boot sécurisée.",
            introduction = "Linux propulse plus de 90% des serveurs cloud, les supercalculateurs, Android et une grande partie des équipements réseau. Ce premier cours démystifie Linux pour les débutants : comment choisir une distribution adaptée, comprendre l'arborescence unique commençant par '/' et réussir un Dual Boot sans écraser Windows.",
            objectives = listOf(
                "Différencier le noyau Linux, les outils GNU et les distributions (Ubuntu, Mint, Zorin, Kali).",
                "Se repérer dans l'arborescence FHS (/, /home, /etc, /var, /boot/efi).",
                "Tester un système Linux en Live USB sans modifier le disque dur.",
                "Réussir un Dual Boot Windows + Linux avec GRUB en préservant la partition EFI."
            ),
            prerequisites = listOf("Notions de base sur les fichiers et le démarrage sur clé USB."),
            diagramType = CourseDiagramType.LINUX_FHS_PERMS,
            diagramCaption = "Structure logique Linux et modèle de droits u/g/o (Lecture=4, Écriture=2, Exécution=1).",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Comprendre Linux et choisir sa distribution",
                    overview = "Chaque usage technique possède sa distribution adaptée.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Ubuntu, Linux Mint, Zorin OS et Kali Linux",
                            beginnerExplanation = "Linux existe sous plusieurs 'saveurs' appelées distributions : Ubuntu est le grand classique universel, Linux Mint et Zorin OS ressemblent à Windows pour débuter en douceur, et Kali Linux est une boîte à outils spécialisée cybersécurité.",
                            proDeepDive = "Toutes partagent la base Debian/APT (.deb) mais diffèrent par l'environnement de bureau (GNOME, Cinnamon, XFCE) et le cycle de support (LTS 5 ans pour Ubuntu/Mint). Kali Linux tourne avec de nombreux outils d'audit préinstallés et ne doit jamais être utilisée comme OS bureautique principal pour un débutant."
                        ),
                        CourseSubChapter(
                            title = "1.2 L'arborescence FHS (Filesystem Hierarchy Standard)",
                            beginnerExplanation = "Sous Linux, il n'y a pas de lecteurs C: ou D:. Tout part d'une seule racine appelée '/' (slash). Vos documents personnels sont dans /home/votre_nom.",
                            proDeepDive = "/ (racine), /bin et /usr/bin (exécutables), /etc (fichiers de configuration texte), /var (données variables et logs /var/log), /dev (périphériques vus comme des fichiers, ex. /dev/nvme0n1), /boot/efi (point de montage EFI). Tout est fichier sous UNIX/Linux !"
                        )
                    )
                )
            ),
            sections = emptyList(),
            osSteps = listOf(
                OsGuideStep(1, "Tester en Live USB", "Démarrez sur la clé Ubuntu/Mint et cliquez sur 'Essayer' pour valider Wi-Fi, son et résolution écran."),
                OsGuideStep(2, "Préparer les partitions (/, /home)", "Créez une partition racine '/' en ext4 (30 Go minimum) et montez /boot/efi sur la partition EFI existante.", riskWarning = "Ne formatez JAMAIS la partition EFI existante en Dual Boot, sinon Windows ne démarrera plus !"),
                OsGuideStep(3, "Mettre à jour après installation", "Ouvrez le terminal (Ctrl+Alt+T) et mettez à jour le catalogue de paquets.", command = "sudo apt update && sudo apt upgrade -y")
            ),
            toolsRequired = listOf("Clé USB 8 Go+", "ISO Ubuntu LTS / Linux Mint / Zorin OS", "Logiciel BalenaEtcher ou Rufus"),
            procedures = listOf(
                CourseProcedure(1, "Sauvegarder Windows et réduire C:", "Sous Windows (diskmgmt.msc), réduire C: pour libérer 40 à 80 Go d'espace non alloué."),
                CourseProcedure(2, "Démarrer en Live USB", "Désactiver Fast Startup Windows et amorcer en UEFI sur la clé Linux."),
                CourseProcedure(3, "Installer à côté de Windows", "Choisir 'Installer à côté de Windows' (ou partitionnement manuel ext4 '/') et valider GRUB."),
                CourseProcedure(4, "Première mise à jour APT", "Lancer sudo apt update && sudo apt upgrade -y dans le terminal.", "sudo apt update && sudo apt upgrade -y")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Supprimer la partition Linux depuis Windows", "Au redémarrage suivant, le PC bloque sur 'grub rescue>'.", "Le chargeur GRUB pointait vers la partition Linux supprimée.", "Avant de supprimer Linux, restaurer le boot Windows (bcdboot) ou réinstaller l'entrée EFI Windows en priorité BIOS.")
            ),
            courseSummary = "Linux organise tout depuis la racine '/' selon le standard FHS. En Dual Boot, on installe Windows en premier, on libère de l'espace et on monte /boot/efi sans formater la partition EFI.",
            courseGlossary = listOf(
                GlossaryTerm("FHS", "Linux", "Filesystem Hierarchy Standard : organisation standard des dossiers sous Linux."),
                GlossaryTerm("GRUB", "Démarrage", "GRand Unified Bootloader : menu permettant de choisir entre Linux et Windows au boot."),
                GlossaryTerm("ext4", "Stockage", "Système de fichiers journalisé standard des distributions Linux.")
            ),
            practicalExercise = PracticalExercise(
                title = "Préparation d'un Dual Boot Windows 11 + Ubuntu 24.04 LTS",
                scenario = "Un étudiant H5 a un SSD de 512 Go avec Windows 11 déjà installé. Il souhaite installer Ubuntu sur 100 Go tout en gardant Windows intact.",
                tasks = listOf(
                    "1. Quelle manipulation effectuer d'abord dans Windows sans outil risqué ?",
                    "2. Quel système de fichiers choisir pour la partition racine '/' d'Ubuntu ?",
                    "3. Quelle erreur critique éviter concernant la partition EFI de 100 Mo ?"
                ),
                detailedSolution = "1. Sauvegarder les données importantes, puis ouvrir diskmgmt.msc sous Windows et réduire le volume C: de 100 Go (102400 Mo) pour obtenir un espace non alloué.\n2. Choisir le système de fichiers ext4 avec point de montage '/'.\n3. Ne jamais cocher 'Formater' sur la partition EFI (/boot/efi) existante afin de préserver les fichiers de démarrage Windows."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_lin_1",
                title = "Quiz Évaluation — Linux Découverte, FHS & Dual Boot",
                department = Department.OS,
                level = CourseLevel.DEBUTANT,
                timeLimitMinutes = 10,
                questions = listOf(
                    QuizQuestion("ql1_1", QuestionType.QCM, "Quel caractère représente la racine unique de l'arborescence Linux ?", listOf("C:\\", "/", "~", "root:"), 1, explanation = "Sous Linux, toute l'arborescence part de la racine '/'.", topicTag = "FHS"),
                    QuizQuestion("ql1_2", QuestionType.QCM, "Dans quel dossier sont stockés les fichiers de configuration système sous Linux ?", listOf("/etc", "/tmp", "/home", "/bin"), 0, explanation = "/etc contient les configurations système et services.", topicTag = "FHS"),
                    QuizQuestion("ql1_3", QuestionType.QCM, "Dans quel dossier se trouvent les journaux (logs) système ?", listOf("/var/log", "/etc/log", "/dev/log", "/usr/home"), 0, explanation = "/var/log regroupe syslog, auth.log, dmesg, etc.", topicTag = "FHS"),
                    QuizQuestion("ql1_4", QuestionType.QCM, "Quelle distribution est idéale pour débuter facilement en venant de Windows ?", listOf("Linux Mint ou Zorin OS", "Gentoo compilée", "Arch sans interface", "LFS"), 0, explanation = "Mint et Zorin OS offrent un bureau familier prêt à l'emploi.", topicTag = "Distributions"),
                    QuizQuestion("ql1_5", QuestionType.QCM, "Quel chargeur permet de choisir entre Linux et Windows au démarrage ?", listOf("GRUB", "BIOS Setup", "Taskmgr", "Rufus"), 0, explanation = "GRUB affiche le menu de sélection d'OS au démarrage.", topicTag = "Dual Boot"),
                    QuizQuestion("ql1_6", QuestionType.VRAI_FAUX, "Lors d'un Dual Boot, il faut formater la partition EFI existante de Windows.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! La formater détruirait le démarrage de Windows.", topicTag = "Dual Boot"),
                    QuizQuestion("ql1_7", QuestionType.QCM, "Quel système de fichiers est le standard par défaut pour installer Linux ?", listOf("NTFS", "FAT16", "ext4", "HFS"), 2, explanation = "ext4 est fiable, rapide et gère les permissions POSIX nativement.", topicTag = "Stockage"),
                    QuizQuestion("ql1_8", QuestionType.QCM, "Que permet le mode Live USB ?", listOf("Tester Linux en mémoire vive sans modifier le disque dur", "Effacer le BIOS", "Doubler la capacité SSD", "Supprimer Windows"), 0, explanation = "Le Live USB permet de vérifier la compatibilité matérielle sans installation.", topicTag = "Live USB"),
                    QuizQuestion("ql1_9", QuestionType.QCM, "Où sont rangés les dossiers personnels des utilisateurs standard ?", listOf("/home/<utilisateur>", "/etc/<utilisateur>", "/bin/<utilisateur>", "/boot"), 0, explanation = "Chaque utilisateur dispose de son espace dans /home/nom.", topicTag = "FHS"),
                    QuizQuestion("ql1_10", QuestionType.QCM, "À quel usage spécifique est destinée Kali Linux ?", listOf("Montage vidéo 4K", "Audit de sécurité et laboratoire cybersécurité autorisé", "Bureautique scolaire primaire", "Jeux vidéo AAA"), 1, explanation = "Kali Linux regroupe des outils professionnels de test d'intrusion et d'audit.", topicTag = "Distributions")
                )
            )
        ),
        AcademyCourse(
            id = "os_linux_admin",
            title = "Linux 2 : Terminal Bash, Utilisateurs, Permissions & Paquets",
            department = Department.OS,
            level = CourseLevel.INTERMEDIAIRE,
            subjectCategory = "Systèmes Linux",
            durationMinutes = 50,
            summary = "Navigation Shell Bash, manipulation de fichiers, utilisateurs/sudo, calcul des permissions chmod/chown et gestion des paquets APT.",
            introduction = "Le terminal Linux (Bash) est l'outil le plus rapide et fiable pour administrer une machine locale ou un serveur distant via SSH. Ce module intermédiaire vous fait maîtriser les commandes essentielles, la gestion des comptes et le système de permissions POSIX (rwx / chmod / chown).",
            objectives = listOf(
                "Naviguer et manipuler fichiers/dossiers en ligne de commande (pwd, ls, cd, cp, mv, rm, grep, find).",
                "Créer et gérer utilisateurs et groupes (adduser, usermod -aG sudo).",
                "Calculer et appliquer des droits numériques et symboliques (chmod 750, chown).",
                "Installer, mettre à jour et supprimer des logiciels proprement avec APT."
            ),
            prerequisites = listOf("Connaître l'arborescence FHS Linux de base (/, /home, /etc)."),
            diagramType = CourseDiagramType.LINUX_FHS_PERMS,
            diagramCaption = "Décomposition d'un droit POSIX : r=4 (lecture), w=2 (écriture), x=1 (exécution) appliqués à u (propriétaire), g (groupe), o (autres).",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Commandes essentielles du Shell Bash",
                    overview = "Travailler efficacement dans le terminal.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Navigation, recherche et redirections",
                            beginnerExplanation = "pwd vous dit où vous êtes, ls liste les fichiers, cd change de dossier et cat affiche le contenu d'un fichier texte.",
                            proDeepDive = "Utilisez la complétion automatique par Tab pour éviter les fautes de frappe. Combinez grep (filtrage texte), pipes '|' et redirections (> écrase, >> ajoute). Exemple : grep -rn 'ERROR' /var/log/syslog > erreurs.txt.",
                            commandOrCode = "pwd && ls -lah\nmkdir -p ~/projet/{src,docs}\ncp -r src/ backup/\ngrep -rn \"ERROR\" /var/log/"
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Utilisateurs, sudo et Permissions chmod / chown",
                    overview = "Sécuriser chaque fichier et script sur un système multi-utilisateurs.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Maîtriser chmod (4-2-1) et chown",
                            beginnerExplanation = "Chaque fichier appartient à un propriétaire et un groupe. On attribue trois niveaux de droits : Lire (r=4), Écrire (w=2), Exécuter (x=1). Pour obtenir 7 (tout faire), on additionne 4+2+1.",
                            proDeepDive = "Sur un fichier, x autorise l'exécution en tant que programme/script. Sur un répertoire, x autorise la traversée (cd) ! Ainsi, chmod 750 dossier donne rwx au propriétaire, r-x au groupe et aucun accès aux autres. Utilisez chown user:group fichier pour changer le propriétaire.",
                            commandOrCode = "sudo adduser alice\nsudo usermod -aG sudo alice\nchmod 750 deploiement.sh\nsudo chown alice:dev /srv/app",
                            warning = "N'exécutez jamais 'chmod -R 777 /' ni 'sudo rm -rf /' : cela détruit la sécurité et les fichiers système."
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("Terminal Linux Ubuntu/Debian/Mint", "Droits sudo pour administration utilisateurs/paquets"),
            procedures = listOf(
                CourseProcedure(1, "Mettre à jour le dépôt APT", "Toujours rafraîchir l'index avant d'installer un paquet.", "sudo apt update"),
                CourseProcedure(2, "Créer un compte stagiaire limité", "Créer l'utilisateur et vérifier son dossier /home.", "sudo adduser stagiaire"),
                CourseProcedure(3, "Créer un script sécurisé", "Créer script.sh, restreindre les droits à 750 et exécuter.", "chmod 750 script.sh && ./script.sh"),
                CourseProcedure(4, "Nettoyer les paquets inutiles", "Supprimer les dépendances orphelines après désinstallation.", "sudo apt autoremove")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Permission denied lors de ./mon_script.sh", "Le fichier existe mais refuse de s'exécuter.", "Le bit d'exécution (x) n'est pas activé sur le fichier.", "Exécuter 'chmod u+x mon_script.sh' (ou chmod 750) puis relancer ./mon_script.sh.")
            ),
            courseSummary = "La maîtrise du Bash repose sur les commandes de navigation/filtrage (ls, grep), l'administration via sudo/adduser, le calcul des droits POSIX (r=4, w=2, x=1) et la gestion APT.",
            courseGlossary = listOf(
                GlossaryTerm("chmod", "Permissions", "Change Mode : commande modifiant les droits rwx d'un fichier ou dossier."),
                GlossaryTerm("chown", "Permissions", "Change Owner : commande modifiant le propriétaire et le groupe d'un élément."),
                GlossaryTerm("sudo", "Sécurité", "Superuser Do : exécute une commande ponctuelle avec privilèges administrateur.")
            ),
            practicalExercise = PracticalExercise(
                title = "Mise en place d'un dossier projet sécurisé sous Linux",
                scenario = "Vous devez créer un dossier /srv/equipe appartenant à l'utilisateur 'jacques' et au groupe 'tech', lisible et exécutable par le groupe mais totalement interdit aux autres utilisateurs.",
                tasks = listOf(
                    "1. Écrire la commande créant le dossier /srv/equipe.",
                    "2. Écrire la commande attribuant le propriétaire jacques et le groupe tech.",
                    "3. Quel code numérique chmod correspond à rwx pour le propriétaire, r-x pour le groupe et --- pour les autres ?"
                ),
                detailedSolution = "1. sudo mkdir -p /srv/equipe\n2. sudo chown jacques:tech /srv/equipe\n3. Propriétaire rwx (4+2+1=7), Groupe r-x (4+0+1=5), Autres --- (0) -> chmod 750 /srv/equipe."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_lin_2",
                title = "Quiz Évaluation — Linux Terminal, Permissions & APT",
                department = Department.OS,
                level = CourseLevel.INTERMEDIAIRE,
                timeLimitMinutes = 10,
                questions = listOf(
                    QuizQuestion("ql2_1", QuestionType.QCM, "Quelle commande affiche tous les fichiers y compris cachés (.) avec détails ?", listOf("ls -la", "cd ..", "pwd", "touch"), 0, explanation = "-l affiche les détails (droits, taille, date) et -a inclut les fichiers cachés.", topicTag = "Bash"),
                    QuizQuestion("ql2_2", QuestionType.QCM, "Quelle valeur octale correspond au droit 'rwx' (lecture + écriture + exécution) ?", listOf("4", "5", "6", "7"), 3, explanation = "r=4, w=2, x=1 => 4+2+1 = 7.", topicTag = "Permissions"),
                    QuizQuestion("ql2_3", QuestionType.QCM, "Que fait la commande 'chmod 644 fichier.txt' ?", listOf("rw-r--r--", "rwxrwxrwx", "r--r--r--", "rw-rw----"), 0, explanation = "6=rw- (propriétaire), 4=r-- (groupe), 4=r-- (autres).", topicTag = "Permissions"),
                    QuizQuestion("ql2_4", QuestionType.QCM, "Quelle commande change le propriétaire d'un fichier ?", listOf("chmod", "chown", "chgrp_only", "passwd"), 1, explanation = "chown (change owner) modifie le propriétaire (et optionnellement :groupe).", topicTag = "Permissions"),
                    QuizQuestion("ql2_5", QuestionType.QCM, "Quelle commande met à jour la liste des paquets disponibles sous Ubuntu/Debian ?", listOf("sudo apt update", "sudo apt install", "sudo apt purge", "sudo ping"), 0, explanation = "apt update télécharge la liste fraîche des paquets depuis les dépôts.", topicTag = "Paquets"),
                    QuizQuestion("ql2_6", QuestionType.QCM, "Quelle commande recherche un mot à l'intérieur des fichiers d'un dossier ?", listOf("grep -rn \"mot\" .", "mkdir", "rmdir", "clear"), 0, explanation = "grep -rn recherche récursivement avec les numéros de ligne.", topicTag = "Bash"),
                    QuizQuestion("ql2_7", QuestionType.VRAI_FAUX, "Sur un répertoire Linux, le droit 'x' permet d'y entrer avec la commande cd.", listOf("Vrai", "Faux"), 0, explanation = "Vrai ! Sans le droit x sur un dossier, impossible de le traverser.", topicTag = "Permissions"),
                    QuizQuestion("ql2_8", QuestionType.QCM, "Pourquoi est-il dangereux d'exécuter 'chmod -R 777 /' ?", listOf("Cela donne tous les droits en écriture à tout le monde et casse la sécurité/sudo", "Cela éteint l'écran", "Cela supprime la RAM", "Cela installe Windows"), 0, explanation = "777 autorise n'importe quel processus ou utilisateur à modifier/exécuter n'importe quel fichier critique.", topicTag = "Sécurité"),
                    QuizQuestion("ql2_9", QuestionType.QCM, "Quelle commande ajoute l'utilisateur 'paul' au groupe 'sudo' sans retirer ses autres groupes ?", listOf("sudo usermod -aG sudo paul", "sudo usermod -G paul", "sudo deluser paul", "sudo passwd"), 0, explanation = "L'option -aG (append Group) conserve les groupes existants.", topicTag = "Utilisateurs"),
                    QuizQuestion("ql2_10", QuestionType.QCM, "Que fait 'pwd' dans le terminal ?", listOf("Change le mot de passe", "Affiche le chemin absolu du répertoire courant", "Éteint le PC", "Copie un fichier"), 1, explanation = "pwd = Print Working Directory.", topicTag = "Bash")
                )
            )
        ),
        AcademyCourse(
            id = "os_linux_avance",
            title = "Linux 3 : Administration Système, systemd, Bash Scripting & Réseau",
            department = Department.OS,
            level = CourseLevel.AVANCE,
            subjectCategory = "Systèmes Linux",
            durationMinutes = 60,
            summary = "Gestion des services systemd/journalctl, surveillance processus/ressources, scripts Bash automatisés, réseau (ip, ss) et sauvegardes rsync/cron.",
            introduction = "Ce module avancé transforme l'utilisateur Linux en administrateur système capable de maintenir des serveurs en production : pilotage des démons systemd, lecture des journaux journalctl, automatisation par scripts Bash et tâches planifiées cron, et diagnostic réseau bas niveau.",
            objectives = listOf(
                "Contrôler les services et analyser leurs logs avec systemctl et journalctl.",
                "Surveiller CPU, RAM, espace disque et processus (htop, df -h, du -sh, kill).",
                "Écrire un script Bash robuste avec variables, conditions, boucles et codes de retour.",
                "Diagnostiquer les ports ouverts (ss -tulnp) et automatiser une sauvegarde rsync avec cron."
            ),
            prerequisites = listOf("Avoir acquis les bases Bash, utilisateurs, chmod/chown et paquets APT."),
            diagramType = CourseDiagramType.LINUX_FHS_PERMS,
            diagramCaption = "Cycle d'administration serveur Linux : systemd (services) -> journalctl (logs) -> cron + Bash + rsync (automatisation).",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Services systemd, Processus et Logs",
                    overview = "Maintenir les services critiques disponibles et diagnostiquer toute panne serveur.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 systemctl et journalctl",
                            beginnerExplanation = "Un service (comme un serveur web Nginx ou SSH) tourne en tâche de fond. systemctl permet de le démarrer, l'arrêter ou le faire lancer automatiquement au démarrage du PC.",
                            proDeepDive = "Distinguez 'systemctl start' (immédiat) de 'systemctl enable' (démarrage au boot) ou combinez avec '--now'. En cas d'erreur, 'journalctl -u nginx -n 50 --no-pager' ou 'journalctl -xe' affiche les logs exacts du noyau et du démon.",
                            commandOrCode = "sudo systemctl enable --now ssh\nsudo systemctl status nginx\nsudo journalctl -u ssh -n 30"
                        ),
                        CourseSubChapter(
                            title = "1.2 Processus, Disques et Réseau (ss / ip)",
                            beginnerExplanation = "df -h montre la place restante sur vos disques, et ps / top montrent quels programmes tournent.",
                            proDeepDive = "Remplacez les vieux netstat/ifconfig par iproute2 : 'ip a' (adresses), 'ip r' (routes), 'ss -tulnp' (sockets TCP/UDP en écoute et PID associés). Pour libérer un processus bloqué : SIGTERM (kill PID) d'abord, puis SIGKILL (kill -9 PID) en dernier recours.",
                            commandOrCode = "df -h\ndu -sh /var/log/*\nip a && ip r\nss -tulnp"
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Scripting Bash & Sauvegardes automatisées (rsync + cron)",
                    overview = "Automatiser la maintenance pour zéro oubli humain.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Écrire un script Bash professionnel",
                            beginnerExplanation = "Un script Bash commence toujours par '#!/bin/bash' et regroupe une suite de commandes qu'on exécute en un seul clic ou à heure fixe.",
                            proDeepDive = "Utilisez 'set -euo pipefail' en début de script d'administration pour stopper en cas d'erreur, testez avec '[ -d \"\$SRC\" ]', et utilisez 'rsync -avz --delete' pour des sauvegardes incrémentales rapides planifiées via crontab -e.",
                            commandOrCode = "#!/bin/bash\nset -e\nSRC=\"/srv/data\"\nDST=\"/backup/data\"\nif [ -d \"\$SRC\" ]; then\n  rsync -av \"\$SRC/\" \"\$DST/\"\nfi"
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("Ubuntu Server / Debian / Mint", "Éditeur nano ou vim", "Paquets rsync et cron"),
            procedures = listOf(
                CourseProcedure(1, "Auditer les ports ouverts et services", "Vérifier quels démons écoutent sur le réseau.", "sudo ss -tulnp"),
                CourseProcedure(2, "Contrôler l'espace disque", "Vérifier qu'aucune partition (surtout / et /var) n'approche de 100%.", "df -h"),
                CourseProcedure(3, "Créer un script de sauvegarde Bash", "Écrire backup.sh avec #!/bin/bash et rsync, puis chmod +x backup.sh."),
                CourseProcedure(4, "Planifier dans crontab", "Ouvrir crontab -e et programmer l'exécution tous les jours à 02h00 : 0 2 * * * /usr/local/bin/backup.sh.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Service configuré mais qui ne démarre plus après reboot", "Le service fonctionnait après 'systemctl start', puis est éteint après redémarrage.", "Oubli d'activer le démarrage automatique.", "Exécuter 'sudo systemctl enable <service>'.")
            ),
            courseSummary = "L'administration Linux avancée s'appuie sur systemd/journalctl pour les services, ip/ss pour le réseau, df/du pour le stockage, et la combinaison Bash + rsync + cron pour l'automatisation.",
            courseGlossary = listOf(
                GlossaryTerm("systemd", "Linux", "Gestionnaire de démarrage et de services principal des distributions Linux modernes."),
                GlossaryTerm("cron", "Automatisation", "Planificateur exécutant des tâches/scripts à intervalles ou horaires réguliers."),
                GlossaryTerm("rsync", "Sauvegarde", "Outil rapide de synchronisation différentielle ne copiant que les blocs modifiés.")
            ),
            practicalExercise = PracticalExercise(
                title = "Script de surveillance disque + sauvegarde automatique",
                scenario = "Sur un serveur Ubuntu, vous devez vérifier si le service ssh est actif et activé au démarrage, lister les ports TCP en écoute et écrire un script Bash qui sauvegarde /etc vers /var/backups/etc_bak si /etc existe.",
                tasks = listOf(
                    "1. Quelles commandes systemctl et ss exécuter ?",
                    "2. Rédiger le script Bash complet avec test d'existence du dossier /etc.",
                    "3. Quelle ligne crontab exécute ce script chaque dimanche à 03h30 ?"
                ),
                detailedSolution = "1. systemctl status ssh && systemctl is-enabled ssh ; ss -tulnp\n2.\n#!/bin/bash\nif [ -d \"/etc\" ]; then\n  rsync -a /etc/ /var/backups/etc_bak/\n  echo \"Sauvegarde OK\"\nfi\n3. 30 3 * * 0 /usr/local/bin/backup_etc.sh"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_lin_3",
                title = "Quiz Évaluation — Linux Avancé, systemd & Scripting",
                department = Department.OS,
                level = CourseLevel.AVANCE,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("ql3_1", QuestionType.QCM, "Quelle commande active un service immédiatement ET au démarrage du serveur ?", listOf("systemctl enable --now nginx", "systemctl stop nginx", "service list", "apt upgrade"), 0, explanation = "enable --now active le démarrage au boot et lance le service tout de suite.", topicTag = "systemd"),
                    QuizQuestion("ql3_2", QuestionType.QCM, "Quel outil lit les journaux détaillés d'un service systemd ?", listOf("journalctl -u <service>", "df -h", "fdisk -l", "lsusb"), 0, explanation = "journalctl interroge le journal binaire systemd.", topicTag = "Logs"),
                    QuizQuestion("ql3_3", QuestionType.QCM, "Quelle commande moderne liste les ports TCP/UDP en écoute avec le nom du processus ?", listOf("ss -tulnp", "pwd", "touch", "mkdir"), 0, explanation = "ss (Socket Statistics) remplace netstat avec plus de rapidité.", topicTag = "Réseau"),
                    QuizQuestion("ql3_4", QuestionType.QCM, "Quelle première ligne (shebang) doit débuter un script Bash ?", listOf("#!/bin/bash", "//start-bash", "<?php", "<html>"), 0, explanation = "#!/bin/bash indique au noyau quel interpréteur exécute le script.", topicTag = "Bash"),
                    QuizQuestion("ql3_5", QuestionType.QCM, "Que vérifie 'df -h' ?", listOf("L'espace libre et occupé des systèmes de fichiers montés", "La température CPU", "Le mot de passe root", "Les paquets Python"), 0, explanation = "df -h (disk free human-readable) affiche l'occupation des partitions.", topicTag = "Disques"),
                    QuizQuestion("ql3_6", QuestionType.QCM, "Quel signal envoie 'kill <PID>' par défaut pour demander un arrêt propre ?", listOf("SIGTERM (15)", "SIGKILL (9)", "SIGSTOP", "SIGUSR1"), 0, explanation = "SIGTERM laisse le temps au programme de fermer ses fichiers proprement.", topicTag = "Processus"),
                    QuizQuestion("ql3_7", QuestionType.QCM, "Quelle commande édite la table des tâches planifiées cron de l'utilisateur ?", listOf("crontab -e", "cron --edit", "apt cron", "nano /bin/cron"), 0, explanation = "crontab -e ouvre en sécurité le fichier cron utilisateur.", topicTag = "Automatisation"),
                    QuizQuestion("ql3_8", QuestionType.VRAI_FAUX, "rsync ne transfère que les fichiers ou blocs modifiés, ce qui économise bande passante et temps.", listOf("Vrai", "Faux"), 0, explanation = "Vrai, c'est l'algorithme delta-transfer de rsync.", topicTag = "Sauvegarde"),
                    QuizQuestion("ql3_9", QuestionType.QCM, "Quelle commande moderne affiche toutes les adresses IP des interfaces réseau sous Linux ?", listOf("ip a", "ls -ip", "net show", "cat /ip"), 0, explanation = "ip a (ip addr) appartient à la suite moderne iproute2.", topicTag = "Réseau"),
                    QuizQuestion("ql3_10", QuestionType.QCM, "Dans cron, que signifie '0 2 * * *' ?", listOf("Chaque jour à 02h00", "Toutes les 2 secondes", "Le 2 février uniquement", "À 20h00"), 0, explanation = "minute=0, heure=2, tous les jours/mois/jours de semaine.", topicTag = "cron")
                )
            )
        )
    )
    }
}
