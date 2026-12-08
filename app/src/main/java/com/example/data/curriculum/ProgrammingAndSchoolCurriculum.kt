package com.example.data.curriculum

import com.example.domain.model.AcademyCourse
import com.example.domain.model.CodeExample
import com.example.domain.model.CodeLineExplanation
import com.example.domain.model.CourseChapter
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

object ProgrammingAndSchoolCurriculum {
    private val otherCourses: List<AcademyCourse> by lazy {
        listOf(
        AcademyCourse(
            id = "prog_algo",
            title = "Algorithmique : Logique, Variables, Boucles, Fonctions & Tableaux",
            department = Department.PROGRAMMATION,
            level = CourseLevel.DEBUTANT,
            subjectCategory = "Algorithmique",
            durationMinutes = 50,
            summary = "Bases universelles de la logique algorithmique avec pseudo-code normalisé, trace d'exécution et exercices corrigés pas à pas.",
            introduction = "Avant d'écrire une seule ligne en C, Python ou Kotlin, tout informaticien doit savoir concevoir un algorithme rigoureux. L'algorithmique apprend à décomposer un problème complexe en étapes finies, déterministes et testables sur papier grâce aux tables de traces.",
            objectives = listOf(
                "Structurer un algorithme selon le modèle Entrées -> Traitement -> Sorties.",
                "Choisir entre Si...Alors...Sinon, Pour, TantQue et Répéter...Jusqu'à.",
                "Écrire des fonctions/procédures modulaires et parcourir des tableaux 1D.",
                "Effectuer la trace d'exécution manuelle pour repérer les erreurs d'indice ou d'initialisation."
            ),
            prerequisites = listOf("Opérations arithmétiques de base (addition, division entière, modulo)."),
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Variables, Affectation & Structures Conditionnelles",
                    overview = "Représenter les données et orienter le flux logique.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Types primitifs et opérateur d'affectation (<-)",
                            beginnerExplanation = "Une variable est une case nommée qui retient une donnée (Entier, Réel, Chaîne, Booléen). L'affectation a <- 5 place la valeur 5 dans a.",
                            proDeepDive = "Attention à l'ordre séquentiel : si A <- 3 puis B <- A puis A <- 8, alors B vaut toujours 3 (copie de valeur à l'instant t). Pour permuter deux variables A et B, une troisième variable temporaire tmp est indispensable : tmp <- A ; A <- B ; B <- tmp.",
                            concreteExample = "Entrées : Rayon R | Traitement : Aire <- 3.14159 * R * R | Sortie : Afficher Aire."
                        ),
                        CourseSubChapter(
                            title = "1.2 Conditions simples, imbriquées et Selon (Switch)",
                            beginnerExplanation = "Si condition Alors ... Sinon ... FinSi permet de choisir un chemin parmi deux selon qu'un test est vrai ou faux.",
                            proDeepDive = "Privilégiez des conditions lisibles sans imbrications profondes et utilisez les opérateurs booléens ET, OU, NON conformément aux tables de vérité et lois de De Morgan : NON(A ET B) == (NON A) OU (NON B)."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Boucles, Tableaux & Sous-programmes",
                    overview = "Automatiser les calculs répétitifs sur des séries de données.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Pour vs TantQue vs Répéter",
                            beginnerExplanation = "Pour i de 1 à N convient quand on connaît le nombre exact de répétitions. TantQue s'utilise quand l'arrêt dépend d'un événement ou d'une saisie utilisateur.",
                            proDeepDive = "Toute boucle TantQue doit modifier au moins une variable de sa condition d'arrêt (variant de boucle), sinon elle boucle à l'infini. Initialisez toujours vos accumulateurs (somme <- 0, produit <- 1) AVANT la boucle."
                        ),
                        CourseSubChapter(
                            title = "2.2 Tableaux indexés et algorithmes classiques (Min/Max, Recherche)",
                            beginnerExplanation = "Un tableau regroupe N valeurs de même type sous un seul nom : note[1], note[2], ..., note[N].",
                            proDeepDive = "Pour calculer un maximum, initialisez max <- tab[1] (jamais max <- 0 ! Si toutes les valeurs sont négatives, 0 fausserait le résultat). Une recherche séquentielle parcourt le tableau en O(n) tandis qu'une recherche dichotomique sur tableau trié opère en O(log n)."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Structure d'un algorithme et structures de contrôle",
                    body = "Un algorithme suit trois phases : Entrées -> Traitement -> Sorties. On utilise des variables typées (Entier, Réel, Chaîne, Booléen), des structures conditionnelles (Si... Alors... Sinon), des boucles (Pour, TantQue) et des sous-programmes manipulant des tableaux indexés.",
                    keyPoints = listOf(
                        "Boucle Pour : quand le nombre d'itérations est connu",
                        "Boucle TantQue : tant qu'une condition reste vraie",
                        "Initialiser max <- tab[1] et somme <- 0 avant la boucle"
                    )
                )
            ),
            codeExample = CodeExample(
                title = "Algorithme : Calcul de moyenne et mention",
                language = "Pseudo-code",
                lines = listOf(
                    CodeLineExplanation(1, "Algorithme MoyenneClasse", "Déclare le nom de l'algorithme."),
                    CodeLineExplanation(2, "Variables somme, moyenne : Réel ; i, n : Entier", "Déclare les accumulateurs et compteurs."),
                    CodeLineExplanation(3, "somme <- 0", "Initialise la somme à zéro avant la boucle."),
                    CodeLineExplanation(4, "Pour i de 1 à n Faire", "Parcourt chaque note saisie de 1 à n."),
                    CodeLineExplanation(5, "  somme <- somme + note[i]", "Ajoute la note courante à la somme totale."),
                    CodeLineExplanation(6, "FinPour", "Termine la boucle de cumul."),
                    CodeLineExplanation(7, "moyenne <- somme / n", "Calcule la moyenne arithmétique."),
                    CodeLineExplanation(8, "Si moyenne >= 10 Alors Écrire \"Admis\" Sinon Écrire \"Ajourné\"", "Décision conditionnelle finale.")
                ),
                exercisePrompt = "Modifiez l'algorithme pour trouver aussi la note maximale du tableau.",
                exerciseSolution = "Initialiser max <- note[1], puis dans la boucle : Si note[i] > max Alors max <- note[i] FinSi."
            ),
            toolsRequired = listOf("Cahier de trace (papier/crayon) ou logiciel AlgoBox / Larp", "Pseudo-code normalisé H3/H4/H5"),
            procedures = listOf(
                CourseProcedure(1, "Identifier Entrées / Sorties", "Listez exactement ce que l'utilisateur fournit et ce qui doit être affiché."),
                CourseProcedure(2, "Construire le traitement", "Choisissez conditions et boucles adaptées avec initialisation des accumulateurs."),
                CourseProcedure(3, "Effectuer la trace à la main", "Simulez ligne par ligne avec 3 valeurs tests pour valider la logique.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Accumulateur non initialisé", "somme contient une valeur aléatoire ou indéfinie.", "Oubli de somme <- 0 avant la boucle.", "Initialisez somme <- 0 (ou prod <- 1 pour un produit) juste avant le Pour/TantQue."),
                CourseErrorSolution("Boucle TantQue infinie", "L'algorithme ne s'arrête jamais.", "La variable testée dans la condition n'évolue pas dans la boucle.", "Vérifiez l'incrémentation ou la relecture clavier à l'intérieur du TantQue.")
            ),
            courseSummary = "Un algorithme valide est fini, non ambigu et testé par une table de trace ; il associe types clairs, structures de contrôle (Si, Pour, TantQue), accumulateurs initialisés et tableaux indexés.",
            courseGlossary = listOf(
                GlossaryTerm("Algorithme", "Informatique", "Suite finie et ordonnée d'instructions permettant de résoudre un problème donné."),
                GlossaryTerm("Table de trace", "Algorithmique", "Tableau simulant pas à pas l'évolution de chaque variable durant l'exécution.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP Algorithmique : Compteur de notes >= 10 et maximum",
                scenario = "Écrivez un algorithme qui lit N notes dans un tableau T[1..N], calcule la moyenne, trouve la note maximale et compte combien d'élèves ont au moins 10/20.",
                tasks = listOf("Initialiser somme <- 0, nbAdmis <- 0, max <- T[1].", "Parcourir avec Pour i de 1 à N.", "Afficher moyenne, max et nbAdmis."),
                detailedSolution = "somme <- 0 ; nbAdmis <- 0 ; max <- T[1]\nPour i de 1 à N Faire\n  somme <- somme + T[i]\n  Si T[i] >= 10 Alors nbAdmis <- nbAdmis + 1 FinSi\n  Si T[i] > max Alors max <- T[i] FinSi\nFinPour\nmoyenne <- somme / N"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_algo",
                title = "Quiz Algorithmique (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.DEBUTANT,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("qal1", QuestionType.QCM, "Quelles sont les trois phases classiques d'un algorithme ?", listOf("Compile, Link, Run", "Entrées, Traitement, Sorties", "Boucle, Tableau, Fichier", "RAM, CPU, Disque"), 1, "", "Tout algorithme acquiert des entrées, les traite et produit des sorties.", "Algorithmique"),
                    QuizQuestion("qal2", QuestionType.QCM, "Pour échanger les valeurs de deux variables A et B, combien de variables supplémentaires faut-il au minimum ?", listOf("0", "1 variable temporaire (tmp)", "2", "3"), 1, "", "tmp <- A; A <- B; B <- tmp préserve la valeur de A avant écrasement.", "Algorithmique"),
                    QuizQuestion("qal3", QuestionType.QCM, "Quelle boucle choisir si le nombre de répétitions est connu à l'avance (ex: 10 fois) ?", listOf("TantQue", "Pour", "Si...Alors", "Selon"), 1, "", "La boucle Pour est dédiée au comptage borné.", "Algorithmique"),
                    QuizQuestion("qal4", QuestionType.QCM, "Comment initialiser correctement max lors de la recherche du maximum d'un tableau T ?", listOf("max <- 0", "max <- T[1] (le premier élément)", "max <- -1", "max <- N"), 1, "", "Si les valeurs sont toutes négatives, max <- 0 donnerait une fausse réponse.", "Algorithmique"),
                    QuizQuestion("qal5", QuestionType.VRAI_FAUX, "Une boucle TantQue dont la condition est fausse dès le départ ne s'exécute jamais.", listOf("Vrai", "Faux"), 0, "", "TantQue vérifie la condition avant d'entrer dans le bloc.", "Algorithmique"),
                    QuizQuestion("qal6", QuestionType.QCM, "Selon les lois de De Morgan, NON(A ET B) équivaut à :", listOf("(NON A) ET (NON B)", "(NON A) OU (NON B)", "A OU B", "NON(A OU B)"), 1, "", "La négation inverse ET en OU et nie chaque opérande.", "Algorithmique"),
                    QuizQuestion("qal7", QuestionType.QCM, "Quelle doit être la valeur initiale d'un accumulateur de produit (factorielle) ?", listOf("0", "1", "-1", "N"), 1, "", "1 est l'élément neutre de la multiplication (0 annulerait le produit).", "Algorithmique"),
                    QuizQuestion("qal8", QuestionType.QCM, "À quoi sert une table de trace ?", listOf("À dessiner l'interface", "À suivre l'évolution pas à pas des variables sur papier", "À compresser un fichier", "À compiler le code"), 1, "", "Elle permet de détecter les bogues logiques avant le codage.", "Algorithmique"),
                    QuizQuestion("qal9", QuestionType.QCM, "Quelle condition teste si un entier N est pair ?", listOf("N / 2 == 0", "N MOD 2 == 0", "N * 2 == 0", "N DIV 2 == 1"), 1, "", "Le reste de la division par 2 (modulo) vaut 0 pour tout nombre pair.", "Algorithmique"),
                    QuizQuestion("qal10", QuestionType.QCM, "Quelle est la complexité d'une recherche séquentielle dans un tableau non trié de N éléments ?", listOf("O(1)", "O(log N)", "O(N)", "O(N^2)"), 2, "", "Dans le pire cas, on inspecte chacun des N éléments.", "Algorithmique")
                )
            )
        ),
        AcademyCourse(
            id = "prog_mobile",
            title = "Développement Mobile : Android, Kotlin, Jetpack Compose & MVVM",
            department = Department.PROGRAMMATION,
            level = CourseLevel.AVANCE,
            subjectCategory = "Développement Mobile",
            durationMinutes = 65,
            summary = "Architecture professionnelle Android : Kotlin moderne (Coroutines/Flow), Jetpack Compose déclaratif, Room/Firestore et patron MVVM.",
            introduction = "Le développement Android moderne abandonne les vues XML impératives au profit de Jetpack Compose et de Kotlin Coroutines. Apprenez à bâtir une architecture MVVM propre séparant UI réactive, logique ViewModel et persistance locale/cloud.",
            objectives = listOf(
                "Écrire des interfaces déclaratives réactives avec @Composable et Material 3.",
                "Exposer un état unidirectionnel (UDF) via StateFlow et collectAsStateWithLifecycle().",
                "Séparer UI, ViewModel, Repository et Sources de données (Room + Firestore).",
                "Gérer la navigation type-safe et le mode hors ligne sans bloquer le thread principal."
            ),
            prerequisites = listOf(
                "Bases de programmation orientée objet (classes, interfaces, fonctions lambda).",
                "Notions sur les appels asynchrones."
            ),
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Kotlin Moderne & UI Déclarative Jetpack Compose",
                    overview = "Recomposition intelligente, Material 3 et composants stateless.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Principes de Jetpack Compose et State Hoisting",
                            beginnerExplanation = "En Compose, l'écran est une fonction Kotlin qui dessine l'interface à partir de l'état actuel. Dès que l'état change, Compose met à jour uniquement les morceaux modifiés.",
                            proDeepDive = "Privilégiez des Composables sans état (Stateless) recevant state et callbacks (onClick, onValueChange) en paramètres — c'est le State Hoisting. Cela rend chaque composant prévisualisable, réutilisable et facile à tester.",
                            commandOrCode = "@Composable\nfun BadgeXp(xp: Int) { Text(\"\$xp XP\", style = MaterialTheme.typography.labelLarge) }"
                        ),
                        CourseSubChapter(
                            title = "1.2 Listes performantes (LazyColumn) & Modifiers",
                            beginnerExplanation = "LazyColumn n'affiche et ne calcule que les cartes visibles à l'écran, permettant de faire défiler des milliers de cours sans ralentissement.",
                            proDeepDive = "Fournissez toujours un paramètre key = { it.id } dans items() pour préserver l'état interne et optimiser les animations lors des ajouts/filtres."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Architecture MVVM, Coroutines & Persistance",
                    overview = "Flux de données unidirectionnel (UDF) robuste au changement de rotation.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 ViewModel, MutableStateFlow et viewModelScope",
                            beginnerExplanation = "Le ViewModel survit quand l'utilisateur tourne le téléphone et lance les chargements en arrière-plan pour ne jamais figer l'écran.",
                            proDeepDive = "Exposez StateFlow en lecture seule (asStateFlow()) vers l'UI, gardez MutableStateFlow privé dans le ViewModel et lancez les appels suspend dans viewModelScope.launch (annulé automatiquement à la destruction).",
                            warning = "Ne stockez jamais de référence directe à Context, Activity ou View dans un ViewModel (fuite mémoire)."
                        ),
                        CourseSubChapter(
                            title = "2.2 Repository, Room local & Firestore Cloud",
                            beginnerExplanation = "Le Repository unifie l'accès aux données : cache rapide sur le téléphone (Room/DataStore) + synchronisation serveur (Firestore).",
                            proDeepDive = "Avec Room (@Entity, @Dao returning Flow<List<...>>) combiné à Firestore SnapshotListener, l'UI réagit instantanément hors ligne et se met à jour dès le retour du réseau."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Jetpack Compose & Architecture MVVM",
                    body = "Jetpack Compose décrit l'interface en fonctions @Composable réactives pilotées par un StateFlow exposé par un ViewModel. Les données locales utilisent Room (SQLite) et les données cloud utilisent Firebase Firestore.",
                    keyPoints = listOf("Stateless Composables + State Hoisting", "StateFlow + collectAsStateWithLifecycle", "LazyColumn avec key unique")
                )
            ),
            codeExample = CodeExample(
                title = "Kotlin + Jetpack Compose : Carte de cours réactive",
                language = "Kotlin",
                lines = listOf(
                    CodeLineExplanation(1, "@Composable", "Annote une fonction d'interface Jetpack Compose."),
                    CodeLineExplanation(2, "fun CarteCours(titre: String, termine: Boolean, onClick: () -> Unit) {", "Composant réutilisable sans état interne (stateless)."),
                    CodeLineExplanation(3, "    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {", "Carte Material 3 cliquable sur toute la largeur."),
                    CodeLineExplanation(4, "        Row(modifier = Modifier.padding(16.dp)) {", "Aligne les éléments horizontalement avec marge interne."),
                    CodeLineExplanation(5, "            Text(titre, style = MaterialTheme.typography.titleMedium)", "Affiche le titre avec la typographie du thème."),
                    CodeLineExplanation(6, "        }", "Ferme le Row."),
                    CodeLineExplanation(7, "    }", "Ferme la Card."),
                    CodeLineExplanation(8, "}", "Fin du Composable.")
                )
            ),
            toolsRequired = listOf("Android Studio Ladybug / Meerkat+", "SDK Android + Kotlin Coroutines & Compose BOM"),
            procedures = listOf(
                CourseProcedure(1, "Définir l'état UI", "Regroupez l'état d'un écran dans une data class ou sealed interface UiState."),
                CourseProcedure(2, "Collecter proprement dans Compose", "Utilisez stateFlow.collectAsStateWithLifecycle() pour stopper la collecte en arrière-plan."),
                CourseProcedure(3, "Vérifier les performances", "Utilisez remember / derivedStateOf sur les filtres et tris lourds.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("NetworkOnMainThreadException / UI figée", "L'écran se bloque pendant un appel réseau ou base.", "Exécution synchrone sur Dispatchers.Main.", "Utilisez suspend fun + withContext(Dispatchers.IO) ou Room/Retrofit async."),
                CourseErrorSolution("Perte d'état à la rotation", "Les données rechargent ou disparaissent.", "État stocké dans remember {} au lieu du ViewModel.", "Déplacez les données métier dans le ViewModel avec StateFlow.")
            ),
            courseSummary = "L'application Android moderne combine Kotlin, Jetpack Compose (UI déclarative stateless), StateFlow + ViewModel (MVVM) et une couche Repository gérant Room hors ligne et Firestore en ligne.",
            courseGlossary = listOf(
                GlossaryTerm("Recomposition", "Jetpack Compose", "Ré-exécution sélective des Composables dont les données d'entrée ont changé."),
                GlossaryTerm("State Hoisting", "Jetpack Compose", "Remontée de l'état vers l'appelant pour garder les composants prévisibles et testables.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP Mobile : État MVVM d'un compteur d'études",
                scenario = "Écrivez un StudyViewModel avec MutableStateFlow(0) exposant StateFlow<Int> et une méthode increment(), puis un Composable affichant le compteur avec un Button.",
                tasks = listOf("Déclarer _count privé et count public en StateFlow.", "Appeler collectAsStateWithLifecycle() dans le Composable.", "Relier Button(onClick = vm::increment)."),
                detailedSolution = "class StudyViewModel : ViewModel() {\n  private val _count = MutableStateFlow(0)\n  val count: StateFlow<Int> = _count.asStateFlow()\n  fun increment() { _count.update { it + 1 } }\n}"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_mobile",
                title = "Quiz Développement Mobile Android (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.AVANCE,
                timeLimitMinutes = 14,
                questions = listOf(
                    QuizQuestion("qmo1", QuestionType.QCM, "Quelle annotation marque une fonction d'interface Jetpack Compose ?", listOf("@UI", "@Composable", "@View", "@Widget"), 1, "", "@Composable permet au compilateur Compose de générer la logique de recomposition.", "Mobile"),
                    QuizQuestion("qmo2", QuestionType.QCM, "Quelle méthode est recommandée pour observer un StateFlow dans Compose en respectant le cycle de vie ?", listOf(".observe()", ".collectAsStateWithLifecycle()", ".getValueNow()", ".subscribe()"), 1, "", "collectAsStateWithLifecycle met en pause la collecte quand l'app passe en arrière-plan.", "Mobile"),
                    QuizQuestion("qmo3", QuestionType.QCM, "Pourquoi utiliser LazyColumn plutôt qu'un Column scrollable pour 500 cours ?", listOf("LazyColumn change la couleur", "LazyColumn ne compose que les éléments visibles à l'écran", "Column ne supporte pas le texte", "LazyColumn est obligatoire pour Room"), 1, "", "Le recyclage paresseux économise CPU et mémoire.", "Mobile"),
                    QuizQuestion("qmo4", QuestionType.QCM, "Qu'est-ce que le State Hoisting ?", listOf("Supprimer tous les états", "Remonter l'état vers le parent pour garder les Composables stateless", "Stocker l'état sur un serveur", "Chiffrer le ViewModel"), 1, "", "State goes down, events go up (UDF).", "Mobile"),
                    QuizQuestion("qmo5", QuestionType.VRAI_FAUX, "Un ViewModel survit aux changements de configuration comme la rotation de l'écran.", listOf("Vrai", "Faux"), 0, "", "Le ViewModel est conservé jusqu'à la fermeture définitive de l'écran.", "Mobile"),
                    QuizQuestion("qmo6", QuestionType.QCM, "Dans quel scope lancer une coroutine liée à la durée de vie d'un ViewModel ?", listOf("GlobalScope", "viewModelScope", "MainScope", "Thread.run"), 1, "", "viewModelScope annule automatiquement ses tâches dans onCleared().", "Mobile"),
                    QuizQuestion("qmo7", QuestionType.QCM, "Quelle bibliothèque officielle facilite le stockage SQLite local en Kotlin ?", listOf("Room", "Retrofit", "Coil", "Ktor"), 0, "", "Room génère le code SQLite vérifié à la compilation via KSP.", "Mobile"),
                    QuizQuestion("qmo8", QuestionType.QCM, "Quel composant remplace efficacement les fichiers XML pour bâtir l'interface Android moderne ?", listOf("CanvasJS", "Jetpack Compose", "Swing", "FlutterWeb"), 1, "", "Jetpack Compose est le toolkit UI déclaratif natif d'Android.", "Mobile"),
                    QuizQuestion("qmo9", QuestionType.QCM, "Pourquoi passer key = { it.id } à LazyColumn items() ?", listOf("Pour trier la liste", "Pour conserver l'état/identité de chaque item lors des mises à jour", "Pour activer Material 3", "Pour exporter en JSON"), 1, "", "Les clés stables évitent de recréer inutilement les lignes.", "Mobile"),
                    QuizQuestion("qmo10", QuestionType.QCM, "Quel est le rôle du Repository dans l'architecture MVVM ?", listOf("Dessiner les boutons", "Abstraire et coordonner les sources de données (Room, API, Firestore)", "Remplacer AndroidManifest", "Gérer les thèmes"), 1, "", "Le Repository fournit une API propre au ViewModel.", "Mobile")
                )
            )
        ),
        // --- PARTIE 7 : FORMATIONS SCOLAIRES H3, H4, H5 ---
        AcademyCourse(
            id = "school_h3_base",
            title = "Série H3 — Fondamentaux Techniques & Initiation Informatique",
            department = Department.H3,
            level = CourseLevel.H3,
            subjectCategory = "Série H3 (Congo-Brazzaville)",
            durationMinutes = 45,
            summary = "Espace dédié à la série H3 : initiation architecture PC, bureautique technique, algorithmique de base, TD/TP et évaluations (programme adaptable via Admin).",
            introduction = "Bienvenue dans l'espace technique Série H3 (Congo-Brazzaville). Ce module pose les bases indispensables de la filière : découvrir l'architecture matérielle d'un poste de travail, acquérir la rigueur algorithmique, produire des documents professionnels et préparer sereinement les devoirs surveillés. L'équipe pédagogique peut enrichir cet espace en temps réel depuis le panneau Admin après vérification des arrêtés officiels.",
            objectives = listOf(
                "Identifier les composants internes et périphériques essentiels d'un micro-ordinateur.",
                "Maîtriser les premières structures algorithmiques (variables, Si...Alors, Pour).",
                "Appliquer les consignes de sécurité électrique et d'organisation d'un poste atelier.",
                "Préparer les Travaux Dirigés (TD) et évaluations périodiques H3."
            ),
            prerequisites = listOf("Niveau collège / entrée en cycle technique industriel ou tertiaire."),
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Découverte du poste informatique & Sécurité atelier",
                    overview = "Prendre en main le matériel sans risque et maîtriser l'environnement de travail.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Unité centrale, périphériques d'entrée/sortie et stockage",
                            beginnerExplanation = "Tout ordinateur sépare l'acquisition (clavier, souris, scanner), le traitement (CPU + RAM dans l'unité centrale) et la restitution (écran, imprimante).",
                            proDeepDive = "Savoir distinguer la capacité de mémoire vive (RAM en Go) de la capacité de stockage persistant (SSD/HDD en Go/To) et lire la plaque signalétique d'une alimentation (tension secteur 220V-240V / 50Hz)."
                        ),
                        CourseSubChapter(
                            title = "1.2 Règles d'or en salle TP",
                            beginnerExplanation = "Toujours couper le courant avant d'ouvrir un boîtier, ne rien poser de liquide près des machines et enregistrer son travail régulièrement.",
                            proDeepDive = "Éviter les décharges électrostatiques (ESD) en touchant le châssis métallique relié à la terre avant toute manipulation interne."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Initiation Algorithmique & Organisation scolaire H3",
                    overview = "Structurer sa pensée logique et relier les matières générales aux matières techniques.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 De l'énoncé au pseudo-code H3",
                            beginnerExplanation = "Lire attentivement l'énoncé pour extraire les données connues (entrées), la formule à calculer (traitement) et ce qu'il faut afficher (sortie).",
                            proDeepDive = "Complétez ce module avec le cours 'Algorithmique' et le cours 'Architecture complète d'un PC' pour approfondir vos séances de TD.",
                            warning = "Important : Jacques Informatique Academy n'invente aucun programme officiel. Les libellés officiels MEPSA sont publiés et validés par l'administrateur dans Profil > Administration."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Organisation de l'espace H3",
                    body = "Cet espace regroupe les matières générales (Mathématiques appliquées, Français technique, Anglais informatique) et les matières techniques d'initiation (Architecture PC, Bureautique, Algorithmique de base, Travaux Pratiques). Chaque module ajouté par l'administrateur après vérification officielle apparaît automatiquement ici.",
                    keyPoints = listOf(
                        "Cours structurés + Travaux Dirigés (TD)",
                        "Travaux Pratiques (TP) en laboratoire",
                        "Exercices corrigés et Évaluations périodiques"
                    ),
                    warning = "Important : Jacques Informatique Academy n'invente aucun programme officiel. L'administrateur vérifie et publie les intitulés officiels MEPSA via l'onglet Profil > Administration."
                )
            ),
            toolsRequired = listOf("Cahier de TD/TP et calculatrice scientifique", "Poste de travail Windows ou Linux en atelier"),
            procedures = listOf(
                CourseProcedure(1, "Réviser le cours théorique", "Lisez les chapitres H3 puis complétez avec Maintenance Débutant et Algorithmique."),
                CourseProcedure(2, "Pratiquer en Laboratoire", "Ouvrez l'onglet Laboratoire pour manipuler les TP guidés et le simulateur PC."),
                CourseProcedure(3, "Valider par le Quiz", "Passez le quiz d'entraînement H3 pour vérifier vos acquis avant les contrôles.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Confondre RAM et Disque dur", "Mauvaise réponse récurrente en interrogation orale.", "Les deux s'expriment souvent en Go.", "La RAM est la mémoire de travail rapide et volatile ; le HDD/SSD conserve les fichiers même éteint.")
            ),
            courseSummary = "La série H3 pose les fondations matérielles, algorithmiques et méthodologiques indispensables pour réussir la progression vers les séries H4 et H5.",
            courseGlossary = listOf(
                GlossaryTerm("Périphérique E/S", "H3", "Matériel connecté à l'unité centrale permettant d'entrer ou sortir des données."),
                GlossaryTerm("Mémoire volatile", "H3", "Mémoire (RAM) qui perd son contenu dès la coupure de courant.")
            ),
            practicalExercise = PracticalExercise(
                title = "TD Série H3 : Classification matériel & premier algorithme",
                scenario = "Classez 6 équipements (Clavier, Écran, Clé USB, CPU, Imprimante, SSD) en Entrée, Sortie, Entrée/Sortie ou Unité de Traitement, puis écrivez l'algorithme calculant le périmètre d'un rectangle.",
                tasks = listOf("Classer correctement les 6 éléments.", "Écrire Algorithme Perimetre avec Longueur et Largeur réels."),
                detailedSolution = "Entrée : Clavier | Sortie : Écran, Imprimante | E/S & Stockage : Clé USB, SSD | Traitement : CPU.\nAlgorithme : Lire L, l ; P <- 2 * (L + l) ; Écrire P."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_school_h3",
                title = "Quiz d'entraînement Série H3 (10 questions)",
                department = Department.H3,
                level = CourseLevel.H3,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("qh3_1", QuestionType.QCM, "Lequel de ces composants est uniquement un périphérique d'entrée ?", listOf("Imprimante", "Clavier", "Écran", "Haut-parleur"), 1, "", "Le clavier envoie des saisies vers l'ordinateur.", "Série H3"),
                    QuizQuestion("qh3_2", QuestionType.QCM, "Que devient le contenu de la RAM lorsqu'on éteint l'ordinateur ?", listOf("Il reste intact sur la carte mère", "Il est effacé car la RAM est volatile", "Il est transféré sur l'écran", "Il s'imprime automatiquement"), 1, "", "La RAM nécessite du courant pour conserver les données.", "Série H3"),
                    QuizQuestion("qh3_3", QuestionType.QCM, "Quelle est l'unité de base d'information en informatique (0 ou 1) ?", listOf("L'octet", "Le bit", "Le Hertz", "Le Watt"), 1, "", "Le bit (binary digit) vaut 0 ou 1 ; 1 octet = 8 bits.", "Série H3"),
                    QuizQuestion("qh3_4", QuestionType.QCM, "Combien de bits composent un octet (Byte) ?", listOf("4", "8", "16", "1024"), 1, "", "1 octet = 8 bits.", "Série H3"),
                    QuizQuestion("qh3_5", QuestionType.QCM, "Quel geste de sécurité effectuer avant d'ouvrir une unité centrale ?", listOf("Allumer l'écran", "Débrancher le câble d'alimentation secteur", "Augmenter le volume", "Mettre de l'eau à côté"), 1, "", "Toujours isoler électriquement l'appareil avant ouverture.", "Série H3"),
                    QuizQuestion("qh3_6", QuestionType.VRAI_FAUX, "Un algorithme doit toujours se terminer après un nombre fini d'étapes.", listOf("Vrai", "Faux"), 0, "", "La finitude est une propriété fondamentale d'un algorithme.", "Série H3"),
                    QuizQuestion("qh3_7", QuestionType.QCM, "Quelle phase d'un algorithme affiche les résultats à l'utilisateur ?", listOf("Entrées", "Traitement", "Sorties", "Compilation"), 2, "", "Les sorties restituent le résultat calculé.", "Série H3"),
                    QuizQuestion("qh3_8", QuestionType.QCM, "Lequel est un périphérique de sortie ?", listOf("Souris", "Scanner", "Microphone", "Vidéoprojecteur"), 3, "", "Le vidéoprojecteur projette l'image produite par le PC.", "Série H3"),
                    QuizQuestion("qh3_9", QuestionType.QCM, "Quel type de variable stocke le texte \"Brazzaville\" ?", listOf("Entier", "Booléen", "Chaîne de caractères", "Réel"), 2, "", "Un texte est représenté par une chaîne de caractères.", "Série H3"),
                    QuizQuestion("qh3_10", QuestionType.QCM, "Où se trouvent les programmes et fichiers conservés durablement ?", listOf("Dans la RAM", "Dans les registres", "Sur le disque SSD ou HDD", "Dans le câble VGA"), 2, "", "Le stockage secondaire SSD/HDD est non volatil.", "Série H3")
                )
            )
        ),
        AcademyCourse(
            id = "school_h4_base",
            title = "Série H4 — Maintenance, Programmation Structurée & Réseaux",
            department = Department.H4,
            level = CourseLevel.H4,
            subjectCategory = "Série H4 (Congo-Brazzaville)",
            durationMinutes = 55,
            summary = "Espace dédié à la série H4 : consolidation maintenance matérielle/logicielle, programmation C/Algorithmique, réseaux locaux IPv4 et préparation TD/TP.",
            introduction = "En série H4 (Congo-Brazzaville), la formation technique monte en puissance : montage et diagnostic de PC, programmation structurée (Algorithmique et Langage C), adressage réseau local IPv4 et administration système de base. Ce module coordonne vos révisions interdisciplinaires et vos fiches TD/TP.",
            objectives = listOf(
                "Diagnostiquer les pannes matérielles et logicielles courantes (POST, RAM, OS, pilotes).",
                "Écrire des programmes structurés en C avec tableaux, fonctions et pointeurs simples.",
                "Calculer des adresses réseau IPv4 (/24, /25, /26) et sertir un câble RJ45 T568B.",
                "Relier matières générales (Mathématiques binaires/hexadécimales, Anglais technique) aux TP."
            ),
            prerequisites = listOf("Acquis de série H3 ou bases en architecture PC et algorithmique."),
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Blocs Techniques H4 : Maintenance, Code C & Réseaux",
                    overview = "Feuille de route technique et passerelles vers les cours complets de l'académie.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Maintenance & Systèmes d'Exploitation en H4",
                            beginnerExplanation = "Savoir monter une configuration complète, préparer une clé USB bootable UEFI/GPT et résoudre une panne d'écran noir ou de pilote.",
                            proDeepDive = "Travaillez directement les cours 'Montage PC', 'Écran Noir / No POST' et 'Installation complète Windows 10/11' du département Maintenance et OS."
                        ),
                        CourseSubChapter(
                            title = "1.2 Programmation C & Adressage IPv4",
                            beginnerExplanation = "Passer du pseudo-code au compilateur GCC (tableaux, fonctions) et maîtriser le binaire pour découper un sous-réseau IPv4.",
                            proDeepDive = "Utilisez le simulateur IPv4 dans l'onglet Laboratoire pour vérifier instantanément vos calculs de masque, adresse réseau et plage d'hôtes.",
                            warning = "Important : Les coefficients et libellés officiels doivent être confirmés par l'administration depuis les arrêtés officiels."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Organisation de l'espace H4",
                    body = "La série H4 renforce la pratique technique : Maintenance matérielle et logicielle, Algorithmique et Langage C, Fondamentaux des Réseaux et Systèmes d'Exploitation, ainsi que les matières générales.",
                    keyPoints = listOf(
                        "Bloc 1 : Maintenance informatique & Dépannage",
                        "Bloc 2 : Programmation structurée & Algorithmique",
                        "Bloc 3 : Réseaux locaux & Adressage IP",
                        "Bloc 4 : Matières générales & Évaluations"
                    ),
                    warning = "Important : Les coefficients et libellés officiels doivent être confirmés par l'administration depuis les arrêtés officiels."
                )
            ),
            toolsRequired = listOf("Compilateur GCC", "Simulateur Cisco Packet Tracer ou Laboratoire JIA", "Pince à sertir RJ45 et multimètre (atelier)"),
            procedures = listOf(
                CourseProcedure(1, "Planifier ses révisions hebdomadaires", "Alternez 1 cours Maintenance, 1 cours C/Algo et 1 TD Réseaux IPv4 chaque semaine."),
                CourseProcedure(2, "S'exercer sur les simulateurs", "Utilisez les simulateurs PC, IPv4 et Terminal Linux de l'onglet Laboratoire.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Confondre adresse réseau et premier hôte", "Erreur fréquente en contrôle IPv4.", "Attribution de .0 comme IP machine sur un /24.", "Sur 192.168.1.0/24, .0 est le réseau, .255 est le broadcast ; les hôtes vont de .1 à .254.")
            ),
            courseSummary = "La série H4 développe l'autonomie technique en maintenance PC, programmation structurée C et réseaux IPv4 grâce à l'alternance entre théorie, TD et laboratoire.",
            courseGlossary = listOf(
                GlossaryTerm("POST", "Maintenance H4", "Power-On Self-Test : auto-test matériel exécuté par le BIOS/UEFI au démarrage."),
                GlossaryTerm("Masque de sous-réseau", "Réseaux H4", "Nombre 32 bits séparant la partie réseau de la partie hôte d'une adresse IPv4.")
            ),
            practicalExercise = PracticalExercise(
                title = "TD Série H4 : Conversion binaire IPv4 & boucle C",
                scenario = "Convertissez 192.168.10.0/26 en masque décimal pointé (nombre d'hôtes utiles par sous-réseau) puis écrivez une boucle C affichant les multiples de 3 entre 1 et 30.",
                tasks = listOf("Calculer 255.255.255.192 et 2^6 - 2 = 62 hôtes.", "Écrire for(int i=3; i<=30; i+=3) printf(\"%d \", i);."),
                detailedSolution = "/26 = 26 bits à 1 -> dernier octet 11000000 = 192 -> 255.255.255.192 -> 62 hôtes.\nEn C : for (int i = 3; i <= 30; i += 3) printf(\"%d \", i);"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_school_h4",
                title = "Quiz d'entraînement Série H4 (10 questions)",
                department = Department.H4,
                level = CourseLevel.H4,
                timeLimitMinutes = 14,
                questions = listOf(
                    QuizQuestion("qh4_1", QuestionType.QCM, "En langage C, quel opérateur donne l'adresse d'une variable pour scanf ?", listOf("*", "&", "->", "::"), 1, "", "& transmet l'adresse mémoire.", "Série H4"),
                    QuizQuestion("qh4_2", QuestionType.QCM, "Combien d'adresses hôtes utilisables offre un sous-réseau /24 ?", listOf("256", "254", "255", "128"), 1, "", "2^8 - 2 = 254 (on exclut réseau et broadcast).", "Série H4"),
                    QuizQuestion("qh4_3", QuestionType.QCM, "Quel schéma de partitionnement est requis par UEFI pour démarrer Windows 11 ?", listOf("MBR", "GPT", "FAT16", "EXT2"), 1, "", "UEFI standard impose le format de partition GPT.", "Série H4"),
                    QuizQuestion("qh4_4", QuestionType.QCM, "Quelle norme de câblage RJ45 commence par Blanc-Orange / Orange ?", listOf("T568A", "T568B", "RS-232", "IEEE 802.11"), 1, "", "T568B place Blanc-Orange en broche 1 et Orange en broche 2.", "Série H4"),
                    QuizQuestion("qh4_5", QuestionType.QCM, "En décimal, que vaut l'octet binaire 11000000 ?", listOf("128", "192", "224", "240"), 1, "", "128 + 64 = 192.", "Série H4"),
                    QuizQuestion("qh4_6", QuestionType.QCM, "Quel outil Windows inspecte les erreurs matérielles ou pilotes manquants (triangle jaune) ?", listOf("Bloc-notes", "Gestionnaire de périphériques", "Calculatrice", "Paint"), 1, "", "devmgmt.msc affiche l'état et les pilotes de chaque matériel.", "Série H4"),
                    QuizQuestion("qh4_7", QuestionType.VRAI_FAUX, "Une carte SSD NVMe M.2 communique via le bus PCIe et est plus rapide qu'un SSD SATA.", listOf("Vrai", "Faux"), 0, "", "NVMe sur PCIe dépasse largement le plafond 6 Gbps du SATA III.", "Série H4"),
                    QuizQuestion("qh4_8", QuestionType.QCM, "En C, quel caractère termine une chaîne de caractères ?", listOf("'\\n'", "'\\0'", "'\\t'", "EOF"), 1, "", "Le caractère nul '\\0' marque la fin de la chaîne.", "Série H4"),
                    QuizQuestion("qh4_9", QuestionType.QCM, "Quelle commande affiche l'adresse IP et la passerelle par défaut sous Windows ?", listOf("ipconfig", "dir", "format", "cls"), 0, "", "ipconfig (ou ipconfig /all) liste les interfaces réseau.", "Série H4"),
                    QuizQuestion("qh4_10", QuestionType.QCM, "Quel composant abaisse la température du CPU avec de la pâte thermique ?", listOf("L'alimentation", "Le ventirad / dissipateur", "Le lecteur optique", "La pile CMOS"), 1, "", "La pâte thermique comble les micro-aspérités entre CPU et ventirad.", "Série H4")
                )
            )
        ),
        AcademyCourse(
            id = "school_h5_base",
            title = "Série H5 — Systèmes, Réseaux Avancés, Code & Projets Finaux",
            department = Department.H5,
            level = CourseLevel.H5,
            subjectCategory = "Série H5 (Congo-Brazzaville)",
            durationMinutes = 60,
            summary = "Espace dédié à la série H5 : préparation aux examens terminaux, administration Windows/Linux, Cisco VLAN/Routage, C/Python/Web et cybersécurité.",
            introduction = "La classe terminale H5 synthétise l'ensemble des compétences d'un technicien supérieur junior en informatique : administration avancée Windows & Linux, segmentation réseau Cisco (VLAN, Trunk 802.1Q, routage), développement structuré et objet (C avancé, Python, HTML/CSS/JS), et sécurisation des systèmes.",
            objectives = listOf(
                "Déployer et administrer des postes et serveurs Windows 11 / Linux (permissions, services systemd).",
                "Configurer des réseaux segmentés (VLAN, OSPF/routage statique, ACL) sous Cisco Packet Tracer.",
                "Concevoir des projets complets en C (mémoire/fichiers), Python (POO/JSON) et Web.",
                "Réussir les examens blancs chronométrés et soutenir des projets techniques rigoureux."
            ),
            prerequisites = listOf("Programme technique de séries H3 et H4."),
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Synthèse d'examen H5 : Architecture Systèmes, Réseaux & Code",
                    overview = "Maîtriser les épreuves pratiques et théoriques de fin de cycle.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Préparation transversale Systèmes, Cisco & Cybersécurité",
                            beginnerExplanation = "Savoir passer de l'installation Linux/Windows à la configuration d'un switch Cisco et à la sécurisation SSH/Pare-feu.",
                            proDeepDive = "Référez-vous aux cours de niveau Avancé des départements OS, Réseaux Cisco et Cybersécurité pour maîtriser PowerShell, systemd, Router-on-a-Stick 802.1Q et la règle de sauvegarde 3-2-1."
                        ),
                        CourseSubChapter(
                            title = "1.2 Préparation Projets & Examens Blancs",
                            beginnerExplanation = "Utilisez l'onglet Quiz & Certifs pour passer les examens blancs chronométrés et identifiez vos points faibles grâce à l'analyse JIA AI.",
                            proDeepDive = "Chaque module complémentaire validé par l'équipe pédagogique via le panneau Admin apparaît automatiquement dans cet espace.",
                            warning = "Important : Vérifiez toujours le programme officiel de votre établissement ou de l'arrêté ministériel en vigueur."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Organisation de l'espace H5",
                    body = "La série H5 prépare aux examens terminaux et à l'insertion technique : Administration Windows/Linux, Routage/VLAN Packet Tracer, Programmation avancée (C, Python, Web, Bases de données), Sécurité informatique et Matières générales.",
                    keyPoints = listOf(
                        "Travaux Dirigés & Travaux Pratiques de synthèse",
                        "Examens blancs chronométrés dans l'onglet Quiz",
                        "Modules administrables en temps réel par l'équipe pédagogique"
                    ),
                    warning = "Important : Vérifiez toujours le programme officiel de votre établissement ou de l'arrêté ministériel en vigueur."
                )
            ),
            toolsRequired = listOf("Cisco Packet Tracer / Simulateur Cisco JIA", "GCC / Python 3 / VS Code", "Machine virtuelle Ubuntu / Windows 11"),
            procedures = listOf(
                CourseProcedure(1, "Réaliser les TP de synthèse", "Validez au moins 1 TP de chaque département dans l'onglet Laboratoire."),
                CourseProcedure(2, "Passer les examens blancs", "Enchaînez les quiz Avancés avec chronomètre dans Quiz & Certifs.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Oublier copy running-config startup-config sur Cisco", "La configuration disparaît au redémarrage de l'équipement.", "running-config est uniquement en RAM.", "Sauvegardez systématiquement en NVRAM avec write memory ou copy run start.")
            ),
            courseSummary = "La série H5 consolide l'expertise pratique en maintenance avancée, systèmes Windows/Linux, routage/VLAN Cisco, programmation C/Python/Web et cybersécurité défensive.",
            courseGlossary = listOf(
                GlossaryTerm("VLAN Trunk (802.1Q)", "Réseaux H5", "Lien transportant le trafic étiqueté de plusieurs VLAN entre switchs ou vers un routeur."),
                GlossaryTerm("systemd", "Linux H5", "Gestionnaire d'initialisation et de services standard sur Linux moderne.")
            ),
            practicalExercise = PracticalExercise(
                title = "Projet de synthèse Série H5 : Mini-infrastructure complète",
                scenario = "Concevez l'architecture d'un cyber-centre pédagogique de 20 postes : séparation VLAN 10 (Étudiants) et VLAN 20 (Admin), serveur Linux hébergeant une page HTML5/CSS3 locale et stratégie de sauvegarde 3-2-1.",
                tasks = listOf("Attribuer deux sous-réseaux /26 distincts.", "Rédiger les commandes Cisco VLAN 10/20 + port Trunk.", "Appliquer chmod 750 / 640 sur le dossier web Linux."),
                detailedSolution = "VLAN 10: 192.168.10.0/26 | VLAN 20: 192.168.10.64/26.\nSwitch(config)# vlan 10 / 20 ; interface g0/1 -> switchport mode trunk.\nLinux: chmod 750 /var/www/app && systemctl enable --now nginx."
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_school_h5",
                title = "Quiz Examen Blanc Série H5 (10 questions)",
                department = Department.H5,
                level = CourseLevel.H5,
                timeLimitMinutes = 15,
                questions = listOf(
                    QuizQuestion("qh5_1", QuestionType.QCM, "Quel protocole étiquette les trames de plusieurs VLAN sur un port Trunk Cisco ?", listOf("ARP", "IEEE 802.1Q", "DHCP", "ICMP"), 1, "", "802.1Q insère une balise de 4 octets identifiant le VLAN ID.", "Série H5"),
                    QuizQuestion("qh5_2", QuestionType.QCM, "Sous Linux, que signifie chmod 750 script.sh ?", listOf("rwxr-x--- (rwx proprio, r-x groupe, rien autres)", "rwxrwxrwx", "rw-r--r--", "r--r--r--"), 0, "", "7=rwx (4+2+1), 5=r-x (4+1), 0=---.", "Série H5"),
                    QuizQuestion("qh5_3", QuestionType.QCM, "En langage C, quelle fonction libère la mémoire allouée par malloc() ?", listOf("delete()", "free()", "clear()", "malloc(0)"), 1, "", "free(ptr) restitue le bloc au Tas (Heap).", "Série H5"),
                    QuizQuestion("qh5_4", QuestionType.QCM, "Quelle commande Cisco sauvegarde la configuration active en NVRAM ?", listOf("save all", "copy running-config startup-config", "commit flash", "show run"), 1, "", "copy running-config startup-config (ou wr) évite la perte au reboot.", "Série H5"),
                    QuizQuestion("qh5_5", QuestionType.QCM, "Quel service Linux redémarre nginx via systemd ?", listOf("service restart", "sudo systemctl restart nginx", "apt restart nginx", "chmod nginx"), 1, "", "systemctl gère les unités de service systemd.", "Série H5"),
                    QuizQuestion("qh5_6", QuestionType.QCM, "Que représente la règle de sauvegarde 3-2-1 ?", listOf("3 mots de passe", "3 copies, sur 2 supports différents, dont 1 hors site", "3 disques RAID 0", "1 copie par semaine"), 1, "", "La règle 3-2-1 protège contre panne matérielle, vol et sinistre.", "Série H5"),
                    QuizQuestion("qh5_7", QuestionType.QCM, "Quel port TCP utilise par défaut le protocole sécurisé SSH ?", listOf("21", "22", "23", "80"), 1, "", "SSH écoute par défaut sur TCP 22 (contre 23 en clair pour Telnet).", "Série H5"),
                    QuizQuestion("qh5_8", QuestionType.QCM, "En Python, quel gestionnaire garantit la fermeture automatique d'un fichier ouvert ?", listOf("try open", "with open(...) as f:", "using file", "for open"), 1, "", "with open(...) invoque __exit__ même en cas d'exception.", "Série H5"),
                    QuizQuestion("qh5_9", QuestionType.QCM, "Quel enchaînement de commandes Windows répare l'image système puis les fichiers corrompus ?", listOf("ipconfig puis ping", "DISM /RestoreHealth puis sfc /scannow", "format puis chkdsk", "diskpart clean"), 1, "", "DISM restaure le magasin de composants avant sfc /scannow.", "Série H5"),
                    QuizQuestion("qh5_10", QuestionType.QCM, "En JavaScript, pourquoi utiliser element.textContent au lieu d'innerHTML sur une donnée utilisateur ?", listOf("Pour centrer le texte", "Pour empêcher les injections de scripts XSS", "Pour accélérer le CSS", "Pour envoyer en POST"), 1, "", "textContent échappe automatiquement les balises HTML.", "Série H5")
                )
            )
        )
    )
    }

    val courses: List<AcademyCourse> by lazy {
        ProgrammingCCourses.courses +
            ProgrammingPythonCourses.courses +
            ProgrammingWebCourses.courses +
            otherCourses
    }
}
