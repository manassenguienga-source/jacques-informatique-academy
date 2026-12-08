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

object NetworkCurriculum {
    val courses: List<AcademyCourse> by lazy {
        listOf(
        AcademyCourse(
            id = "net_osi_tcpip",
            title = "Réseaux Cisco 1 : LAN/WAN, Modèle OSI, TCP/IP & Équipements",
            department = Department.RESEAUX,
            level = CourseLevel.DEBUTANT,
            subjectCategory = "Réseaux Cisco",
            durationMinutes = 45,
            summary = "Topologies LAN/MAN/WAN, rôle précis du Switch, Routeur et Point d'Accès, encapsulation et comparaison OSI (7 couches) vs TCP/IP.",
            introduction = "Toute carrière en administration réseau ou certification Cisco CCNA commence par la maîtrise des modèles OSI et TCP/IP. Ce cours fondamental vous apprend à suivre le voyage complet d'une donnée depuis votre navigateur jusqu'au signal électrique sur un câble Ethernet ou une onde Wi-Fi.",
            objectives = listOf(
                "Distinguer LAN, MAN, WAN et le périmètre d'action d'un Switch, d'un Routeur et d'un Point d'Accès.",
                "Nommer les 7 couches OSI et leurs unités de données (PDU : Données, Segment, Paquet, Trame, Bits).",
                "Différencier TCP (fiable, orienté connexion 3-way handshake) et UDP (rapide, sans connexion).",
                "Connaître les ports TCP/UDP essentiels (HTTP 80, HTTPS 443, SSH 22, DNS 53, DHCP 67/68)."
            ),
            prerequisites = listOf("Utilisation basique d'un ordinateur et d'Internet."),
            diagramType = CourseDiagramType.OSI_ENCAPSULATION,
            diagramCaption = "Encapsulation descendante dans les modèles OSI / TCP-IP : chaque couche ajoute son en-tête avant transmission physique.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Équipements actifs et Portées réseau",
                    overview = "Switch (L2), Routeur (L3) et Wi-Fi AP.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 LAN, MAN, WAN, Switch vs Routeur",
                            beginnerExplanation = "Un LAN relie les ordinateurs d'une salle ou d'un bâtiment à l'aide d'un Switch (multiprise intelligente). Un Routeur sert de porte de sortie vers d'autres réseaux ou vers Internet (WAN).",
                            proDeepDive = "Un Switch de couche 2 apprend les adresses MAC sources dans sa table CAM et commute les trames uniquement vers le port destinataire (1 domaine de collision par port, mais tous dans le même domaine de broadcast par défaut). Un Routeur de couche 3 analyse l'adresse IP destination dans sa table de routage et bloque les broadcasts LAN."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Modèle OSI, TCP/IP et Encapsulation",
                    overview = "Comprendre comment les protocoles s'empilent proprement.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Les 7 couches OSI et le Handshake TCP",
                            beginnerExplanation = "Imaginez une lettre mise dans une enveloppe (IP), puis dans un carton (MAC), puis transportée par camion (Câble). Chaque couche OSI a un rôle précis.",
                            proDeepDive = "Couche 4 TCP établit la session via 3-way handshake (SYN -> SYN-ACK -> ACK), numérote les segments et réexpédie les pertes. UDP (DNS, VoIP, DHCP) envoie sans accusé de réception pour minimiser la latence. Couche 3 encapsule le paquet IP, Couche 2 ajoute l'en-tête Ethernet MAC + queue FCS (CRC-32).",
                            commandOrCode = "ping -c 4 192.168.1.1\ntraceroute 8.8.8.8\narp -a"
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("Cisco Packet Tracer (ou simulateur JIA)", "Terminal OS (ping, traceroute/tracert, arp -a)"),
            procedures = listOf(
                CourseProcedure(1, "Vérifier la couche 1-2 locale", "Observer les LED vertes/oranges sur le port RJ45 et consulter la table ARP.", "arp -a"),
                CourseProcedure(2, "Tester la couche 3 (IP)", "Pinger la passerelle par défaut puis une IP publique.", "ping 8.8.8.8"),
                CourseProcedure(3, "Tester la couche 7 (DNS)", "Résoudre un nom de domaine.", "nslookup google.com")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Confondre Switch et Routeur", "Croire qu'un simple Switch permet de partager une connexion Internet ADSL/Fibre sans box/routeur.", "Un Switch L2 ne réalise ni routage IP ni traduction NAT.", "Toujours placer un Routeur (ou passerelle NAT) entre le LAN et le WAN.")
            ),
            courseSummary = "Le Switch opère en Couche 2 (MAC), le Routeur en Couche 3 (IP). L'encapsulation suit Données -> Segment -> Paquet -> Trame -> Bits, avec TCP pour la fiabilité et UDP pour la vitesse.",
            courseGlossary = listOf(
                GlossaryTerm("MAC", "Couche 2", "Adresse physique unique sur 48 bits (ex. 00:1A:2B:3C:4D:5E) gravée sur la carte réseau."),
                GlossaryTerm("PDU", "Modèle OSI", "Protocol Data Unit : nom donné aux données à chaque couche (Segment, Paquet, Trame)."),
                GlossaryTerm("3-Way Handshake", "TCP", "Poignée de main SYN / SYN-ACK / ACK ouvrant une connexion TCP fiable.")
            ),
            practicalExercise = PracticalExercise(
                title = "Diagnostic OSI en escalier sur un poste sans Internet",
                scenario = "Un élève en salle H4 arrive à faire 'ping 192.168.10.1' (sa passerelle) et 'ping 8.8.8.8', mais son navigateur affiche 'DNS_PROBE_FINISHED_NXDOMAIN' sur tous les sites web.",
                tasks = listOf(
                    "1. Quelles couches OSI fonctionnent correctement à coup sûr ?",
                    "2. Quelle couche et quel protocole précis sont en panne ?",
                    "3. Quelle commande permet de vérifier et quelle configuration corriger ?"
                ),
                detailedSolution = "1. Les couches 1 (Physique), 2 (Liaison), 3 (Réseau IP) et 4 (ICMP/Transport) fonctionnent puisque 8.8.8.8 répond.\n2. La couche 7 (Application) et précisément le service DNS (port 53) est mal configuré ou injoignable.\n3. Lancer 'nslookup example.com' puis corriger l'adresse du serveur DNS sur la carte réseau ou le pool DHCP (ex. 8.8.8.8 / 1.1.1.1)."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_net_1",
                title = "Quiz Évaluation — Fondamentaux Réseaux OSI & TCP/IP",
                department = Department.RESEAUX,
                level = CourseLevel.DEBUTANT,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("qn1_1", QuestionType.QCM, "À quelle couche du modèle OSI travaille un Switch standard (adresses MAC) ?", listOf("Couche 1 Physique", "Couche 2 Liaison de données", "Couche 3 Réseau", "Couche 7 Application"), 1, explanation = "Un switch commutant sur les adresses MAC opère en Couche 2.", topicTag = "OSI"),
                    QuizQuestion("qn1_2", QuestionType.QCM, "Quel équipement interconnecte deux réseaux IP différents et segmente les domaines de broadcast ?", listOf("Hub", "Répéteur", "Routeur", "Câble croisé"), 2, explanation = "Le routeur opère en Couche 3 IP et ne propage pas les broadcasts L2.", topicTag = "Équipements"),
                    QuizQuestion("qn1_3", QuestionType.QCM, "Comment appelle-t-on le PDU de la couche 3 (Réseau) ?", listOf("Trame", "Segment", "Paquet", "Bit"), 2, explanation = "Couche 4 = Segment, Couche 3 = Paquet, Couche 2 = Trame.", topicTag = "Encapsulation"),
                    QuizQuestion("qn1_4", QuestionType.QCM, "Quelle séquence correspond au 3-way handshake TCP ?", listOf("SYN -> SYN-ACK -> ACK", "ACK -> FIN -> RST", "GET -> POST -> OK", "DISCOVER -> OFFER -> ACK"), 0, explanation = "TCP ouvre la session en 3 messages : SYN, SYN-ACK, ACK.", topicTag = "TCP/UDP"),
                    QuizQuestion("qn1_5", QuestionType.QCM, "Quel port utilise le protocole sécurisé HTTPS par défaut ?", listOf("22", "53", "80", "443"), 3, explanation = "HTTP = 80, HTTPS = 443, SSH = 22, DNS = 53.", topicTag = "Ports"),
                    QuizQuestion("qn1_6", QuestionType.QCM, "Quel protocole de transport privilégie la faible latence sans accusé de réception (VoIP, DNS) ?", listOf("TCP", "UDP", "FTP", "SMTP"), 1, explanation = "UDP est sans connexion et rapide.", topicTag = "TCP/UDP"),
                    QuizQuestion("qn1_7", QuestionType.QCM, "Sur combien de bits est codée une adresse MAC Ethernet ?", listOf("16 bits", "32 bits", "48 bits", "128 bits"), 2, explanation = "Une adresse MAC fait 48 bits (6 octets hexadécimaux).", topicTag = "Couche 2"),
                    QuizQuestion("qn1_8", QuestionType.QCM, "Quel port utilise SSH pour administrer à distance un routeur ou serveur Linux de manière chiffrée ?", listOf("21", "22", "23", "80"), 1, explanation = "SSH utilise TCP/22 (contrairement à Telnet en clair sur TCP/23).", topicTag = "Ports"),
                    QuizQuestion("qn1_9", QuestionType.VRAI_FAUX, "Un Point d'Accès Wi-Fi (AP) relie les clients sans fil au réseau filaire Ethernet.", listOf("Vrai", "Faux"), 0, explanation = "Vrai, l'AP fait pont entre 802.11 (Wi-Fi) et 802.3 (Ethernet).", topicTag = "Wi-Fi"),
                    QuizQuestion("qn1_10", QuestionType.QCM, "Quelle couche OSI assure le chiffrement et le formatage des données (ex. TLS, JPEG) ?", listOf("Physique", "Liaison", "Présentation (Couche 6)", "Transport"), 2, explanation = "La couche 6 Présentation gère encodage, compression et chiffrement.", topicTag = "OSI")
                )
            )
        ),
        AcademyCourse(
            id = "net_ipv4_subnet",
            title = "Réseaux Cisco 2 : IPv4, IPv6, Masques & Calcul CIDR / VLSM",
            department = Department.RESEAUX,
            level = CourseLevel.INTERMEDIAIRE,
            subjectCategory = "Réseaux Cisco",
            durationMinutes = 55,
            summary = "Adressage IPv4/IPv6, masques de sous-réseau, calcul rapide CIDR par la méthode du pas, plages privées RFC 1918 et découpage VLSM.",
            introduction = "Le calcul de sous-réseau IPv4 est redouté des étudiants jusqu'à ce qu'ils apprennent la méthode du 'pas' (256 - octet intéressant). Ce cours vous donne la méthode complète pour calculer instantanément adresse réseau, broadcast, passerelle et plages hôtes pour les examens H4/H5 et Cisco CCNA.",
            objectives = listOf(
                "Convertir entre notation décimale pointée (255.255.255.192) et préfixe CIDR (/26).",
                "Calculer adresse réseau, plage d'hôtes utiles et adresse de broadcast en moins de 30 secondes.",
                "Appliquer le découpage à taille variable (VLSM) pour économiser les adresses IP.",
                "Lire et raccourcir correctement une adresse IPv6 sur 128 bits."
            ),
            prerequisites = listOf("Connaître les bases du binaire (puissances de 2 : 1, 2, 4, 8, 16, 32, 64, 128) et les couches OSI."),
            diagramType = CourseDiagramType.RJ45_T568B,
            diagramCaption = "Support physique T568B transportant les paquets IPv4/IPv6 segmentés par masques CIDR.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "IPv4, Plages privées RFC 1918 et Méthode du Pas",
                    overview = "Calculer n'importe quel sous-réseau sans calculatrice complexe.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Règle d'or du découpage CIDR",
                            beginnerExplanation = "Une adresse IPv4 a 4 nombres de 0 à 255. Le masque indique quelle partie identifie le quartier (Réseau) et quelle partie identifie la maison (Hôte).",
                            proDeepDive = "Nombre d'hôtes utiles = 2^(32 - préfixe) - 2 (car on retire l'adresse réseau toute à 0 et l'adresse broadcast toute à 1). Pour un masque dans le 4e octet (ex. /26 = 255.255.255.192), le Pas = 256 - 192 = 64. Les sous-réseaux commencent donc à .0, .64, .128, .192.",
                            concreteExample = "Pour 192.168.10.75/26 : 75 est entre 64 et 128 -> Réseau = 192.168.10.64, Broadcast = 192.168.10.127, Hôtes = .65 à .126 (62 hôtes)."
                        ),
                        CourseSubChapter(
                            title = "1.2 VLSM et Introduction IPv6",
                            beginnerExplanation = "VLSM permet de créer des petits sous-réseaux pour 2 routeurs (/30) et des grands sous-réseaux pour 100 élèves (/25) sans gaspiller d'adresses. IPv6 utilise 128 bits pour ne jamais manquer d'adresses.",
                            proDeepDive = "En VLSM, classez toujours les besoins du PLUS GRAND au PLUS PETIT ! Ex. 100 hôtes -> /25 (126 utiles), 25 hôtes -> /27 (30 utiles), lien point-à-point routeur -> /30 (2 utiles). En IPv6, supprimez les zéros en tête de chaque bloc et remplacez une seule suite de blocs 0000 par '::'."
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("Calculateur de sous-réseaux JIA (onglet Laboratoire)", "Feuille de brouillon pour exercices CIDR/VLSM"),
            procedures = listOf(
                CourseProcedure(1, "Convertir le CIDR en masque décimal", "Identifier l'octet partiel et compter les bits à 1 (128, 192, 224, 240, 248, 252, 254, 255)."),
                CourseProcedure(2, "Calculer le Pas", "Pas = 256 - valeur de l'octet partiel du masque."),
                CourseProcedure(3, "Encadrer l'IP donnée", "Trouver les multiples du Pas entourant l'octet de l'IP cible."),
                CourseProcedure(4, "Déduire Plage & Broadcast", "Réseau = borne inférieure ; Broadcast = borne suivante - 1 ; Plage = entre les deux.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Attribuer l'adresse réseau ou de broadcast à un PC", "Le PC ou routeur refuse l'IP ('Bad mask /26 for address...').", "L'adresse se termine par le début ou la fin exacte du bloc CIDR.", "Toujours choisir une IP comprise strictement entre Réseau+1 et Broadcast-1.")
            ),
            courseSummary = "La méthode du Pas (256 - octet_masque) résout rapidement tout calcul IPv4 CIDR. En VLSM, on découpe toujours les plus grands besoins en premier, et /30 reste le standard des liens routeur-à-routeur.",
            courseGlossary = listOf(
                GlossaryTerm("CIDR", "Adressage", "Classless Inter-Domain Routing : notation /préfixe indiquant le nombre de bits réseau."),
                GlossaryTerm("VLSM", "Adressage", "Variable Length Subnet Mask : découpage sur mesure évitant le gaspillage d'IP."),
                GlossaryTerm("RFC 1918", "IPv4", "Norme définissant les plages IP privées non routables sur Internet (10/8, 172.16/12, 192.168/16).")
            ),
            practicalExercise = PracticalExercise(
                title = "Découpage VLSM pour un campus JIA de 3 départements",
                scenario = "Vous disposez du bloc 192.168.50.0/24. Vous devez créer : Salle A (50 PC), Salle B (20 PC) et un lien point-à-point entre deux routeurs (2 IP).",
                tasks = listOf(
                    "1. Quel préfixe CIDR attribuer à Salle A, Salle B et au lien routeur ?",
                    "2. Donner l'adresse réseau, la plage utile et le broadcast de Salle A.",
                    "3. Donner l'adresse réseau, la plage utile et le broadcast de Salle B (juste après Salle A)."
                ),
                detailedSolution = "1. Salle A (50 hôtes -> 2^6-2 = 62) : /26 (255.255.255.192). Salle B (20 hôtes -> 2^5-2 = 30) : /27 (255.255.255.224). Lien routeur (2 IP) : /30 (255.255.255.252).\n2. Salle A : 192.168.50.0/26 | Plage : .1 à .62 | Broadcast : .63.\n3. Salle B : 192.168.50.64/27 | Plage : .65 à .94 | Broadcast : .95. (Lien routeur ensuite en 192.168.50.96/30)."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_net_2",
                title = "Quiz Évaluation — IPv4, IPv6 & Sous-réseaux CIDR",
                department = Department.RESEAUX,
                level = CourseLevel.INTERMEDIAIRE,
                timeLimitMinutes = 15,
                isCertificationPrep = true,
                certificationLabel = "Préparation pédagogique Cisco CCNA — Module IP",
                questions = listOf(
                    QuizQuestion("qn2_1", QuestionType.QCM, "Combien d'adresses d'hôtes utilisables offre un masque /24 ?", listOf("256", "254", "128", "62"), 1, explanation = "2^8 - 2 = 254 hôtes utilisables.", topicTag = "CIDR"),
                    QuizQuestion("qn2_2", QuestionType.QCM, "Quel masque décimal correspond au préfixe /26 ?", listOf("255.255.255.128", "255.255.255.192", "255.255.255.224", "255.255.255.240"), 1, explanation = "2 bits empruntés dans le 4e octet : 128 + 64 = 192.", topicTag = "Masques"),
                    QuizQuestion("qn2_3", QuestionType.QCM, "Quelle est l'adresse de broadcast du réseau 192.168.10.64/26 ?", listOf("192.168.10.65", "192.168.10.126", "192.168.10.127", "192.168.10.255"), 2, explanation = "Pas = 64. Sous-réseau suivant = .128, donc broadcast = .127.", topicTag = "Calcul CIDR"),
                    QuizQuestion("qn2_4", QuestionType.QCM, "Quel préfixe offre exactement 2 adresses IP utilisables pour un lien entre deux routeurs ?", listOf("/24", "/28", "/30", "/32"), 2, explanation = "2^(32-30) - 2 = 2 hôtes utilisables.", topicTag = "VLSM"),
                    QuizQuestion("qn2_5", QuestionType.QCM, "Laquelle de ces adresses appartient aux plages privées RFC 1918 ?", listOf("8.8.8.8", "172.20.10.5", "172.35.10.5", "192.169.1.1"), 1, explanation = "172.16.0.0 à 172.31.255.255 est privée.", topicTag = "RFC 1918"),
                    QuizQuestion("qn2_6", QuestionType.QCM, "Sur combien de bits est codée une adresse IPv6 ?", listOf("32 bits", "48 bits", "64 bits", "128 bits"), 3, explanation = "IPv6 utilise 128 bits écrits en 8 blocs hexadécimaux.", topicTag = "IPv6"),
                    QuizQuestion("qn2_7", QuestionType.QCM, "Combien d'hôtes utiles contient un sous-réseau /27 ?", listOf("14", "30", "62", "126"), 1, explanation = "2^5 - 2 = 30 hôtes.", topicTag = "CIDR"),
                    QuizQuestion("qn2_8", QuestionType.VRAI_FAUX, "En VLSM, on découpe toujours les sous-réseaux du plus petit besoin vers le plus grand.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! Toujours du plus grand besoin d'hôtes vers le plus petit pour éviter les chevauchements.", topicTag = "VLSM"),
                    QuizQuestion("qn2_9", QuestionType.QCM, "À quoi correspond 127.0.0.1 en IPv4 ?", listOf("Passerelle par défaut", "Adresse de bouclage locale (Loopback)", "Broadcast global", "Serveur DNS Google"), 1, explanation = "127.0.0.1 teste la pile TCP/IP locale de la machine.", topicTag = "IPv4"),
                    QuizQuestion("qn2_10", QuestionType.QCM, "Quel raccourcissement IPv6 est valide pour 2001:0db8:0000:0000:0000:0000:0000:0001 ?", listOf("2001:db8::1", "2001:db8::::1", "2001::db8::1", "2001:db8:1"), 0, explanation = "On retire les zéros de tête et on compresse une seule fois les zéros contigus avec '::'.", topicTag = "IPv6")
                )
            )
        ),
        AcademyCourse(
            id = "net_services_vlan",
            title = "Réseaux Cisco 3 : DNS, DHCP, NAT, VLAN 802.1Q & Câblage RJ45",
            department = Department.RESEAUX,
            level = CourseLevel.INTERMEDIAIRE,
            subjectCategory = "Réseaux Cisco",
            durationMinutes = 55,
            summary = "Cycle DHCP DORA, DNS, NAT/PAT, segmentation VLAN 802.1Q, Wi-Fi sécurisé, sertissage RJ45 T568A/T568B et dépannage réseau méthodique.",
            introduction = "Comment un PC neuf obtient-il automatiquement son IP ? Comment 200 postes partagent-ils une seule adresse IP publique ? Comment isoler le réseau des élèves de celui de l'administration ? Ce cours réunit services réseau indispensables, normes de câblage RJ45 et méthodes de dépannage terrain.",
            objectives = listOf(
                "Expliquer les 4 étapes DHCP (DORA) et le rôle du relais DHCP (ip helper-address).",
                "Comprendre la traduction d'adresses NAT/PAT et la résolution DNS.",
                "Différencier port Access et port Trunk 802.1Q dans une architecture VLAN.",
                "Sertir un câble RJ45 droit (T568B) ou croisé et utiliser les commandes de dépannage."
            ),
            prerequisites = listOf("Maîtriser l'adressage IPv4 CIDR et le rôle Switch/Routeur."),
            diagramType = CourseDiagramType.RJ45_T568B,
            diagramCaption = "Norme RJ45 T568B : 1-Blanc-Orange, 2-Orange, 3-Blanc-Vert, 4-Bleu, 5-Blanc-Bleu, 6-Vert, 7-Blanc-Marron, 8-Marron.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Services Réseau (DHCP, DNS, NAT)",
                    overview = "Les services vitaux de tout réseau moderne.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 DHCP (DORA), DNS et NAT/PAT",
                            beginnerExplanation = "DHCP distribue automatiquement les IP aux appareils qui se connectent. DNS traduit un nom comme 'google.com' en IP. NAT permet à toute la maison ou l'école de sortir sur Internet avec une seule IP publique.",
                            proDeepDive = "DHCP fonctionne sur UDP 67/68 en 4 trames : Discover (broadcast), Offer, Request, Acknowledge. Comme un routeur bloque les broadcasts, utilisez 'ip helper-address <IP_DHCP>' sur l'interface passerelle pour relayer vers un serveur central. PAT (NAT Overload) multiplexe des milliers d'IP privées derrière une IP publique grâce aux ports sources."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "VLAN 802.1Q, Câblage RJ45 et Wi-Fi",
                    overview = "Segmenter logiquement le réseau et câbler proprement.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 VLAN Access vs Trunk 802.1Q et Normes T568A/B",
                            beginnerExplanation = "Un VLAN divise un seul Switch physique en plusieurs petits réseaux séparés (par ex. Élèves et Direction). Pour le câble RJ45, la norme T568B des deux côtés crée un câble droit standard.",
                            proDeepDive = "Un port Access n'appartient qu'à un seul VLAN et retire l'étiquette 802.1Q (4 octets) vers le PC. Un port Trunk transporte plusieurs VLAN simultanément entre switches ou vers un routeur en insérant le tag IEEE 802.1Q. Pour le câblage Cat5e/Cat6, respectez un détorsadage < 13 mm avant la fiche RJ45.",
                            commandOrCode = "ipconfig /release && ipconfig /renew\nnslookup cisco.com\nping -n 4 192.168.10.1"
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("Pince à sertir RJ45", "Testeur de continuité câble RJ45", "Connecteurs RJ45 Cat6 et câble UTP"),
            procedures = listOf(
                CourseProcedure(1, "Dénuder le câble UTP", "Retirer 2.5 cm de gaine externe sans entailler l'isolant des 8 fils."),
                CourseProcedure(2, "Ordonner selon T568B", "Aligner bien à plat : BO, O, BV, B, BB, V, BM, M."),
                CourseProcedure(3, "Couper droit et insérer à fond", "Couper à 13 mm et pousser jusqu'au fond du connecteur RJ45 (gaine incluse dans le maintien)."),
                CourseProcedure(4, "Sertir et tester 1-à-8", "Presser avec la pince à sertir puis vérifier l'allumage séquentiel 1..8 sur le testeur.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Câble RJ45 limité à 100 Mbps au lieu de 1 Gbps", "La carte réseau négocie 100 Mbps Full Duplex uniquement.", "Une des paires 4-5 (Bleu) ou 7-8 (Marron) est mal sertie ou coupée.", "Refaire la fiche RJ45 : Fast Ethernet (100M) n'utilise que 1-2-3-6 mais Gigabit exige toutes les 4 paires 1..8.")
            ),
            courseSummary = "DHCP (DORA), DNS et NAT/PAT assurent la connectivité transparente. Les VLAN 802.1Q segmentent la sécurité L2, tandis qu'un sertissage T568B propre sur les 8 conducteurs garantit le Gigabit.",
            courseGlossary = listOf(
                GlossaryTerm("VLAN", "Commutation", "Virtual LAN : réseau local virtuel isolant un domaine de broadcast sur un switch."),
                GlossaryTerm("802.1Q", "Trunking", "Standard IEEE ajoutant un tag VLAN de 4 octets dans les trames sur liens Trunk."),
                GlossaryTerm("PAT", "NAT", "Port Address Translation : partage d'une IP publique via les numéros de ports.")
            ),
            practicalExercise = PracticalExercise(
                title = "Diagnostic d'une panne DHCP en VLAN 20",
                scenario = "Les PC du VLAN 20 reçoivent une adresse en 169.254.x.x (APIPA) alors que le serveur DHCP central est situé dans le VLAN 99 (192.168.99.10).",
                tasks = listOf(
                    "1. Pourquoi les PC obtiennent-ils une adresse 169.254.x.x ?",
                    "2. Pourquoi le message DHCP Discover ne franchit-il pas le routeur entre VLAN 20 et VLAN 99 ?",
                    "3. Quelle commande Cisco IOS ajouter sur l'interface passerelle du VLAN 20 pour corriger ?"
                ),
                detailedSolution = "1. Aucun serveur DHCP n'a répondu dans le délai imparti, Windows attribue donc une IP APIPA automatique.\n2. DHCP Discover est un broadcast L2/L3 bloqué par défaut par les routeurs.\n3. Configurer sur le routeur (sous-interface G0/0.20 ou SVI VLAN 20) : ip helper-address 192.168.99.10."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_net_3",
                title = "Quiz Évaluation — Services Réseau, VLAN & Câblage RJ45",
                department = Department.RESEAUX,
                level = CourseLevel.INTERMEDIAIRE,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("qn3_1", QuestionType.QCM, "Quel est l'ordre exact des 4 messages du cycle DHCP ?", listOf("Request - Ack - Offer - Discover", "Discover - Offer - Request - Acknowledge", "SYN - ACK - FIN - RST", "Hello - Update - Ack - Bye"), 1, explanation = "Moyen mnémotechnique : DORA (Discover, Offer, Request, Ack).", topicTag = "DHCP"),
                    QuizQuestion("qn3_2", QuestionType.QCM, "Que signifie une adresse IP automatique 169.254.x.x sur un poste Windows ?", listOf("Connexion fibre très haut débit", "Échec d'obtention d'adresse DHCP (APIPA)", "Adresse publique Google", "Tunnel VPN actif"), 1, explanation = "APIPA s'active quand aucun serveur DHCP ne répond.", topicTag = "DHCP"),
                    QuizQuestion("qn3_3", QuestionType.QCM, "Quel protocole d'étiquetage VLAN standard est utilisé sur un port Trunk ?", listOf("IEEE 802.1Q", "IEEE 802.11ax", "WPA3", "ARP"), 0, explanation = "802.1Q insère l'identifiant de VLAN (VID) dans la trame Ethernet.", topicTag = "VLAN"),
                    QuizQuestion("qn3_4", QuestionType.QCM, "Quelle norme est utilisée aux deux extrémités d'un câble droit standard aujourd'hui ?", listOf("T568B des deux côtés", "T568A d'un côté et T568B de l'autre", "RJ11 4 fils", "Coaxial BNC"), 0, explanation = "T568B aux deux bouts produit un câble droit universel.", topicTag = "RJ45"),
                    QuizQuestion("qn3_5", QuestionType.QCM, "Dans la norme T568B, quelles couleurs occupent les broches 1 et 2 ?", listOf("Blanc-Vert et Vert", "Blanc-Orange et Orange", "Bleu et Blanc-Bleu", "Blanc-Marron et Marron"), 1, explanation = "T568B commence par Blanc-Orange (1), Orange (2).", topicTag = "RJ45"),
                    QuizQuestion("qn3_6", QuestionType.QCM, "À quoi sert le service NAT / PAT sur un routeur d'accès Internet ?", listOf("Traduire les IP privées internes en IP publique vers le WAN", "Calculer la vitesse du ventilateur", "Créer des mots de passe", "Formater les disques"), 0, explanation = "NAT/PAT permet aux hôtes RFC 1918 privés d'accéder à Internet.", topicTag = "NAT"),
                    QuizQuestion("qn3_7", QuestionType.QCM, "Quel service traduit 'academy.jia.cg' en adresse IP ?", listOf("DHCP", "DNS", "ARP", "VLAN"), 1, explanation = "DNS (Domain Name System) résout les noms de domaine en IP.", topicTag = "DNS"),
                    QuizQuestion("qn3_8", QuestionType.VRAI_FAUX, "Un câble Gigabit Ethernet (1000BASE-T) nécessite les 8 fils (4 paires) fonctionnels.", listOf("Vrai", "Faux"), 0, explanation = "Vrai ! 100 Mbps n'utilise que 4 fils, mais 1000 Mbps utilise les 4 paires.", topicTag = "RJ45"),
                    QuizQuestion("qn3_9", QuestionType.QCM, "Quelle commande Cisco permet à un routeur de transmettre les requêtes DHCP vers un serveur distant ?", listOf("ip helper-address <IP>", "switchport mode trunk", "no shutdown", "vlan 10"), 0, explanation = "ip helper-address relaie les broadcasts UDP dont DHCP vers un serveur central.", topicTag = "DHCP"),
                    QuizQuestion("qn3_10", QuestionType.QCM, "Quel mode de port Switch connecte directement un ordinateur ou une imprimante ?", listOf("Trunk", "Access", "Loopback", "Tunnel"), 1, explanation = "Un port Access appartient à un VLAN unique vers un équipement terminal.", topicTag = "VLAN")
                )
            )
        ),
        AcademyCourse(
            id = "net_packet_tracer",
            title = "Réseaux Cisco 4 (Avancé) : CLI Cisco IOS, Inter-VLAN, OSPF, NAT & ACL",
            department = Department.RESEAUX,
            level = CourseLevel.AVANCE,
            subjectCategory = "Réseaux Cisco",
            durationMinutes = 65,
            summary = "Travaux Pratiques Cisco Packet Tracer progressifs : Switch 2960, Router-on-a-Stick, DHCP Cisco, routage dynamique OSPF, NAT Overload et ACL de sécurité.",
            introduction = "Ce module avancé de préparation CCNA vous plonge dans la ligne de commande Cisco IOS (CLI). Vous apprendrez à bâtir de zéro une infrastructure d'entreprise segmentée en VLAN, avec routage inter-VLAN, protocole OSPF, traduction NAT vers Internet et filtrage de sécurité par ACL.",
            objectives = listOf(
                "Configurer un Switch Cisco 2960 (hostname, sécurité console/VTY, VLAN, Access, Trunk 802.1Q).",
                "Déployer un Router-on-a-Stick et un serveur DHCP intégré sur routeur Cisco.",
                "Mettre en œuvre le routage dynamique OSPF aire 0 et une route par défaut.",
                "Configurer le NAT/PAT et des listes de contrôle d'accès (ACL) pour isoler les flux."
            ),
            prerequisites = listOf("Maîtriser le découpage IPv4 CIDR, les VLAN 802.1Q et les bases OSI."),
            diagramType = CourseDiagramType.CISCO_VLAN_TRUNK,
            diagramCaption = "Topologie Cisco : Switch L2 avec VLAN 10 & 20 relié par Trunk 802.1Q au routeur assurant routage inter-VLAN et DHCP.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Switch Cisco IOS & Router-on-a-Stick",
                    overview = "Construire une topologie segmentée propre.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Modes CLI Cisco et Configuration Switch + VLAN",
                            beginnerExplanation = "Cisco IOS fonctionne par niveaux de droits : Utilisateur (>), Privilégié (#) avec 'enable', et Configuration globale (config)# avec 'configure terminal'.",
                            proDeepDive = "Créez les VLAN explicitement avant d'affecter les ports. Sécurisez le port Trunk avec 'switchport trunk allowed vlan 10,20,99' et changez le VLAN natif par défaut (éviter VLAN 1 en production). Sauvegardez TOUJOURS avec 'copy running-config startup-config' (ou 'wr').",
                            commandOrCode = "Switch> enable\nSwitch# configure terminal\nSwitch(config)# vlan 10\nSwitch(config-vlan)# name ETUDIANTS\nSwitch(config-vlan)# vlan 20\nSwitch(config-vlan)# name ADMIN\nSwitch(config)# interface range fa0/1 - 10\nSwitch(config-if-range)# switchport mode access\nSwitch(config-if-range)# switchport access vlan 10\nSwitch(config)# interface g0/1\nSwitch(config-if)# switchport mode trunk"
                        ),
                        CourseSubChapter(
                            title = "1.2 Sous-interfaces Router-on-a-Stick & DHCP Pool",
                            beginnerExplanation = "Un seul câble Trunk entre le Switch et le Routeur peut transporter plusieurs VLAN si on découpe virtuellement la prise du routeur en sous-interfaces (G0/0.10, G0/0.20).",
                            proDeepDive = "Activez impérativement l'interface physique parente ('interface g0/0 -> no shutdown'), puis configurez 'encapsulation dot1Q <ID>' avant 'ip address'. Excluez les adresses des passerelles et serveurs AVANT de créer le pool DHCP ('ip dhcp excluded-address 192.168.10.1 192.168.10.10').",
                            commandOrCode = "Router(config)# ip dhcp excluded-address 192.168.10.1 192.168.10.10\nRouter(config)# ip dhcp pool VLAN10\nRouter(dhcp-config)# network 192.168.10.0 255.255.255.0\nRouter(dhcp-config)# default-router 192.168.10.1\nRouter(dhcp-config)# dns-server 8.8.8.8"
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Routage OSPF, NAT Overload et ACL",
                    overview = "Interconnecter plusieurs sites et contrôler le trafic.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 OSPF multi-routeurs et Filtrage ACL",
                            beginnerExplanation = "OSPF permet aux routeurs d'apprendre automatiquement les chemins vers les réseaux voisins. Une ACL agit comme un garde-barrière qui autorise ou bloque certains trafics.",
                            proDeepDive = "OSPF utilise le masque générique (wildcard = 255.255.255.255 - masque). Ex. pour 192.168.10.0/24 : 'network 192.168.10.0 0.0.0.255 area 0'. Pour une ACL étendue (100-199), placez-la le plus près possible de la source ; souvenez-vous qu'une ACL termine toujours par un 'deny any' implicite !",
                            commandOrCode = "Router(config)# router ospf 1\nRouter(config-router)# network 192.168.10.0 0.0.0.255 area 0\nRouter(config)# access-list 101 deny ip 192.168.10.0 0.0.0.255 192.168.20.0 0.0.0.255\nRouter(config)# access-list 101 permit ip any any"
                        )
                    )
                )
            ),
            sections = emptyList(),
            toolsRequired = listOf("Cisco Packet Tracer 8.x+", "Simulateur JIA (Topologie + Calculateur CIDR)"),
            procedures = listOf(
                CourseProcedure(1, "Créer les VLAN sur Switch", "Déclarer VLAN 10 et 20, assigner les ports Access et configurer G0/1 en Trunk."),
                CourseProcedure(2, "Configurer le Routeur Inter-VLAN", "Activer G0/0 (no shutdown) puis créer G0/0.10 et G0/0.20 avec encapsulation dot1Q."),
                CourseProcedure(3, "Activer DHCP et OSPF", "Définir excluded-address + pools DHCP, puis annoncer les réseaux en OSPF area 0."),
                CourseProcedure(4, "Valider et Sauvegarder", "Tester show vlan brief, show ip route, ping inter-VLAN et enregistrer avec write memory.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Oublier 'no shutdown' sur l'interface physique G0/0 du routeur", "Les sous-interfaces G0/0.10 et G0/0.20 restent à l'état Down.", "Sous Cisco IOS, une interface routeur est administrativement éteinte par défaut.", "Entrer dans 'interface g0/0' et taper 'no shutdown'.")
            ),
            courseSummary = "Cisco IOS repose sur la structuration claire VLAN Access/Trunk, Router-on-a-Stick (dot1Q), DHCP avec exclusions, routage dynamique OSPF (masque wildcard) et filtrage par ACL.",
            courseGlossary = listOf(
                GlossaryTerm("Wildcard Mask", "Cisco IOS", "Masque inversé utilisé par OSPF et les ACL (ex. 0.0.0.255 pour un /24)."),
                GlossaryTerm("ACL", "Sécurité Réseau", "Access Control List : règle ordonnée autorisant ou bloquant des paquets IP."),
                GlossaryTerm("OSPF", "Routage", "Open Shortest Path First : protocole de routage dynamique à état de liens.")
            ),
            practicalExercise = PracticalExercise(
                title = "Lab complet Packet Tracer : Isolation VLAN 10 -> VLAN 20 par ACL",
                scenario = "Les postes du VLAN 10 (192.168.10.0/24) et du VLAN 20 (192.168.20.0/24) communiquent via Router-on-a-Stick. L'administration veut bloquer l'accès du VLAN 10 vers le VLAN 20 tout en laissant Internet accessible au VLAN 10.",
                tasks = listOf(
                    "1. Écrire les commandes ACL 110 bloquant 192.168.10.0/24 vers 192.168.20.0/24 mais autorisant tout le reste.",
                    "2. Sur quelle interface et dans quel sens (in ou out) appliquer cette ACL sur le routeur ?",
                    "3. Quelle commande permet de vérifier que les VLAN et ports Trunk fonctionnent sur le Switch ?"
                ),
                detailedSolution = "1.\naccess-list 110 deny ip 192.168.10.0 0.0.0.255 192.168.20.0 0.0.0.255\naccess-list 110 permit ip any any\n2. Appliquer en entrée ('in') sur la sous-interface du VLAN source : interface g0/0.10 -> ip access-group 110 in.\n3. Sur le Switch : 'show vlan brief' et 'show interfaces trunk'."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_net_4",
                title = "Quiz Préparation CCNA — Cisco IOS, VLAN, OSPF & ACL",
                department = Department.RESEAUX,
                level = CourseLevel.AVANCE,
                timeLimitMinutes = 15,
                isCertificationPrep = true,
                certificationLabel = "Préparation pédagogique Cisco CCNA (non officielle)",
                questions = listOf(
                    QuizQuestion("qn4_1", QuestionType.QCM, "Quelle commande affiche la table des VLAN et ports affectés sur un Switch Cisco ?", listOf("show vlan brief", "show ip route", "ipconfig", "ping vlan"), 0, explanation = "show vlan brief liste tous les VLAN actifs et leurs ports membres.", topicTag = "Switch Cisco"),
                    QuizQuestion("qn4_2", QuestionType.QCM, "Quel est le masque générique (wildcard) correspondant à /24 (255.255.255.0) ?", listOf("255.255.255.0", "0.0.0.255", "0.0.255.255", "255.0.0.0"), 1, explanation = "255.255.255.255 - 255.255.255.0 = 0.0.0.255.", topicTag = "OSPF / ACL"),
                    QuizQuestion("qn4_3", QuestionType.QCM, "Quelle commande active l'étiquetage 802.1Q pour le VLAN 20 sur la sous-interface G0/0.20 ?", listOf("encapsulation dot1Q 20", "switchport access vlan 20", "vlan 20 enable", "ip route 20"), 0, explanation = "encapsulation dot1Q <vid> est obligatoire avant de mettre l'IP sur une sous-interface.", topicTag = "Inter-VLAN"),
                    QuizQuestion("qn4_4", QuestionType.QCM, "Que fait la commande 'copy running-config startup-config' ?", listOf("Efface le routeur", "Sauvegarde la configuration active en NVRAM pour résister au redémarrage", "Redémarre le switch", "Active le Wi-Fi"), 1, explanation = "Sans sauvegarde en NVRAM (startup-config), toute la config est perdue au reboot.", topicTag = "Cisco IOS"),
                    QuizQuestion("qn4_5", QuestionType.QCM, "Quelle règle implicite existe toujours à la fin de toute ACL Cisco ?", listOf("permit ip any any", "deny ip any any (tout bloquer)", "permit icmp", "log all"), 1, explanation = "Toute ACL non terminée par un permit explicite bloque le trafic non apparié.", topicTag = "ACL"),
                    QuizQuestion("qn4_6", QuestionType.QCM, "Quel protocole de routage dynamique à état de liens utilise des 'areas' (ex. area 0) ?", listOf("RIPv1", "OSPF", "ARP", "DHCP"), 1, explanation = "OSPF organise le routage hiérarchiquement autour de l'aire backbone area 0.", topicTag = "OSPF"),
                    QuizQuestion("qn4_7", QuestionType.QCM, "À quoi sert 'ip dhcp excluded-address 192.168.10.1 192.168.10.10' ?", listOf("Empêcher le serveur DHCP d'attribuer ces IP réservées aux passerelles/serveurs", "Bloquer Internet", "Supprimer le pool", "Bannir un PC"), 0, explanation = "Cela évite les conflits IP avec l'interface du routeur ou les serveurs fixes.", topicTag = "DHCP Cisco"),
                    QuizQuestion("qn4_8", QuestionType.VRAI_FAUX, "Sur un routeur Cisco, les interfaces Ethernet sont actives (up) dès le déballage sans taper 'no shutdown'.", listOf("Vrai", "Faux"), 1, explanation = "Faux ! Les interfaces de routeur sont 'administratively down' par défaut (contrairement aux ports de switch).", topicTag = "Cisco IOS"),
                    QuizQuestion("qn4_9", QuestionType.QCM, "Où recommande-t-on de placer une ACL étendue (100-199) ?", listOf("Le plus près possible de la source du trafic", "Uniquement sur le PC client", "Sur une imprimante", "Au hasard"), 0, explanation = "Bloquer tôt près de la source évite de transporter du trafic inutile sur le réseau.", topicTag = "ACL"),
                    QuizQuestion("qn4_10", QuestionType.QCM, "Quelle commande vérifie la table de routage d'un routeur Cisco ?", listOf("show ip route", "show mac address-table", "traceroute local", "enable"), 0, explanation = "show ip route affiche les routes C (Connectées), S (Statiques) et O (OSPF).", topicTag = "Routage")
                )
            )
        )
    )
    }
}
