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

object CyberCurriculum {
    val courses: List<AcademyCourse> by lazy {
        listOf(
        AcademyCourse(
            id = "cyber_fundamentals",
            title = "Cybersécurité 1 : Hygiène numérique, Triade CIA, Phishing & MFA",
            department = Department.CYBERSECURITE,
            level = CourseLevel.DEBUTANT,
            subjectCategory = "Cybersécurité",
            durationMinutes = 40,
            summary = "Fondamentaux de la sécurité : triade CIA, gestion des mots de passe, authentification MFA, détection du phishing et protection anti-ransomware.",
            introduction = "La majorité des incidents informatiques exploitent une faille humaine ou un mot de passe faible avant même une faille logicielle. Ce cours d'introduction pose les fondations essentielles de la cybersécurité défensive pour protéger comptes personnels, postes scolaires et entreprises.",
            objectives = listOf(
                "Expliquer les 3 piliers CIA (Confidentialité, Intégrité, Disponibilité).",
                "Créer et gérer des phrases de passe robustes avec MFA (Authentification Multifacteur).",
                "Identifier un e-mail ou lien de Phishing / ingénierie sociale.",
                "Mettre en place une défense anti-ransomware par sauvegardes déconnectées."
            ),
            prerequisites = listOf("Connaissances usuelles de navigation Web et messagerie."),
            diagramType = CourseDiagramType.CYBER_CIA_DEFENSE,
            diagramCaption = "Défense en profondeur : chaque couche (Sauvegarde, Identité MFA, Réseau, Système) limite l'impact d'une compromission.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Triade CIA et Hygiène des identités",
                    overview = "Les principes cardinaux de la sécurité de l'information.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Confidentialité, Intégrité, Disponibilité et MFA",
                            beginnerExplanation = "La sécurité protège le secret des données (Confidentialité), garantit qu'elles n'ont pas été falsifiées (Intégrité) et qu'elles restent accessibles quand on en a besoin (Disponibilité).",
                            proDeepDive = "Ne réutilisez jamais un mot de passe entre services. Utilisez un gestionnaire de mots de passe (Bitwarden, KeePassXC) avec phrases de passe ≥ 14 caractères aléatoires et activez la MFA (TOTP par application ou clé FIDO2 plutôt que SMS vulnérable au SIM-swapping)."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Phishing, Ingénierie sociale & Ransomwares",
                    overview = "Reconnaître les pièges courants avant de cliquer.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Anatomie d'un Phishing et Règle 3-2-1",
                            beginnerExplanation = "Un faux message imite souvent votre banque ou un support technique avec un ton urgent ('Compte suspendu dans 24h !'). Vérifiez toujours la vraie adresse de l'expéditeur et survolez le lien sans cliquer.",
                            proDeepDive = "Contrôlez les typosquatting (ex. paypa1.com au lieu de paypal.com), pièces jointes à double extension (.pdf.exe) ou macros Office. Contre les ransomwares, aucune solution n'est plus efficace qu'une sauvegarde hors-ligne (air-gapped) testée régulièrement."
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("Gestionnaire de mots de passe (KeePassXC / Bitwarden)", "Application MFA (TOTP)", "Support de sauvegarde hors-ligne"),
            procedures = listOf(
                CourseProcedure(1, "Auditer ses mots de passe", "Remplacer tout mot de passe court ou réutilisé par un secret unique ≥ 14 caractères."),
                CourseProcedure(2, "Activer la MFA", "Activer la validation 2 facteurs sur messagerie principale, cloud et GitHub/Google."),
                CourseProcedure(3, "Inspecter un e-mail suspect", "Vérifier domaine réel, urgence artificielle et URL de destination avant toute action."),
                CourseProcedure(4, "Activer mises à jour & sauvegardes", "Activer les correctifs automatiques OS/navigateur et sauvegarder hors-ligne.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Utiliser le même mot de passe sur tous les sites", "Le piratage d'un petit forum entraîne le vol du compte e-mail et bancaire.", "Attaque par Credential Stuffing automatisée.", "Un mot de passe unique par service stocké dans un coffre chiffré + MFA.")
            ),
            courseSummary = "La cybersécurité commence par la triade CIA, des mots de passe uniques longs, la MFA, la vigilance face au phishing et la sauvegarde hors-ligne 3-2-1.",
            courseGlossary = listOf(
                GlossaryTerm("MFA", "Identité", "Multi-Factor Authentication : combinaison d'au moins deux preuves (mot de passe + code/clé)."),
                GlossaryTerm("Phishing", "Menace", "Hameçonnage visant à tromper la victime pour voler identifiants ou installer un malware."),
                GlossaryTerm("Ransomware", "Malware", "Logiciel rançonneur chiffrant les fichiers et exigeant une rançon.")
            ),
            practicalExercise = PracticalExercise(
                title = "Analyse d'un e-mail suspect reçu par l'administration",
                scenario = "Vous recevez un e-mail : De 'support@micros0ft-securite-alerte.xyz' — Objet : 'URGENT : Votre compte sera supprimé dans 2 heures, cliquez ici pour vérifier votre mot de passe'.",
                tasks = listOf(
                    "1. Relever les 3 indices manifestes de Phishing.",
                    "2. Quelle action immédiate effectuer et que ne surtout pas faire ?",
                    "3. Quelle protection aurait limité les dégâts même si l'utilisateur avait saisi son mot de passe ?"
                ),
                detailedSolution = "1. Typosquatting dans le domaine ('micros0ft' avec un zéro + '.xyz'), sentiment d'urgence artificielle ('2 heures'), demande directe de vérification du mot de passe.\n2. Ne pas cliquer ni ouvrir de pièce jointe ; signaler/supprimer l'e-mail. Se connecter manuellement au portail officiel via un favori pour vérifier l'état réel du compte.\n3. La MFA (surtout clé matérielle FIDO2 / TOTP) bloque l'attaquant même s'il obtient le mot de passe."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_cyber_1",
                title = "Quiz Évaluation — Cybersécurité Fondamentale & Hygiène",
                department = Department.CYBERSECURITE,
                level = CourseLevel.DEBUTANT,
                timeLimitMinutes = 10,
                questions = listOf(
                    QuizQuestion("qc1_1", QuestionType.QCM, "Que signifient les initiales de la triade CIA en cybersécurité ?", listOf("Confidentialité, Intégrité, Disponibilité", "Code, Internet, Antivirus", "Clavier, Imprimante, Alimentation", "Cloud, IP, Accès"), 0, explanation = "CIA = Confidentiality, Integrity, Availability.", topicTag = "CIA"),
                    QuizQuestion("qc1_2", QuestionType.QCM, "Quelle est la meilleure pratique pour vos mots de passe ?", listOf("Un mot de passe court facile partout", "Un mot de passe long et unique par service + gestionnaire + MFA", "Sa date de naissance", "L'écrire sur un post-it sur l'écran"), 1, explanation = "L'unicité et la longueur (>14 caractères) couplées à la MFA bloquent les compromissions.", topicTag = "Mots de passe"),
                    QuizQuestion("qc1_3", QuestionType.QCM, "Qu'est-ce que le typosquatting dans un e-mail de phishing ?", listOf("Imiter un domaine officiel avec une légère faute (ex. g00gle.com)", "Écrire très vite", "Chiffrer un fichier", "Mettre à jour Windows"), 0, explanation = "Les attaquants achètent des domaines visuellement proches des marques connues.", topicTag = "Phishing"),
                    QuizQuestion("qc1_4", QuestionType.QCM, "Quelle sauvegarde protège le mieux contre un Ransomware ?", listOf("Un dossier sur le même disque C:", "Une sauvegarde hors-ligne (disque débranché après copie)", "La corbeille Windows", "Aucun besoin si on a un antivirus"), 1, explanation = "Un ransomware ne peut pas chiffrer un support physiquement déconnecté.", topicTag = "Ransomware"),
                    QuizQuestion("qc1_5", QuestionType.VRAI_FAUX, "La MFA rend le piratage beaucoup plus difficile même si votre mot de passe fuite.", listOf("Vrai", "Faux"), 0, explanation = "Vrai, l'attaquant n'a pas le second facteur.", topicTag = "MFA"),
                    QuizQuestion("qc1_6", QuestionType.QCM, "Que vise principalement le pilier 'Intégrité' ?", listOf("Garantir que les données n'ont pas été altérées sans autorisation", "Cacher un fichier", "Augmenter le débit Wi-Fi", "Éteindre le serveur"), 0, explanation = "L'intégrité assure l'exactitude et la non-altération (ex. sommes SHA-256).", topicTag = "CIA"),
                    QuizQuestion("qc1_7", QuestionType.QCM, "Quelle extension cachée sur une pièce jointe 'facture.pdf.exe' est très dangereuse ?", listOf(".txt", ".exe", ".png", ".csv"), 1, explanation = ".exe est un programme exécutable Windows déguisé en PDF.", topicTag = "Malwares"),
                    QuizQuestion("qc1_8", QuestionType.QCM, "Que désigne le 'Credential Stuffing' ?", listOf("Tester automatiquement des couples email/mot de passe volés sur d'autres sites", "Compresser un dossier", "Créer un VLAN", "Installer Linux"), 0, explanation = "D'où l'importance vitale de ne jamais réutiliser un mot de passe.", topicTag = "Attaques"),
                    QuizQuestion("qc1_9", QuestionType.QCM, "Quel principe consiste à n'accorder à un utilisateur que les droits strictement nécessaires ?", listOf("Moindre privilège", "Accès total", "Open Bar", "Broadcast"), 0, explanation = "Le principe du moindre privilège réduit la surface d'attaque.", topicTag = "Principes"),
                    QuizQuestion("qc1_10", QuestionType.VRAI_FAUX, "Désactiver les mises à jour de sécurité augmente les performances sans risque.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! Les correctifs bouchent les failles exploitées activement.", topicTag = "Hygiène")
                )
            )
        ),
        AcademyCourse(
            id = "cyber_network_defense",
            title = "Cybersécurité 2 : Pare-feu UFW, Chiffrement TLS/SSH & Sécurité Wi-Fi",
            department = Department.CYBERSECURITE,
            level = CourseLevel.INTERMEDIAIRE,
            subjectCategory = "Cybersécurité",
            durationMinutes = 50,
            summary = "Configuration pare-feu Linux UFW et Windows Defender Firewall, cryptographie symétrique/asymétrique/hachage, SSH par clés et sécurité Wi-Fi WPA3.",
            introduction = "Comment sécuriser concrètement un poste et un réseau local ? Ce niveau intermédiaire aborde la configuration de pare-feux par liste blanche (Default Deny), le fonctionnement du chiffrement moderne (AES, RSA/ECDSA, SHA-256, HTTPS/TLS) et le durcissement Wi-Fi.",
            objectives = listOf(
                "Configurer un pare-feu UFW en politique 'Default Deny Incoming'.",
                "Différencier chiffrement symétrique (AES), asymétrique (RSA/ECC) et hachage (SHA-256).",
                "Sécuriser l'accès SSH par paire de clés publique/privée.",
                "Choisir et configurer correctement le chiffrement Wi-Fi (WPA2-AES / WPA3 vs WEP obsolète)."
            ),
            prerequisites = listOf("Notions TCP/IP (ports, IP) et commandes terminal de base."),
            diagramType = CourseDiagramType.CYBER_CIA_DEFENSE,
            diagramCaption = "Contrôle d'accès réseau : Pare-feu filtrant + Chiffrement bout-en-bout TLS/SSH + Authentification par clés.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Pare-feu et Sécurité des échanges réseau",
                    overview = "Ne laisser entrer que les ports strictement nécessaires.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Politique Default Deny avec UFW et Sécurité Wi-Fi",
                            beginnerExplanation = "Un pare-feu est un vigile à l'entrée du PC : la meilleure règle consiste à tout bloquer par défaut en entrée, puis n'ouvrir que les portes nécessaires (comme SSH ou HTTPS).",
                            proDeepDive = "Sous Ubuntu/Debian, configurez UFW avec 'default deny incoming', ouvrez vos services légitimes, puis activez. En Wi-Fi, bannissez absolument WEP et WPA1/TKIP (cassables en quelques minutes) et désactivez WPS : imposez WPA2-PSK (AES/CCMP) ou WPA3-SAE avec mot de passe ≥ 16 caractères.",
                            commandOrCode = "sudo ufw default deny incoming\nsudo ufw default allow outgoing\nsudo ufw allow 22/tcp\nsudo ufw enable\nsudo ufw status verbose",
                            warning = "Si vous travaillez sur un serveur distant en SSH, autorisez le port SSH (ufw allow ssh) AVANT d'exécuter 'ufw enable', sinon vous vous couperez l'accès !"
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Cryptographie appliquée (AES, RSA, SHA-256, SSH)",
                    overview = "Savoir quel algorithme protège quoi.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Chiffrement vs Hachage et Clés SSH",
                            beginnerExplanation = "Le chiffrement verrouille un message avec une clé pour pouvoir le relire plus tard. Le hachage crée une empreinte numérique irréversible (comme une empreinte digitale) pour vérifier qu'un fichier n'a pas été modifié.",
                            proDeepDive = "Symétrique (AES-256) : rapide, même clé pour chiffrer/déchiffrer (disques BitLocker/LUKS, flux TLS). Asymétrique (RSA, Ed25519) : clé publique pour chiffrer/vérifier signature, clé privée secrète pour déchiffrer/signer (échange TLS, clés SSH). Hachage (SHA-256, Argon2/bcrypt pour mots de passe) : sens unique.",
                            commandOrCode = "ssh-keygen -t ed25519 -C \"admin@jia\"\nsha256sum ubuntu-24.04.iso"
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("Terminal Linux avec UFW et OpenSSH", "Routeur / Point d'accès Wi-Fi pour test labo"),
            procedures = listOf(
                CourseProcedure(1, "Configurer UFW prudemment", "Autoriser SSH si nécessaire, appliquer default deny incoming puis activer UFW."),
                CourseProcedure(2, "Générer une paire de clés SSH Ed25519", "Exécuter ssh-keygen -t ed25519 et protéger la clé privée avec une passphrase."),
                CourseProcedure(3, "Vérifier l'empreinte SHA-256 d'une ISO", "Comparer sha256sum avec la somme officielle avant toute installation OS."),
                CourseProcedure(4, "Durcir le Point d'Accès Wi-Fi", "Passer en WPA2-AES ou WPA3, désactiver WPS et changer le mot de passe admin du routeur.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("S'enfermer hors de son serveur Linux après 'ufw enable'", "Connexion SSH figée immédiatement après l'activation.", "Oubli d'autoriser le port 22/tcp avant d'activer UFW.", "Se connecter via la console locale/physique (ou KVM cloud) et lancer 'sudo ufw allow ssh'.")
            ),
            courseSummary = "Une défense réseau efficace repose sur un pare-feu en politique Default Deny, le bannissement des protocoles en clair/obsolètes (Telnet, WEP, WPS), le contrôle SHA-256 et l'authentification SSH par clés Ed25519.",
            courseGlossary = listOf(
                GlossaryTerm("UFW", "Pare-feu", "Uncomplicated Firewall : interface simple administrant netfilter/iptables sous Linux."),
                GlossaryTerm("SHA-256", "Cryptographie", "Fonction de hachage cryptographique à sens unique vérifiant l'intégrité des fichiers."),
                GlossaryTerm("WPA3", "Wi-Fi", "Norme moderne de sécurité sans fil remplaçant WPA2 grâce au protocole SAE.")
            ),
            practicalExercise = PracticalExercise(
                title = "Sécurisation pare-feu et accès SSH d'un serveur Linux",
                scenario = "Vous déployez un petit serveur web (port 443 HTTPS et 80 HTTP) administré en SSH (port 22) sur Ubuntu. Aucun autre port entrant ne doit être accessible.",
                tasks = listOf(
                    "1. Écrire les 5 commandes UFW dans le bon ordre pour ne pas perdre la main SSH.",
                    "2. Quelle commande vérifie qu'un fichier téléchargé n'a pas été corrompu ni modifié ?",
                    "3. Quel protocole Wi-Fi choisir entre WEP, WPA-TKIP et WPA3-AES ?"
                ),
                detailedSolution = "1.\nsudo ufw default deny incoming\nsudo ufw default allow outgoing\nsudo ufw allow 22/tcp\nsudo ufw allow 80/tcp\nsudo ufw allow 443/tcp\nsudo ufw enable\n2. sha256sum <fichier> (comparé au hash officiel publié).\n3. WPA3-AES (ou WPA2-AES minimum ; WEP et TKIP sont cassés)."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_cyber_2",
                title = "Quiz Évaluation — Pare-feu, Cryptographie & Sécurité Wi-Fi",
                department = Department.CYBERSECURITE,
                level = CourseLevel.INTERMEDIAIRE,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("qc2_1", QuestionType.QCM, "Que signifie la politique pare-feu 'Default Deny Incoming' ?", listOf("Bloquer tout trafic entrant non explicitement autorisé", "Autoriser tous les ports par défaut", "Couper Internet en sortie", "Supprimer SSH"), 0, explanation = "C'est l'approche liste blanche la plus sûre.", topicTag = "Pare-feu"),
                    QuizQuestion("qc2_2", QuestionType.QCM, "Quel port faut-il impérativement autoriser AVANT d'activer UFW sur un serveur distant ?", listOf("Port 22 (SSH)", "Port 23 (Telnet)", "Port 21 (FTP)", "Port 3306 (MySQL)"), 0, explanation = "Sinon votre session SSH d'administration est coupée dès l'activation.", topicTag = "UFW"),
                    QuizQuestion("qc2_3", QuestionType.QCM, "À quoi sert une somme de hachage SHA-256 ?", listOf("Compresser un dossier", "Vérifier l'intégrité d'un fichier de façon irréversible", "Accélérer le CPU", "Attribuer une IP"), 1, explanation = "La moindre modification d'un octet change totalement le hash SHA-256.", topicTag = "Cryptographie"),
                    QuizQuestion("qc2_4", QuestionType.QCM, "Lequel de ces protocoles est un chiffrement symétrique rapide utilisé pour les disques et TLS ?", listOf("AES", "SHA-256", "WEP", "ARP"), 0, explanation = "AES est la norme mondiale de chiffrement symétrique.", topicTag = "Cryptographie"),
                    QuizQuestion("qc2_5", QuestionType.QCM, "Quel chiffrement Wi-Fi est totalement obsolète et vulnérable en quelques minutes ?", listOf("WPA3", "WPA2-AES", "WEP", "802.1X"), 2, explanation = "WEP est cassé depuis plus de 20 ans et ne doit plus jamais être utilisé.", topicTag = "Wi-Fi"),
                    QuizQuestion("qc2_6", QuestionType.VRAI_FAUX, "Une clé privée SSH doit rester strictement secrète sur votre machine et ne jamais être partagée.", listOf("Vrai", "Faux"), 0, explanation = "Vrai ! Seule la clé publique (.pub) est copiée sur les serveurs distants.", topicTag = "SSH"),
                    QuizQuestion("qc2_7", QuestionType.QCM, "Pourquoi désactiver WPS (Wi-Fi Protected Setup) sur un routeur ?", listOf("Son code PIN à 8 chiffres est vulnérable aux attaques par force brute", "Il éteint la LED Wi-Fi", "Il bloque HTTPS", "Il réduit la RAM"), 0, explanation = "WPS PIN a une faille structurelle permettant de retrouver la clé Wi-Fi rapidement.", topicTag = "Wi-Fi"),
                    QuizQuestion("qc2_8", QuestionType.QCM, "Quel protocole sécurise la navigation web (cadenas) entre navigateur et serveur ?", listOf("HTTP en clair", "TLS / HTTPS", "Telnet", "ICMP"), 1, explanation = "TLS chiffre et authentifie les échanges HTTP (HTTPS).", topicTag = "Réseau"),
                    QuizQuestion("qc2_9", QuestionType.QCM, "Quel algorithme moderne est recommandé pour générer une paire de clés SSH ?", listOf("Ed25519", "MD5", "DES", "ROT13"), 0, explanation = "Ed25519 est court, rapide et très résistant cryptographiquement.", topicTag = "SSH"),
                    QuizQuestion("qc2_10", QuestionType.VRAI_FAUX, "Le hachage SHA-256 permet de retrouver le fichier original à partir de son empreinte.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! Le hachage est une fonction à sens unique non réversible.", topicTag = "Cryptographie")
                )
            )
        ),
        AcademyCourse(
            id = "cyber_authorized_labs",
            title = "Cybersécurité 3 (Avancé) : Durcissement Linux, Analyse Logs & Audit autorisé",
            department = Department.CYBERSECURITE,
            level = CourseLevel.AVANCE,
            subjectCategory = "Cybersécurité",
            durationMinutes = 55,
            summary = "Cadre légal et éthique, durcissement SSH/système, détection d'intrusions dans /var/log/auth.log, Fail2Ban, Lynis et méthodologie d'audit en laboratoire isolé.",
            introduction = "La cybersécurité avancée demande une maîtrise rigoureuse de la détection, du durcissement (Hardening) et du cadre légal. Ce cours montre comment analyser les traces d'attaques dans les logs Linux, déployer Fail2Ban, auditer la surface d'exposition locale avec Lynis/Nmap et conduire des tests strictement autorisés en labo isolé.",
            objectives = listOf(
                "Respecter le cadre légal strict de tout audit informatique (autorisation écrite ou labo local isolé).",
                "Durcir la configuration d'un serveur SSH (PermitRootLogin no, PasswordAuthentication no).",
                "Analyser /var/log/auth.log et protéger contre le brute-force avec Fail2Ban.",
                "Conduire un audit défensif local avec ss, lynis et nmap sur réseau de laboratoire."
            ),
            prerequisites = listOf("Maîtriser Linux (systemd, logs, permissions) et réseaux TCP/IP."),
            diagramType = CourseDiagramType.CYBER_CIA_DEFENSE,
            diagramCaption = "Boucle d'audit défensif : Cartographier les ports (ss/nmap) -> Durcir (SSH/UFW/Lynis) -> Surveiller (auth.log/Fail2Ban).",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Cadre légal & Durcissement (Hardening) Linux",
                    overview = "Réduire au maximum les portes d'entrée d'un serveur.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Éthique, Légalité et Hardening SSH",
                            beginnerExplanation = "Scanner ou tenter d'entrer sur un ordinateur ou un site qui ne vous appartient pas sans autorisation écrite est un délit puni par la loi. Tous les tests doivent se faire sur VOS machines virtuelles de labo.",
                            proDeepDive = "Dans /etc/ssh/sshd_config : passez 'PermitRootLogin no' et 'PasswordAuthentication no' (après avoir testé votre clé SSH !). Vérifiez la syntaxe avec 'sudo sshd -t' avant de recharger sshd. Utilisez Lynis ('sudo lynis audit system') pour obtenir un score de durcissement et corriger chaque faiblesse.",
                            commandOrCode = "sudo sshd -t\nsudo ss -tulnp\nsudo lynis audit system",
                            warning = "Toute action hors périmètre autorisé (même par curiosité) est illégale."
                        ),
                        CourseSubChapter(
                            title = "1.2 Détection d'attaques dans les logs et Fail2Ban",
                            beginnerExplanation = "Les pirates automatisent des robots qui essaient des milliers de mots de passe sur SSH. En lisant les journaux du système, on les repère immédiatement et Fail2Ban bloque leur adresse IP.",
                            proDeepDive = "Analysez 'grep \"Failed password\" /var/log/auth.log' pour repérer les IP attaquantes. Fail2Ban surveille ces motifs et ajoute dynamiquement des règles de blocage temporaires dans le pare-feu après N échecs.",
                            commandOrCode = "sudo grep \"Failed password\" /var/log/auth.log | tail -n 20\nsudo fail2ban-client status sshd"
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("VM isolée (VirtualBox/VMware Host-Only)", "OpenSSH, Fail2Ban, Lynis, Nmap (labo autorisé)"),
            procedures = listOf(
                CourseProcedure(1, "Vérifier l'autorisation ou l'isolement labo", "S'assurer d'opérer uniquement sur un réseau privé de laboratoire isolé."),
                CourseProcedure(2, "Cartographier les ports locaux", "Identifier les services exposés inutilement.", "sudo ss -tulnp"),
                CourseProcedure(3, "Durcir SSH et tester sshd -t", "Désactiver PermitRootLogin, tester avec sshd -t puis recharger."),
                CourseProcedure(4, "Activer Fail2Ban & auditer avec Lynis", "Vérifier la prison sshd active et exécuter un audit Lynis.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Désactiver PasswordAuthentication avant de tester sa clé SSH", "L'administrateur ne peut plus du tout se connecter au serveur.", "La clé publique n'était pas correctement copiée dans ~/.ssh/authorized_keys.", "Toujours ouvrir une seconde session avec clé SSH et vérifier qu'elle fonctionne AVANT de couper l'auth par mot de passe.")
            ),
            courseSummary = "La cybersécurité professionnelle allie éthique stricte, réduction de surface d'attaque (ports, SSH sans root), surveillance des logs d'authentification et défense active par Fail2Ban et audits réguliers.",
            courseGlossary = listOf(
                GlossaryTerm("Hardening", "Sécurité", "Durcissement : ensemble des actions réduisant la surface d'attaque d'un système."),
                GlossaryTerm("Fail2Ban", "Défense", "Service bannissant automatiquement par pare-feu les IP multipliant les échecs de connexion."),
                GlossaryTerm("Surface d'attaque", "Audit", "Ensemble des ports, services, API et points d'entrée exposés par un système.")
            ),
            practicalExercise = PracticalExercise(
                title = "Audit défensif d'un serveur Linux exposé",
                scenario = "Un administrateur constate dans /var/log/auth.log des centaines de lignes 'Failed password for root from 203.0.113.45'. La commande ss -tulnp montre les ports 22, 23 (Telnet) et 80 ouverts.",
                tasks = listOf(
                    "1. Quel service critique non chiffré doit être arrêté et supprimé immédiatement ?",
                    "2. Quelles deux directives modifier dans /etc/ssh/sshd_config pour bloquer les connexions root par mot de passe ?",
                    "3. Quel outil ajouter pour bannir automatiquement les IP comme 203.0.113.45 après 5 échecs ?"
                ),
                detailedSolution = "1. Le service Telnet (port 23) transmet tout en clair et doit être désactivé/supprimé immédiatement.\n2. 'PermitRootLogin no' et 'PasswordAuthentication no' (après validation préalable de la connexion par clé SSH), suivis de 'sudo sshd -t && sudo systemctl reload ssh'.\n3. Installer et activer Fail2Ban (jail sshd) + pare-feu UFW."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_cyber_3",
                title = "Quiz Évaluation — Cybersécurité Avancée, Hardening & Audit",
                department = Department.CYBERSECURITE,
                level = CourseLevel.AVANCE,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("qc3_1", QuestionType.QCM, "Quelle condition est obligatoire avant d'effectuer un scan ou test d'intrusion ?", listOf("Avoir l'autorisation écrite explicite ou travailler en labo isolé personnel", "Utiliser un VPN public", "Scanner de nuit", "Avoir Kali Linux"), 0, explanation = "Sans autorisation écrite, tout test sur un système tiers est illégal.", topicTag = "Éthique & Loi"),
                    QuizQuestion("qc3_2", QuestionType.QCM, "Dans /etc/ssh/sshd_config, quelle directive interdit la connexion directe du compte root en SSH ?", listOf("PermitRootLogin no", "AllowRoot yes", "DisableUser all", "Port 80"), 0, explanation = "On se connecte avec un compte utilisateur normal + clé SSH puis sudo si besoin.", topicTag = "Hardening"),
                    QuizQuestion("qc3_3", QuestionType.QCM, "Dans quel fichier Debian/Ubuntu sont enregistrées les tentatives de connexion SSH échouées ?", listOf("/var/log/auth.log", "/etc/passwd", "/home/errors.txt", "/tmp/ssh"), 0, explanation = "/var/log/auth.log journalise authentifications, sudo et échecs SSH.", topicTag = "Logs"),
                    QuizQuestion("qc3_4", QuestionType.QCM, "Quel outil bloque dynamiquement les IP effectuant du brute-force SSH ?", listOf("Fail2Ban", "Rufus", "gcc", "HTML5"), 0, explanation = "Fail2Ban lit les logs et ajoute des règles pare-feu de bannissement.", topicTag = "Défense"),
                    QuizQuestion("qc3_5", QuestionType.QCM, "Quelle commande vérifie la validité syntaxique de /etc/ssh/sshd_config avant redémarrage ?", listOf("sudo sshd -t", "sudo ssh --check-all", "ping localhost", "cat sshd"), 0, explanation = "sshd -t teste la configuration sans risquer de casser le démon SSH actif.", topicTag = "SSH"),
                    QuizQuestion("qc3_6", QuestionType.QCM, "Que fait 'ss -tulnp' lors d'un audit défensif local ?", listOf("Liste tous les ports TCP/UDP en écoute et les processus associés", "Formate le disque", "Télécharge un antivirus", "Lance une attaque"), 0, explanation = "Il révèle immédiatement tout service exposé non désiré.", topicTag = "Audit"),
                    QuizQuestion("qc3_7", QuestionType.QCM, "Quel est le rôle d'un outil comme Lynis ?", listOf("Éditer des photos", "Réaliser un audit de durcissement et sécurité d'un système Linux", "Compiler du C", "Créer des VLAN"), 1, explanation = "Lynis analyse la configuration système et propose des recommandations de durcissement.", topicTag = "Audit"),
                    QuizQuestion("qc3_8", QuestionType.VRAI_FAUX, "Tester son accès par clé SSH sur une nouvelle session avant de désactiver PasswordAuthentication évite de se bloquer dehors.", listOf("Vrai", "Faux"), 0, explanation = "Vrai ! C'est une règle d'or d'administration distante.", topicTag = "SSH"),
                    QuizQuestion("qc3_9", QuestionType.QCM, "Pourquoi remplacer Telnet (23) par SSH (22) ?", listOf("Telnet envoie identifiants et commandes en texte clair non chiffré", "Telnet est trop récent", "SSH ne fonctionne qu'en Wi-Fi", "Telnet bloque le GPU"), 0, explanation = "N'importe quel sniffer sur le réseau lit les mots de passe Telnet en clair.", topicTag = "Protocoles"),
                    QuizQuestion("qc3_10", QuestionType.QCM, "Qu'appelle-t-on la 'surface d'attaque' ?", listOf("L'ensemble des points d'entrée, ports et logiciels exposés par un système", "La taille de l'écran", "Le poids du serveur", "La vitesse du ventilateur"), 0, explanation = "Moins il y a de ports ouverts et services inutiles, plus la surface d'attaque est faible.", topicTag = "Concepts")
                )
            )
        )
    )
    }
}
