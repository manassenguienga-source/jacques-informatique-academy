package com.example.data.curriculum

import com.example.domain.model.AcademyCourse
import com.example.domain.model.CodeExample
import com.example.domain.model.CodeLineExplanation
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

object ProgrammingWebCourses {
    val courses: List<AcademyCourse> by lazy {
        listOf(
        AcademyCourse(
            id = "prog_html_debutant",
            title = "HTML5 (Débutant) : Sémantique, Liens, Médias & Formulaires",
            department = Department.PROGRAMMATION,
            level = CourseLevel.DEBUTANT,
            subjectCategory = "HTML & CSS",
            durationMinutes = 50,
            summary = "Construire des pages web propres et accessibles : structure DOCTYPE, balises sémantiques (<header>, <main>, <article>), tableaux et formulaires HTML5.",
            introduction = "Tout site ou application web commence par le HTML (HyperText Markup Language). Au-delà d'afficher du texte, le HTML5 moderne structure sémantiquement l'information pour les navigateurs, le référencement (SEO) et l'accessibilité (lecteurs d'écran).",
            objectives = listOf(
                "Écrire le squelette HTML5 valide d'une page avec métadonnées UTF-8 et viewport.",
                "Choisir les balises sémantiques adaptées plutôt que d'abuser de <div>.",
                "Créer des liens hypertextes, images accessibles (alt), listes et tableaux structurés.",
                "Construire un formulaire complet avec validation HTML5 native (required, type='email')."
            ),
            prerequisites = listOf(
                "Savoir naviguer sur le web et éditer un fichier texte."
            ),
            diagramType = CourseDiagramType.WEB_BOX_MODEL,
            diagramCaption = "Chaque balise HTML génère une boîte DOM qui recevra ensuite ses marges et dimensions CSS.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Anatomie HTML5 & Balises Sémantiques",
                    overview = "Donner du sens au contenu dès le balisage.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 <!DOCTYPE html>, <head> et <meta viewport>",
                            beginnerExplanation = "<!DOCTYPE html> dit au navigateur d'utiliser HTML5 moderne. <head> contient les réglages invisibles (titre d'onglet, encodage UTF-8 pour les accents) ; <body> contient ce qu'on voit à l'écran.",
                            proDeepDive = "La balise <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"> est indispensable : sans elle, un smartphone simule une largeur de 980px et rend le texte minuscule. <html lang=\"fr\"> aide les lecteurs d'écran à choisir la bonne prononciation.",
                            commandOrCode = "<!DOCTYPE html>\n<html lang=\"fr\">\n<head>\n  <meta charset=\"UTF-8\">\n  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n  <title>Jacques Informatique Academy</title>\n</head>"
                        ),
                        CourseSubChapter(
                            title = "1.2 Sémantique : <header>, <nav>, <main>, <section>, <footer>",
                            beginnerExplanation = "Au lieu de tout mettre dans des boîtes anonymes <div>, on nomme chaque zone selon son rôle : en-tête (<header>), menu (<nav>), contenu principal (<main>), pied de page (<footer>).",
                            proDeepDive = "N'utilisez qu'un seul <main> visible par page et respectez la hiérarchie des titres <h1> -> <h2> -> <h3> sans sauter de niveau. Pour les images, renseignez toujours alt='...' (vide alt=\"\" uniquement si l'image est purement décorative)."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Tableaux, Liens & Formulaires interactifs",
                    overview = "Relier les pages, organiser des données et collecter les saisies.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Liens <a>, Images <img> et Tableaux <table>",
                            beginnerExplanation = "<a href='...'> crée un lien cliquable. <img src='...' alt='...'> affiche une image. <table> avec <thead>, <tbody>, <tr> et <th>/<td> présente des données tabulaires.",
                            proDeepDive = "Lorsqu'un lien externe s'ouvre dans un nouvel onglet (target=\"_blank\"), ajoutez toujours rel=\"noopener noreferrer\" pour empêcher l'onglet cible d'accéder à window.opener (faille Tabnabbing).",
                            warning = "N'utilisez jamais <table> pour faire la mise en page globale du site ; utilisez CSS Flexbox ou Grid."
                        ),
                        CourseSubChapter(
                            title = "2.2 Formulaires accessibles : <label>, <input>, validation native",
                            beginnerExplanation = "Chaque champ <input> doit être relié à un <label for='id'> pour que l'utilisateur sache quoi taper et puisse cliquer sur l'étiquette.",
                            proDeepDive = "HTML5 valide automatiquement type='email', type='number', min/max, minlength, pattern et required avant même l'envoi réseau. Utilisez method='POST' dès que des mots de passe ou données sensibles sont envoyés (jamais GET qui expose dans l'URL)."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Sémantique et Accessibilité HTML5",
                    body = "Un bon HTML sépare clairement le fond (structure sémantique) de la forme (CSS), relie chaque champ à son <label> et précise toujours alt sur les images.",
                    keyPoints = listOf("<meta charset='UTF-8'> + viewport", "<header>, <nav>, <main>, <footer>", "<label for='...'> obligatoire")
                )
            ),
            codeExample = CodeExample(
                title = "Page d'inscription sémantique HTML5",
                language = "HTML",
                lines = listOf(
                    CodeLineExplanation(1, "<main>", "Définit la zone principale unique du document."),
                    CodeLineExplanation(2, "  <h1>Inscription Académie</h1>", "Titre principal de niveau 1."),
                    CodeLineExplanation(3, "  <form action=\"/inscription\" method=\"POST\">", "Formulaire envoyé en POST sans exposer les données dans l'URL."),
                    CodeLineExplanation(4, "    <label for=\"email\">Adresse e-mail :</label>", "Étiquette liée à l'input par l'attribut for=\"email\"."),
                    CodeLineExplanation(5, "    <input id=\"email\" name=\"email\" type=\"email\" required>", "Champ e-mail obligatoire avec validation native."),
                    CodeLineExplanation(6, "    <button type=\"submit\">Créer mon compte</button>", "Bouton soumettant le formulaire."),
                    CodeLineExplanation(7, "  </form>", "Ferme le formulaire."),
                    CodeLineExplanation(8, "</main>", "Ferme la section principale.")
                )
            ),
            toolsRequired = listOf("Navigateur moderne (Chrome, Firefox, Edge) avec DevTools (F12)", "VS Code avec extension Live Server"),
            procedures = listOf(
                CourseProcedure(1, "Créer index.html", "Dans VS Code, tapez ! puis Entrée (Emmet) pour générer le squelette HTML5 complet."),
                CourseProcedure(2, "Inspecter le DOM avec F12", "Ouvrez les DevTools du navigateur pour vérifier la structure des balises."),
                CourseProcedure(3, "Valider le code", "Passez votre HTML sur validator.w3.org pour vérifier zéro erreur de fermeture.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Accents affichés en caractères bizarres (Ã©)", "Les mots français sont illisibles.", "Oubli de <meta charset=\"UTF-8\"> dans le <head>.", "Ajoutez <meta charset=\"UTF-8\"> en première ligne de <head>."),
                CourseErrorSolution("Image cassée avec icône déchirée", "L'image ne s'affiche pas.", "Chemin relatif erroné ou casse (majuscule/minuscule) différente sur Linux.", "Vérifiez le chemin exact (ex: images/logo.png) et respectez la casse.")
            ),
            courseSummary = "HTML5 fournit le squelette sémantique et accessible du Web grâce aux balises structurantes (<main>, <nav>, <article>), aux médias dotés d'attributs alt et aux formulaires validés nativement.",
            courseGlossary = listOf(
                GlossaryTerm("DOM", "Web", "Document Object Model : représentation en arbre des balises HTML créée par le navigateur."),
                GlossaryTerm("Balise sémantique", "HTML5", "Balise décrivant le sens de son contenu (<article>, <nav>) plutôt que son apparence.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP HTML5 : Fiche de présentation étudiant + Formulaire de contact",
                scenario = "Créez une page HTML5 valide contenant un <header> avec menu <nav> (3 liens), un <main> avec votre biographie, un tableau de vos 3 matières favorites et un formulaire de contact (nom, email, message).",
                tasks = listOf("Respecter DOCTYPE, lang='fr', charset UTF-8.", "Associer chaque input à un <label for='...'>.", "Vérifier l'ouverture dans le navigateur."),
                detailedSolution = "<!DOCTYPE html><html lang=\"fr\"><head><meta charset=\"UTF-8\"><title>Profil</title></head><body><header><nav><a href=\"#bio\">Bio</a></nav></header><main><section id=\"bio\"><h1>Mon Profil</h1></section><form><label for=\"m\">Email</label><input id=\"m\" type=\"email\" required><button type=\"submit\">Envoyer</button></form></main></body></html>"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_html_debutant",
                title = "Quiz HTML5 Débutant (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.DEBUTANT,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("qht1", QuestionType.QCM, "Quelle déclaration doit figurer en toute première ligne d'un fichier HTML5 ?", listOf("<html5>", "<!DOCTYPE html>", "<meta html5>", "<?xml version='5'?>"), 1, "", "<!DOCTYPE html> active le mode standard HTML5.", "HTML5"),
                    QuizQuestion("qht2", QuestionType.QCM, "Quel attribut fournit une description textuelle d'une image pour les lecteurs d'écran ?", listOf("title", "desc", "alt", "caption"), 2, "", "L'attribut alt est essentiel pour l'accessibilité et en cas d'image non chargée.", "HTML5"),
                    QuizQuestion("qht3", QuestionType.QCM, "Quelle balise doit encadrer le contenu principal unique d'une page ?", listOf("<div id='content'>", "<main>", "<center>", "<body-main>"), 1, "", "<main> identifie le contenu central unique du document.", "HTML5"),
                    QuizQuestion("qht4", QuestionType.QCM, "Comment relie-t-on un <label> à son champ <input id=\"ville\"> ?", listOf("name=\"ville\"", "for=\"ville\"", "link=\"ville\"", "target=\"ville\""), 1, "", "L'attribut for du label doit correspondre à l'id de l'input.", "HTML5"),
                    QuizQuestion("qht5", QuestionType.QCM, "Quel type d'input vérifie nativement la présence d'un format e-mail ?", listOf("type=\"text\"", "type=\"mail\"", "type=\"email\"", "type=\"address\""), 2, "", "type=\"email\" déclenche la validation intégrée du navigateur.", "HTML5"),
                    QuizQuestion("qht6", QuestionType.VRAI_FAUX, "La balise <a> crée un lien hypertexte grâce à son attribut href.", listOf("Vrai", "Faux"), 0, "", "<a href='url'>Texte</a> définit la destination du lien.", "HTML5"),
                    QuizQuestion("qht7", QuestionType.QCM, "Pourquoi ajouter <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"> ?", listOf("Pour charger Google Fonts", "Pour adapter l'échelle de la page sur mobile", "Pour activer JavaScript", "Pour bloquer le zoom"), 1, "", "Sans viewport, les mobiles dézooment une page desktop virtuelle.", "HTML5"),
                    QuizQuestion("qht8", QuestionType.QCM, "Quelle méthode de formulaire utiliser pour envoyer un mot de passe ?", listOf("GET", "POST", "HEAD", "LINK"), 1, "", "POST place les champs dans le corps HTTP et non en clair dans l'URL.", "HTML5"),
                    QuizQuestion("qht9", QuestionType.QCM, "Quelle balise représente une ligne dans un tableau HTML ?", listOf("<td>", "<th>", "<tr>", "<table>"), 2, "", "<tr> (Table Row) définit une ligne ; <td>/<th> les cellules.", "HTML5"),
                    QuizQuestion("qht10", QuestionType.QCM, "Combien de balises <h1> principales devrait-on idéalement utiliser par page ?", listOf("Zéro", "Une seule pour le titre principal", "Autant que de paragraphes", "Dix minimum"), 1, "", "Un seul <h1> structure clairement la hiérarchie documentaire.", "HTML5")
                )
            )
        ),
        AcademyCourse(
            id = "prog_web",
            title = "CSS3 (Intermédiaire) : Box Model, Flexbox, CSS Grid & Responsive",
            department = Department.PROGRAMMATION,
            level = CourseLevel.INTERMEDIAIRE,
            subjectCategory = "HTML & CSS",
            durationMinutes = 60,
            summary = "Maîtriser la mise en page moderne : sélecteurs et spécificité, Box Model (box-sizing: border-box), Flexbox 1D, CSS Grid 2D et Media Queries Responsive.",
            introduction = "Le CSS (Cascading Style Sheets) transforme un squelette HTML brut en interface professionnelle fluide sur smartphone, tablette et grand écran. Ce cours couvre la cascade, le modèle de boîte exact et les deux moteurs de mise en page modernes : Flexbox et CSS Grid.",
            objectives = listOf(
                "Maîtriser la priorité des sélecteurs (spécificité) et éviter !important.",
                "Comprendre le Box Model (margin, border, padding, content) avec box-sizing: border-box.",
                "Aligner barres de navigation et cartes avec Flexbox (display: flex).",
                "Construire des grilles responsives sans calcul complexe grâce à CSS Grid et @media."
            ),
            prerequisites = listOf("Bases HTML5 (balises, classes class='...', identifiants id='...')."),
            diagramType = CourseDiagramType.WEB_BOX_MODEL,
            diagramCaption = "Modèle de boîte CSS : Content interne -> Padding -> Border -> Margin externe.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Cascade, Spécificité & Box Model",
                    overview = "Comprendre pourquoi une règle CSS gagne et comment les boîtes sont dimensionnées.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Sélecteurs, Spécificité et Variables CSS",
                            beginnerExplanation = "Un sélecteur cible des balises (p), une classe (.carte) ou un identifiant unique (#menu). Les classes sont réutilisables partout et restent la norme en CSS moderne.",
                            proDeepDive = "Poids de spécificité (a, b, c) : #id vaut (1,0,0), .classe/:hover vaut (0,1,0), balise vaut (0,0,1). Utilisez des Custom Properties dans :root (--primary: #1E88E5;) pour centraliser votre thème et faciliter le mode sombre.",
                            commandOrCode = ":root { --accent: #00E5FF; }\n.btn { background: var(--accent); padding: 12px 20px; }"
                        ),
                        CourseSubChapter(
                            title = "1.2 Box Model et box-sizing: border-box",
                            beginnerExplanation = "Chaque élément HTML possède un contenu, un espacement intérieur (padding), une bordure (border) et une marge extérieure (margin).",
                            proDeepDive = "Par défaut (content-box), ajouter padding: 20px agrandit la largeur totale au-delà de width: 300px, cassant les grilles. Appliquez toujours *, *::before, *::after { box-sizing: border-box; } afin que width inclue padding et border.",
                            warning = "Évitez !important qui brise la maintenabilité ; ajustez plutôt la spécificité de vos classes."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Flexbox, CSS Grid & Responsive Design",
                    overview = "Adapter automatiquement l'interface du mobile 360px au bureau 4K.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Flexbox (1 dimension) : aligner et centrer proprement",
                            beginnerExplanation = "display: flex sur un conteneur place ses enfants côte à côte. justify-content aligne horizontalement, align-items aligne verticalement, et gap règle l'espace entre eux.",
                            proDeepDive = "flex-wrap: wrap permet le retour à la ligne automatique sur petit écran. flex: 1 1 250px indique qu'une carte grandit, rétrécit et vise une base de 250px.",
                            commandOrCode = ".navbar {\n  display: flex;\n  justify-content: space-between;\n  align-items: center;\n  gap: 16px;\n}"
                        ),
                        CourseSubChapter(
                            title = "2.2 CSS Grid (2 dimensions) & Approche Mobile-First",
                            beginnerExplanation = "CSS Grid découpe une page en lignes et colonnes simultanément. On écrit d'abord le style mobile (1 colonne), puis on élargit avec @media (min-width: 768px).",
                            proDeepDive = "grid-template-columns: repeat(auto-fit, minmax(260px, 1fr)); crée une grille 100% responsive de cartes sans même écrire une seule Media Query !",
                            concreteExample = "En Mobile-First, on privilégie min-width plutôt que max-width."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "CSS3 Moderne : Box Model, Flexbox & Grid",
                    body = "L'association box-sizing: border-box + variables CSS (:root) + Flexbox (1D) + Grid (2D) permet de bâtir n'importe quelle interface responsive proprement.",
                    keyPoints = listOf("box-sizing: border-box", "Flexbox pour menus et lignes", "Grid auto-fit minmax() pour grilles")
                )
            ),
            codeExample = CodeExample(
                title = "Grille de cartes Responsive CSS3 sans surcharge",
                language = "CSS",
                lines = listOf(
                    CodeLineExplanation(1, "*, *::before, *::after { box-sizing: border-box; }", "Inclut padding et border dans le calcul de width/height."),
                    CodeLineExplanation(2, ".grille-cours {", "Conteneur principal des cartes de formation."),
                    CodeLineExplanation(3, "  display: grid;", "Active le moteur CSS Grid."),
                    CodeLineExplanation(4, "  grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));", "Crée autant de colonnes d'au moins 260px que l'écran le permet."),
                    CodeLineExplanation(5, "  gap: 1.25rem;", "Espace uniforme entre toutes les cartes."),
                    CodeLineExplanation(6, "}", "Fin de .grille-cours."),
                    CodeLineExplanation(7, "@media (min-width: 768px) {", "Media Query Mobile-First pour tablettes et PC."),
                    CodeLineExplanation(8, "  .grille-cours { padding: 2rem; }", "Augmente la marge extérieure sur grands écrans."),
                    CodeLineExplanation(9, "}", "Fin de la règle responsive.")
                )
            ),
            toolsRequired = listOf("DevTools Navigateur (Inspecteur Flexbox / Grid intégré)", "VS Code"),
            procedures = listOf(
                CourseProcedure(1, "Lier la feuille CSS", "Ajoutez <link rel=\"stylesheet\" href=\"styles.css\"> dans <head>."),
                CourseProcedure(2, "Poser le reset Box Model", "Ajoutez *, *::before, *::after { box-sizing: border-box; } tout en haut."),
                CourseProcedure(3, "Tester en mode Responsive", "Dans DevTools (Ctrl+Shift+M), vérifiez le rendu à 360px, 768px et 1280px.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Un enfant Flex déborde sur mobile", "Barre de défilement horizontale indésirable.", "Oubli de flex-wrap: wrap ou largeur fixe en px trop grande (width: 600px).", "Utilisez max-width: 100%; et flex-wrap: wrap;."),
                CourseErrorSolution("Ma règle CSS ne s'applique pas", "Le style reste inchangé.", "Une autre règle a une spécificité plus élevée (ex: #id bat .classe).", "Inspectez l'élément avec F12 onglet Styles pour voir quelle règle surcharge.")
            ),
            courseSummary = "CSS3 contrôle la présentation via la spécificité, le Box Model (border-box), Flexbox pour les alignements unidimensionnels, CSS Grid pour les grilles 2D et les Media Queries Mobile-First.",
            courseGlossary = listOf(
                GlossaryTerm("Box Model", "CSS3", "Modèle définissant content, padding, border et margin autour de chaque élément."),
                GlossaryTerm("Flexbox", "CSS3", "Modèle de mise en page unidimensionnel idéal pour répartir l'espace sur un axe."),
                GlossaryTerm("CSS Grid", "CSS3", "Système de grille bidimensionnel gérant lignes et colonnes simultanément.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP CSS3 : Barre de navigation Flexbox + Grille de 4 cartes",
                scenario = "Stylez un <header> contenant un logo à gauche et 3 liens à droite centrés verticalement avec Flexbox, suivi d'une section .cards affichant 1 colonne sur mobile et 3 colonnes sur PC via CSS Grid.",
                tasks = listOf("Utiliser display: flex et justify-content: space-between.", "Appliquer box-sizing: border-box.", "Configurer grid-template-columns responsive."),
                detailedSolution = "header { display: flex; justify-content: space-between; align-items: center; padding: 16px; }\nnav { display: flex; gap: 16px; }\n.cards { display: grid; grid-template-columns: repeat(auto-fit, minmax(240px, 1fr)); gap: 16px; }"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_web",
                title = "Quiz CSS3 Intermédiaire (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.INTERMEDIAIRE,
                timeLimitMinutes = 14,
                questions = listOf(
                    QuizQuestion("qcss1", QuestionType.QCM, "Que fait box-sizing: border-box; ?", listOf("Supprime les bordures", "Inclut padding et border dans la largeur/hauteur déclarée", "Cache les marges négatives", "Centre le texte"), 1, "", "border-box empêche padding et border d'augmenter la taille finale.", "CSS3"),
                    QuizQuestion("qcss2", QuestionType.QCM, "En Flexbox (row), quelle propriété aligne les éléments sur l'axe vertical ?", listOf("justify-content", "align-items", "float", "text-align"), 1, "", "align-items gère l'axe transversal (vertical en flex-direction: row).", "CSS3"),
                    QuizQuestion("qcss3", QuestionType.QCM, "Lequel de ces sélecteurs possède la plus forte spécificité ?", listOf("div p", ".card", "#header", "*"), 2, "", "Un sélecteur d'ID (#header) surpasse classes et balises.", "CSS3"),
                    QuizQuestion("qcss4", QuestionType.QCM, "À quelle zone du Box Model correspond l'espace entre la bordure et le contenu interne ?", listOf("margin", "padding", "outline", "gap"), 1, "", "padding est la marge intérieure ; margin est la marge extérieure.", "CSS3"),
                    QuizQuestion("qcss5", QuestionType.QCM, "Quelle unité représente 1% de la largeur de la fenêtre d'affichage ?", listOf("em", "rem", "vw", "vh"), 2, "", "vw = Viewport Width ; vh = Viewport Height.", "CSS3"),
                    QuizQuestion("qcss6", QuestionType.QCM, "Comment déclare-t-on une variable CSS globale réutilisable ?", listOf("\$color: blue;", ":root { --color: blue; }", "var color = blue;", "@var color: blue;"), 1, "", "Les Custom Properties commencent par -- dans :root et s'appellent via var(--color).", "CSS3"),
                    QuizQuestion("qcss7", QuestionType.QCM, "Que permet flex-wrap: wrap; ?", listOf("D'inverser l'ordre des éléments", "De renvoyer à la ligne les éléments quand la largeur manque", "De masquer les débordements", "De passer en Grid"), 1, "", "flex-wrap autorise le passage sur plusieurs lignes.", "CSS3"),
                    QuizQuestion("qcss8", QuestionType.QCM, "En approche Mobile-First, quelle condition utilise-t-on dans @media ?", listOf("max-width", "min-width", "min-height", "device-dpi"), 1, "", "On stylise le mobile par défaut puis on ajoute min-width pour écrans plus larges.", "CSS3"),
                    QuizQuestion("qcss9", QuestionType.VRAI_FAUX, "CSS Grid permet de contrôler simultanément les lignes et les colonnes.", listOf("Vrai", "Faux"), 0, "", "Grid est conçu pour les dispositions bidimensionnelles.", "CSS3"),
                    QuizQuestion("qcss10", QuestionType.QCM, "Quelle propriété CSS crée un espace propre uniquement ENTRE les enfants Flex/Grid ?", listOf("margin", "padding", "gap", "spacing"), 2, "", "gap espace les enfants sans ajouter de marge aux bords externes.", "CSS3")
                )
            )
        ),
        AcademyCourse(
            id = "prog_web_avance",
            title = "Web Avancé : CSS Animations, JavaScript DOM, Événements & Fetch API",
            department = Department.PROGRAMMATION,
            level = CourseLevel.AVANCE,
            subjectCategory = "HTML & CSS",
            durationMinutes = 65,
            summary = "Rendez vos interfaces vivantes : transitions/keyframes CSS GPU, manipulation du DOM JavaScript, événements, LocalStorage et appels API Fetch async/await.",
            introduction = "Un site statique devient une véritable application web grâce au trio CSS avancé + JavaScript ES6+ + API HTTP. Vous apprendrez à animer sans saccades, manipuler le DOM en toute sécurité (contre les failles XSS) et consommer des API JSON asynchrones avec fetch().",
            objectives = listOf(
                "Créer des transitions fluides (transform, opacity) et animations @keyframes en CSS.",
                "Sélectionner et modifier le DOM proprement avec querySelector et textContent.",
                "Gérer les événements utilisateur (click, submit, délégation d'événements) et LocalStorage.",
                "Consommer une API REST JSON avec fetch() et async/await + gestion d'erreurs."
            ),
            prerequisites = listOf("Bases HTML5 et CSS3 (sélecteurs, classes, Box Model)."),
            diagramType = CourseDiagramType.WEB_BOX_MODEL,
            diagramCaption = "Animations CSS performantes via transform/opacity sur le GPU sans déclencher de recalcul de Box Model (Reflow).",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Animations CSS performantes & Manipulation du DOM",
                    overview = "Fluidité visuelle et interactivité JavaScript sécurisée.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Transitions, @keyframes et accélération GPU",
                            beginnerExplanation = "transition adoucit un changement (ex: survol d'un bouton) ; @keyframes crée une animation en plusieurs étapes. Animer transform (déplacement/zoom) et opacity reste toujours fluide.",
                            proDeepDive = "Évitez d'animer width, height ou top/left qui forcent le navigateur à recalculer toute la géométrie (Layout Reflow) à chaque image. transform: translateY(-4px) et opacity s'exécutent uniquement sur le thread Compositeur GPU.",
                            commandOrCode = ".card { transition: transform 0.2s ease, box-shadow 0.2s ease; }\n.card:hover { transform: translateY(-4px); }"
                        ),
                        CourseSubChapter(
                            title = "1.2 DOM, Événements et Sécurité XSS (textContent vs innerHTML)",
                            beginnerExplanation = "document.querySelector() attrape un élément HTML en JavaScript ; addEventListener('click', ...) réagit quand l'utilisateur clique dessus.",
                            proDeepDive = "N'injectez JAMAIS une saisie utilisateur avec innerHTML : un attaquant pourrait insérer <script>...</script> (faille XSS). Utilisez toujours element.textContent = valeur qui échappe automatiquement tout HTML.",
                            warning = "Toujours utiliser textContent plutôt que innerHTML pour afficher des données externes ou saisies."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Asynchronisme JS : Fetch API, JSON & Persistance",
                    overview = "Communiquer avec un serveur Back-End sans recharger la page.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 async / await, fetch() et vérification response.ok",
                            beginnerExplanation = "fetch(url) demande des données à un serveur en arrière-plan. await attend la réponse sans figer la page.",
                            proDeepDive = "Attention : fetch() ne rejette la Promesse qu'en cas de panne réseau ! Une erreur HTTP 404 ou 500 résout la promesse avec response.ok === false. Vérifiez toujours if (!res.ok) throw new Error(res.status); avant res.json().",
                            commandOrCode = "async function chargerCours() {\n  const res = await fetch('/api/cours');\n  if (!res.ok) throw new Error('HTTP ' + res.status);\n  return await res.json();\n}"
                        ),
                        CourseSubChapter(
                            title = "2.2 Sauvegarde locale avec localStorage",
                            beginnerExplanation = "localStorage mémorise des préférences simples dans le navigateur (comme le mode sombre) même si l'utilisateur ferme l'onglet.",
                            proDeepDive = "localStorage ne stocke que des chaînes : utilisez JSON.stringify() / JSON.parse() pour des objets. Ne stockez jamais de secrets ou tokens sensibles accessibles en JS dans localStorage (vulnérable au XSS)."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Interactivité Web & Fetch API",
                    body = "Combinez animations CSS GPU (transform/opacity), addEventListener + textContent anti-XSS et fetch() avec vérification de response.ok.",
                    keyPoints = listOf("Animer transform/opacity", "textContent anti-XSS", "if (!res.ok) throw Error")
                )
            ),
            codeExample = CodeExample(
                title = "Formulaire HTML + Validation JS & Chargement Fetch",
                language = "HTML / JS",
                lines = listOf(
                    CodeLineExplanation(1, "<form id=\"inscriptionForm\">", "Déclare un formulaire HTML identifié."),
                    CodeLineExplanation(2, "  <input type=\"email\" id=\"email\" required />", "Champ e-mail avec validation native obligatoire."),
                    CodeLineExplanation(3, "  <button type=\"submit\">Valider</button>", "Bouton de soumission."),
                    CodeLineExplanation(4, "</form><p id=\"msg\"></p>", "Zone de retour utilisateur."),
                    CodeLineExplanation(5, "<script>", "Début du bloc JavaScript."),
                    CodeLineExplanation(6, "document.getElementById('inscriptionForm').addEventListener('submit', (e) => {", "Écoute la soumission du formulaire."),
                    CodeLineExplanation(7, "  e.preventDefault();", "Empêche le rechargement complet de la page."),
                    CodeLineExplanation(8, "  const mail = document.getElementById('email').value.trim();", "Récupère et nettoie la saisie utilisateur."),
                    CodeLineExplanation(9, "  document.getElementById('msg').textContent = 'Prêt pour : ' + mail;", "Affiche le message sans risque XSS via textContent.")
                )
            ),
            toolsRequired = listOf("Navigateur DevTools (onglets Network & Console)", "VS Code + Live Server"),
            procedures = listOf(
                CourseProcedure(1, "Placer le script proprement", "Utilisez <script src=\"app.js\" defer></script> dans <head> pour exécuter après le parsing HTML."),
                CourseProcedure(2, "Vérifier les appels réseau", "Ouvrez F12 > Network pour inspecter le statut HTTP (200, 404, 500) et le JSON renvoyé."),
                CourseProcedure(3, "Encadrer fetch avec try/catch", "Affichez un message clair à l'utilisateur si le réseau est coupé.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("querySelector renvoie null au chargement", "Cannot read properties of null (reading 'addEventListener').", "Le script s'exécute avant que le navigateur n'ait lu le HTML.", "Ajoutez l'attribut defer sur <script src='...' defer>."),
                CourseErrorSolution("Erreur CORS dans la console", "Blocked by CORS policy.", "Le serveur distant n'autorise pas votre domaine/origine en navigateur.", "Configurez Access-Control-Allow-Origin côté API ou utilisez un serveur local (Live Server, pas file://).")
            ),
            courseSummary = "Le développement web avancé anime les interfaces via transform/opacity, pilote le DOM avec textContent et addEventListener(defer), persiste les préférences avec localStorage et communique avec les API via fetch() + async/await.",
            courseGlossary = listOf(
                GlossaryTerm("XSS (Cross-Site Scripting)", "Sécurité Web", "Injection de JavaScript malveillant via innerHTML non filtré."),
                GlossaryTerm("Fetch API", "JavaScript", "Interface moderne basée sur les Promesses pour effectuer des requêtes HTTP asynchrones.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP Web Avancé : Liste de tâches interactive sauvegardée en localStorage",
                scenario = "Créez une page avec un champ texte, un bouton Ajouter et une liste <ul>. Chaque ajout crée un <li> via document.createElement et textContent, sauvegarde le tableau en JSON dans localStorage et recharge la liste au démarrage.",
                tasks = listOf("Utiliser preventDefault() sur submit.", "Créer les <li> avec textContent (zéro innerHTML).", "Sauvegarder et restaurer via localStorage."),
                detailedSolution = "const list = JSON.parse(localStorage.getItem('tasks') || '[]');\nfunction render() { ul.innerHTML=''; list.forEach(t => { const li = document.createElement('li'); li.textContent = t; ul.appendChild(li); }); }\nform.addEventListener('submit', e => { e.preventDefault(); list.push(input.value.trim()); localStorage.setItem('tasks', JSON.stringify(list)); render(); });"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_web_avance",
                title = "Quiz Web Avancé (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.AVANCE,
                timeLimitMinutes = 14,
                questions = listOf(
                    QuizQuestion("qwa1", QuestionType.QCM, "Pourquoi préférer textContent à innerHTML pour afficher une saisie utilisateur ?", listOf("Il est plus coloré", "Il empêche l'exécution de scripts malveillants (faille XSS)", "Il traduit le texte", "Il sauvegarde en base"), 1, "", "textContent traite la chaîne comme du texte brut sans parser de balises.", "Web Avancé"),
                    QuizQuestion("qwa2", QuestionType.QCM, "Que fait e.preventDefault() lors d'un événement submit ?", listOf("Supprime le formulaire", "Empêche le rechargement par défaut de la page", "Vide tous les champs", "Ferme l'onglet"), 1, "", "Cela permet à JavaScript de traiter la soumission en asynchrone.", "Web Avancé"),
                    QuizQuestion("qwa3", QuestionType.QCM, "Quelles propriétés CSS animer en priorité pour rester fluide sur GPU ?", listOf("width et height", "margin et padding", "transform et opacity", "border et top"), 2, "", "transform et opacity évitent le recalcul complet du Layout.", "Web Avancé"),
                    QuizQuestion("qwa4", QuestionType.QCM, "Que fait l'attribut defer sur <script src='app.js' defer> ?", listOf("Bloque le CSS", "Télécharge en parallèle et exécute le script une fois le HTML analysé", "Désactive JavaScript", "Exécute le script en boucle"), 1, "", "defer garantit que tous les éléments DOM existent lors de l'exécution.", "Web Avancé"),
                    QuizQuestion("qwa5", QuestionType.VRAI_FAUX, "fetch() lève automatiquement une exception JavaScript sur une réponse HTTP 404.", listOf("Vrai", "Faux"), 1, "", "fetch() résout la promesse sur 404 ; il faut vérifier response.ok.", "Web Avancé"),
                    QuizQuestion("qwa6", QuestionType.QCM, "Quelle méthode transforme un tableau JS en chaîne pour localStorage ?", listOf("JSON.parse()", "JSON.stringify()", "Array.toText()", "Object.save()"), 1, "", "localStorage ne stocke que des chaînes ; stringify sérialise en texte JSON.", "Web Avancé"),
                    QuizQuestion("qwa7", QuestionType.QCM, "Quelle méthode sélectionne le premier élément correspondant à '.carte.active' ?", listOf("document.getById()", "document.querySelector('.carte.active')", "document.findAll()", "window.select()"), 1, "", "querySelector accepte n'importe quel sélecteur CSS.", "Web Avancé"),
                    QuizQuestion("qwa8", QuestionType.QCM, "Quelle instruction CSS définit les étapes intermédiaires d'une animation ?", listOf("@media", "@keyframes", "@import", "@animate"), 1, "", "@keyframes nom { 0% { ... } 100% { ... } } décrit l'animation.", "Web Avancé"),
                    QuizQuestion("qwa9", QuestionType.QCM, "Quel mot-clé doit figurer devant la définition d'une fonction utilisant await ?", listOf("defer", "promise", "async", "wait"), 2, "", "await n'est valide qu'à l'intérieur d'une fonction async (ou module ES).", "Web Avancé"),
                    QuizQuestion("qwa10", QuestionType.QCM, "Dans F12 (DevTools), quel onglet inspecte les requêtes fetch() et codes HTTP ?", listOf("Elements", "Network", "Application", "Memory"), 1, "", "L'onglet Network affiche chaque requête HTTP, ses en-têtes et son corps.", "Web Avancé")
                )
            )
        )
    )
    }
}
