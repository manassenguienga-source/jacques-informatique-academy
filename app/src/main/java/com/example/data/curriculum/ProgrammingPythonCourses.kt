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

object ProgrammingPythonCourses {
    val courses: List<AcademyCourse> by lazy {
        listOf(
        AcademyCourse(
            id = "prog_python",
            title = "Python (Débutant) : Syntaxe, Collections, Boucles & Fonctions",
            department = Department.PROGRAMMATION,
            level = CourseLevel.DEBUTANT,
            subjectCategory = "Python",
            durationMinutes = 50,
            summary = "Maîtrisez les bases de Python 3 : indentation, types dynamiques, f-strings, listes, dictionnaires, conditions, boucles et fonctions.",
            introduction = "Python est le langage polyvalent incontournable de la décennie : automatisation système, développement web (Django/FastAPI), cybersécurité, science des données et intelligence artificielle. Grâce à sa syntaxe claire, vous vous concentrez sur la logique métier tout en apprenant des structures de données puissantes.",
            objectives = listOf(
                "Installer Python 3, utiliser le REPL interactif et formater avec les f-strings.",
                "Manipuler listes (list), tuples, ensembles (set) et dictionnaires (dict).",
                "Écrire des conditions if/elif/else et des boucles for/while idiomatiques.",
                "Définir des fonctions réutilisables avec valeurs par défaut et annotations de type."
            ),
            prerequisites = listOf(
                "Aucun prérequis Python ; bases de logique informatique bienvenues."
            ),
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Types, Indentation & Structures de données natives",
                    overview = "Le typage dynamique et les collections clés de Python.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Indentation obligatoire, variables et f-strings",
                            beginnerExplanation = "En Python, on n'utilise pas d'accolades {} : ce sont les 4 espaces au début des lignes (indentation) qui définissent les blocs. Pas besoin de déclarer le type d'une variable à l'avance.",
                            proDeepDive = "Python est dynamiquement et fortement typé : les variables sont des références vers des objets en mémoire. Une f-string (f\"Bonjour {nom}\") évalue les expressions à l'exécution plus rapidement que .format() ou %.",
                            commandOrCode = "nom = \"Chancelle\"\nserie = \"H4\"\nprint(f\"Élève {nom} — Série {serie}\")"
                        ),
                        CourseSubChapter(
                            title = "1.2 Listes, Tuples et Dictionnaires",
                            beginnerExplanation = "Une liste [] est modifiable et ordonnée ; un tuple () est figé ; un dictionnaire {} associe une clé unique à une valeur (comme un annuaire).",
                            proDeepDive = "Les dictionnaires Python utilisent des tables de hachage offrant une recherche moyenne en O(1) via .get(cle, defaut). Les listes supportent le slicing (liste[1:4], liste[::-1]) et la mutabilité sur place (.append(), .pop()).",
                            concreteExample = "notes = {\"Algo\": 16, \"C\": 14.5} permet d'accéder directement à notes[\"Algo\"]."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Contrôle de flux & Fonctions propres",
                    overview = "Boucler proprement et structurer son code en fonctions testables.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Boucles for in, range(), enumerate() et while",
                            beginnerExplanation = "En Python, for parcourt directement chaque élément d'une liste ou d'un intervalle range(0, 5).",
                            proDeepDive = "Évitez l'anti-pattern for i in range(len(items)): ; préférez for idx, item in enumerate(items, start=1):. La fonction zip(a, b) permet d'itérer parallèlement sur deux séquences.",
                            commandOrCode = "for i, matiere in enumerate([\"Maths\", \"Réseau\", \"C\"], 1):\n    print(f\"{i}. {matiere}\")"
                        ),
                        CourseSubChapter(
                            title = "2.2 Fonctions def, return, arguments nommés et docstrings",
                            beginnerExplanation = "Une fonction regroupe une tâche réutilisable avec def nom(parametres):. Utilisez return pour renvoyer le résultat calculé.",
                            proDeepDive = "Piège classique : ne jamais utiliser d'objet mutable (liste=[] ou dict={}) comme valeur par défaut d'un paramètre, car cet objet est créé une seule fois à la définition de la fonction et partagé entre appels ! Utilisez def f(items=None): items = items or [].",
                            warning = "Ne mélangez jamais tabulations et espaces pour l'indentation (IndentationError)."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Fondamentaux Python 3",
                    body = "Python privilégie la lisibilité (PEP 8), l'indentation à 4 espaces, les dictionnaires O(1), les f-strings et les fonctions modulaires.",
                    keyPoints = listOf("4 espaces d'indentation", "list vs tuple vs dict", "enumerate() et f-strings")
                )
            ),
            codeExample = CodeExample(
                title = "Python : Gestionnaire de notes par matière",
                language = "Python",
                lines = listOf(
                    CodeLineExplanation(1, "def calculer_moyenne(notes: dict[str, float]) -> float:", "Définit une fonction typée prenant un dictionnaire."),
                    CodeLineExplanation(2, "    if not notes:", "Vérifie si le dictionnaire est vide pour éviter une division par zéro."),
                    CodeLineExplanation(3, "        return 0.0", "Retourne 0.0 par sécurité."),
                    CodeLineExplanation(4, "    total = sum(notes.values())", "Additionne toutes les notes via la méthode .values()."),
                    CodeLineExplanation(5, "    return total / len(notes)", "Divise par le nombre de matières."),
                    CodeLineExplanation(6, "bulletin = {\"Maintenance\": 15.5, \"Réseaux\": 14.0, \"Python\": 17.5}", "Crée le dictionnaire des notes."),
                    CodeLineExplanation(7, "moy = calculer_moyenne(bulletin)", "Appelle la fonction sur bulletin."),
                    CodeLineExplanation(8, "print(f\"Moyenne générale : {moy:.2f}/20\")", "Affiche la moyenne formatée à 2 décimales.")
                )
            ),
            toolsRequired = listOf("Python 3.10+ (python.org ou paquet python3 sous Linux)", "VS Code ou PyCharm Community"),
            procedures = listOf(
                CourseProcedure(1, "Tester Python dans le terminal", "Vérifiez que python3 est disponible.", "python3 --version"),
                CourseProcedure(2, "Exécuter un script", "Enregistrez votre code dans app.py et exécutez-le.", "python3 app.py"),
                CourseProcedure(3, "Utiliser le mode interactif (REPL)", "Tapez python3 sans argument pour tester rapidement des expressions.", "python3")
            ),
            commonErrors = listOf(
                CourseErrorSolution("IndentationError: unexpected indent", "Le script refuse de démarrer.", "Mélange d'espaces et de tabulations ou décalage d'un bloc.", "Configurez votre éditeur pour convertir Tab en 4 espaces."),
                CourseErrorSolution("KeyError lors de l'accès à un dict", "Plante si la clé cherchée n'existe pas.", "Accès direct d[cle] sans vérifier l'existence.", "Utilisez d.get(cle, valeur_par_defaut).")
            ),
            courseSummary = "Python 3 repose sur l'indentation stricte à 4 espaces, le typage dynamique fort, les collections (list, tuple, set, dict), les boucles itératives (for, enumerate) et des fonctions bien isolées.",
            courseGlossary = listOf(
                GlossaryTerm("PEP 8", "Python", "Guide de style officiel recommandant 4 espaces d'indentation et le snake_case."),
                GlossaryTerm("f-string", "Python", "Chaîne préfixée par f permettant d'insérer directement des variables entre {}.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP Python Débutant : Inventaire de matériel informatique",
                scenario = "Créez un script gérant un stock (dictionnaire {\"Clavier\": 12, \"Souris\": 4, \"SSD\": 2}) qui signale tous les articles en rupture proche (< 5 unités) et calcule le stock total.",
                tasks = listOf(
                    "Parcourir le dictionnaire avec .items().",
                    "Afficher une alerte pour tout produit ayant une quantité < 5.",
                    "Afficher la somme totale des articles."
                ),
                detailedSolution = "stock = {\"Clavier\": 12, \"Souris\": 4, \"SSD\": 2}\nfor nom, qte in stock.items():\n    if qte < 5:\n        print(f\"ALERTE réapprovisionnement : {nom} ({qte})\")\nprint(\"Total unités :\", sum(stock.values()))"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_python",
                title = "Quiz Python Débutant (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.DEBUTANT,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("qpy1", QuestionType.QCM, "Comment délimite-t-on les blocs d'instructions en Python ?", listOf("Des accolades { }", "Des mots begin/end", "L'indentation (4 espaces)", "Des points-virgules"), 2, "", "L'indentation définit la structure des blocs en Python.", "Python Débutant"),
                    QuizQuestion("qpy2", QuestionType.QCM, "Quelle structure est immuable (non modifiable après création) ?", listOf("list []", "dict {}", "tuple ()", "set {1,2}"), 2, "", "Le tuple () ne peut pas être modifié après instanciation.", "Python Débutant"),
                    QuizQuestion("qpy3", QuestionType.QCM, "Quelle méthode évite une KeyError lors de la lecture d'un dictionnaire ?", listOf("d.find(k)", "d.get(k, defaut)", "d.read(k)", "d.pop(k)"), 1, "", ".get() renvoie la valeur par défaut si la clé est absente.", "Python Débutant"),
                    QuizQuestion("qpy4", QuestionType.QCM, "Que produit list(range(2, 6)) ?", listOf("[2, 3, 4, 5, 6]", "[2, 3, 4, 5]", "[3, 4, 5]", "[0, 1, 2, 3, 4, 5]"), 1, "", "range(start, stop) inclut start et exclut stop.", "Python Débutant"),
                    QuizQuestion("qpy5", QuestionType.QCM, "Que renvoie type(input(\"Âge : \")) même si l'utilisateur tape 18 ?", listOf("int", "float", "str", "bool"), 2, "", "input() retourne toujours une chaîne (str) ; il faut convertir avec int().", "Python Débutant"),
                    QuizQuestion("qpy6", QuestionType.VRAI_FAUX, "Une f-string s'écrit avec la lettre f devant les guillemets, par exemple f\"Score: {x}\".", listOf("Vrai", "Faux"), 0, "", "Les f-strings permettent l'interpolation directe d'expressions.", "Python Débutant"),
                    QuizQuestion("qpy7", QuestionType.QCM, "Quelle fonction parcourt à la fois l'indice et la valeur d'une liste ?", listOf("zip()", "range()", "enumerate()", "sorted()"), 2, "", "enumerate(liste) fournit des paires (indice, élément).", "Python Débutant"),
                    QuizQuestion("qpy8", QuestionType.QCM, "Que vaut [10, 20, 30, 40][-1] ?", listOf("10", "30", "40", "Erreur IndexError"), 2, "", "L'indexation négative -1 désigne le dernier élément.", "Python Débutant"),
                    QuizQuestion("qpy9", QuestionType.QCM, "Quel mot-clé déclare une fonction en Python ?", listOf("function", "fun", "def", "proc"), 2, "", "def nom_fonction(): introduit une fonction.", "Python Débutant"),
                    QuizQuestion("qpy10", QuestionType.QCM, "Quel opérateur calcule la division entière sans virgule en Python ?", listOf("/", "//", "%", "**"), 1, "", "// effectue la division entière ; / renvoie toujours un float.", "Python Débutant")
                )
            )
        ),
        AcademyCourse(
            id = "prog_python_inter",
            title = "Python (Intermédiaire) : Modules, Exceptions, Fichiers & JSON",
            department = Department.PROGRAMMATION,
            level = CourseLevel.INTERMEDIAIRE,
            subjectCategory = "Python",
            durationMinutes = 60,
            summary = "Passez au scripting professionnel : environnements virtuels venv, gestion d'erreurs try/except, fichiers (with open), JSON/CSV et compréhensions.",
            introduction = "Pour écrire des scripts robustes qui survivent aux erreurs utilisateur, manipulent des journaux système, lisent des configurations JSON ou automatisent des tâches réseau, il faut maîtriser les environnements virtuels, les exceptions, les fichiers et les expressions idiomatiques Python.",
            objectives = listOf(
                "Isoler vos dépendances avec python -m venv et pip.",
                "Gérer proprement les erreurs avec try / except / else / finally.",
                "Lire et écrire des fichiers texte, CSV et JSON avec with open(..., encoding='utf-8').",
                "Écrire des List/Dict Comprehensions lisibles et performantes."
            ),
            prerequisites = listOf("Bases de Python (fonctions, listes, dictionnaires)."),
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Environnements virtuels, Modules & Exceptions",
                    overview = "Organiser un projet propre et absorber les incidents sans crash.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 venv, pip et garde if __name__ == '__main__':",
                            beginnerExplanation = "Un environnement virtuel crée une boîte isolée pour chaque projet afin que les bibliothèques ne se mélangent pas. La ligne if __name__ == '__main__': empêche le code principal de se lancer si on importe juste le fichier.",
                            proDeepDive = "Lorsque Python importe un module, il exécute son niveau supérieur avec __name__ égal au nom du module ; exécuté directement, __name__ vaut '__main__'. Figez vos versions avec pip freeze > requirements.txt.",
                            commandOrCode = "python3 -m venv .venv\nsource .venv/bin/activate\npip install requests"
                        ),
                        CourseSubChapter(
                            title = "1.2 Gestion d'exceptions try / except ciblée",
                            beginnerExplanation = "try essaie un code risqué (conversion int, ouverture fichier) ; except attrape l'erreur précise au lieu de faire planter le programme.",
                            proDeepDive = "Ne jamais écrire except: tout seul (bare except), ce qui masque KeyboardInterrupt ou bugs graves. Attrapez des exceptions spécifiques (ValueError, FileNotFoundError) et utilisez raise pour remonter une erreur métier.",
                            warning = "Évitez except Exception: silencieux sans journalisation (logging)."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Fichiers, JSON & Compréhensions",
                    overview = "Persister des données structurées et transformer des collections en une ligne.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Context Manager (with open) & Module json / pathlib",
                            beginnerExplanation = "with open(...) ouvre un fichier et garantit sa fermeture automatique même si une erreur survient à l'intérieur.",
                            proDeepDive = "Utilisez pathlib.Path pour manipuler les chemins multiplateformes (Windows/Linux) et encoding='utf-8'. json.dump(data, f, ensure_ascii=False, indent=2) sauvegarde proprement les accents français.",
                            commandOrCode = "import json\nfrom pathlib import Path\nPath(\"cfg.json\").write_text(json.dumps({\"actif\": True}, indent=2), encoding=\"utf-8\")"
                        ),
                        CourseSubChapter(
                            title = "2.2 List & Dict Comprehensions",
                            beginnerExplanation = "Une compréhension construit une nouvelle liste filtrée en une seule ligne claire : [x * 2 for x in nums if x > 0].",
                            proDeepDive = "Plus rapide qu'une boucle .append() grâce à l'optimisation bytecode LIST_APPEND. Si la logique dépasse deux conditions ou nécessite des effets de bord, revenez à une boucle for classique pour préserver la lisibilité."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Scripting Python robuste",
                    body = "Combinez venv, try/except ciblés, pathlib + with open(..., encoding='utf-8') et json pour des outils fiables.",
                    keyPoints = listOf("with open() ferme toujours le fichier", "except ValueError ciblé", "json.dump / json.load")
                )
            ),
            codeExample = CodeExample(
                title = "Chargement sécurisé d'un fichier JSON de configuration",
                language = "Python",
                lines = listOf(
                    CodeLineExplanation(1, "import json\nfrom pathlib import Path", "Importe les modules standard json et pathlib."),
                    CodeLineExplanation(2, "def charger_config(chemin: str) -> dict:", "Fonction chargée de lire la configuration."),
                    CodeLineExplanation(3, "    p = Path(chemin)", "Crée un objet Path compatible Windows et Linux."),
                    CodeLineExplanation(4, "    try:", "Protège la lecture contre fichier manquant ou JSON corrompu."),
                    CodeLineExplanation(5, "        with p.open(\"r\", encoding=\"utf-8\") as f:", "Ouvre le fichier en UTF-8 avec fermeture garantie."),
                    CodeLineExplanation(6, "            return json.load(f)", "Désérialise le JSON en dictionnaire Python."),
                    CodeLineExplanation(7, "    except (FileNotFoundError, json.JSONDecodeError) as err:", "Attrape uniquement les deux pannes attendues."),
                    CodeLineExplanation(8, "        print(f\"Repli défaut ({err})\")", "Informe l'utilisateur sans crasher."),
                    CodeLineExplanation(9, "        return {\"theme\": \"dark\", \"port\": 8080}", "Retourne une configuration de secours.")
                )
            ),
            toolsRequired = listOf("Python 3.10+", "Modules standard json, csv, pathlib, venv"),
            procedures = listOf(
                CourseProcedure(1, "Créer un venv", "Isolez les paquets du projet.", "python3 -m venv .venv"),
                CourseProcedure(2, "Toujours spécifier UTF-8", "Évite les plantages d'encodage sur Windows (cp1252) avec les accents."),
                CourseProcedure(3, "Exporter les dépendances", "Générez requirements.txt pour reproduire l'environnement.", "pip freeze > requirements.txt")
            ),
            commonErrors = listOf(
                CourseErrorSolution("UnicodeDecodeError sous Windows", "Plante à la lecture d'accents français.", "open() utilise cp1252 par défaut sous Windows si encoding est omis.", "Ajoutez systématiquement encoding='utf-8' dans open()."),
                CourseErrorSolution("JSONDecodeError: Expecting property name enclosed in double quotes", "Le JSON échoue au parsing.", "Guillemets simples utilisés au lieu de guillemets doubles dans le fichier.", "Le format JSON exige strictement des guillemets doubles \".")
            ),
            courseSummary = "Un script Python professionnel isole ses dépendances via venv, garde son point d'entrée avec __name__ == '__main__', traite précisément les exceptions, et manipule UTF-8/JSON via pathlib et with open.",
            courseGlossary = listOf(
                GlossaryTerm("Context Manager (with)", "Python", "Protocole (__enter__/__exit__) garantissant la libération d'une ressource (fichier, socket)."),
                GlossaryTerm("venv", "Python", "Environnement virtuel isolant l'interpréteur et les paquets pip d'un projet.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP Python Intermédiaire : Filtrage et export JSON de notes",
                scenario = "À partir d'une liste de dictionnaires d'élèves [{\"nom\": \"A\", \"note\": 14}, ...], filtrez par List Comprehension les admis (note >= 10) et sauvegardez-les dans admis.json.",
                tasks = listOf("Filtrer via compréhension.", "Écrire dans admis.json avec indent=2 et ensure_ascii=False.", "Gérer IOError avec try/except."),
                detailedSolution = "admis = [e for e in eleves if e[\"note\"] >= 10]\ntry:\n    with open(\"admis.json\", \"w\", encoding=\"utf-8\") as f:\n        json.dump(admis, f, ensure_ascii=False, indent=2)\nexcept OSError as e:\n    print(\"Erreur écriture:\", e)"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_python_inter",
                title = "Quiz Python Intermédiaire (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.INTERMEDIAIRE,
                timeLimitMinutes = 14,
                questions = listOf(
                    QuizQuestion("qpi1", QuestionType.QCM, "Quel est le principal avantage du mot-clé with open(...) ?", listOf("Il compresse le fichier", "Il ferme automatiquement le fichier même en cas d'exception", "Il convertit en JSON", "Il est plus court que print"), 1, "", "Le Context Manager garantit la fermeture dans __exit__.", "Python Intermédiaire"),
                    QuizQuestion("qpi2", QuestionType.QCM, "Quelle exception est levée lors de int(\"abc\") ?", listOf("TypeError", "KeyError", "ValueError", "IndexError"), 2, "", "La valeur textuelle ne représente pas un entier valide : ValueError.", "Python Intermédiaire"),
                    QuizQuestion("qpi3", QuestionType.QCM, "Quel bloc dans try/except s'exécute TOUJOURS qu'il y ait erreur ou non ?", listOf("else", "finally", "catch", "always"), 1, "", "finally s'exécute systématiquement en sortie du bloc try.", "Python Intermédiaire"),
                    QuizQuestion("qpi4", QuestionType.QCM, "Que vaut [x*x for x in range(4) if x % 2 == 1] ?", listOf("[1, 9]", "[0, 1, 4, 9]", "[1, 3]", "[0, 4]"), 0, "", "Les impairs dans 0..3 sont 1 et 3 ; leurs carrés sont 1 et 9.", "Python Intermédiaire"),
                    QuizQuestion("qpi5", QuestionType.QCM, "À quoi sert if __name__ == \"__main__\": ?", listOf("Déclarer la classe principale", "Exécuter le bloc uniquement quand le script est lancé directement, pas lors d'un import", "Optimiser la RAM", "Activer le multithreading"), 1, "", "Lors d'un import, __name__ prend le nom du fichier importé.", "Python Intermédiaire"),
                    QuizQuestion("qpi6", QuestionType.QCM, "Quelle fonction écrit un dict Python dans un flux fichier JSON ?", listOf("json.load()", "json.dumps()", "json.dump()", "json.parse()"), 2, "", "json.dump(obj, file) écrit dans un fichier ; dumps() renvoie une str.", "Python Intermédiaire"),
                    QuizQuestion("qpi7", QuestionType.QCM, "Pourquoi passer encoding=\"utf-8\" à open() ?", listOf("Pour accélérer la CPU", "Pour éviter les erreurs d'accents selon l'encodage OS par défaut", "Pour chiffrer le fichier", "C'est obligatoire pour le binaire"), 1, "", "Windows utilise souvent cp1252 par défaut, d'où UTF-8 explicite.", "Python Intermédiaire"),
                    QuizQuestion("qpi8", QuestionType.QCM, "Quelle commande crée un environnement virtuel nommé .venv ?", listOf("pip create .venv", "python3 -m venv .venv", "venv init", "python --env .venv"), 1, "", "Le module intégré venv crée l'environnement isolé.", "Python Intermédiaire"),
                    QuizQuestion("qpi9", QuestionType.VRAI_FAUX, "Utiliser bare 'except:' sans type d'erreur est déconseillé car cela masque même Ctrl+C.", listOf("Vrai", "Faux"), 0, "", "bare except attrape BaseException dont KeyboardInterrupt et SystemExit.", "Python Intermédiaire"),
                    QuizQuestion("qpi10", QuestionType.QCM, "Quel module moderne remplace avantageusement os.path pour manipuler les chemins ?", listOf("sys", "pathlib", "shutil", "glob"), 1, "", "pathlib.Path offre une API orientée objet portable.", "Python Intermédiaire")
                )
            )
        ),
        AcademyCourse(
            id = "prog_python_avance",
            title = "Python (Avancé) : POO, Décorateurs, Générateurs & AsyncIO",
            department = Department.PROGRAMMATION,
            level = CourseLevel.AVANCE,
            subjectCategory = "Python",
            durationMinutes = 70,
            summary = "Maîtrisez la POO complète (classes, héritage, dataclasses, dunders), décorateurs @wrapper, générateurs yield et programmation asynchrone/API.",
            introduction = "Pour concevoir des frameworks, API REST ou outils d'automatisation à grande échelle, Python offre un modèle orienté objet élégant, des décorateurs pour factoriser les comportements transversaux (logs, cache, auth), des générateurs économes en mémoire et l'asynchronisme natif async/await.",
            objectives = listOf(
                "Concevoir des hiérarchies de classes propres (héritage, super(), @dataclass, méthodes spéciales).",
                "Écrire des décorateurs réutilisables avec functools.wraps.",
                "Traiter de gros volumes de données en mémoire constante via yield (générateurs).",
                "Exécuter des tâches I/O concurrentes avec async def / await et asyncio.gather."
            ),
            prerequisites = listOf("Maîtrise des fonctions, exceptions et fichiers en Python."),
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Programmation Orientée Objet (POO) & Dataclasses",
                    overview = "Modéliser des systèmes complexes avec encapsulation et polymorphisme.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Classes, __init__, Héritage, super() et @property",
                            beginnerExplanation = "Une classe est un plan de fabrication ; l'objet (instance) est le produit construit. L'héritage permet à une classe fille de récupérer les attributs d'une classe mère et de les spécialiser.",
                            proDeepDive = "Utilisez super().__init__(...) pour préserver la chaîne MRO (Method Resolution Order). @property expose une méthode comme un attribut tout en contrôlant la validation (setter). @dataclass génère automatiquement __init__, __repr__ et __eq__ sans code répétitif.",
                            commandOrCode = "from dataclasses import dataclass\n@dataclass\nclass Etudiant:\n    nom: str\n    serie: str"
                        ),
                        CourseSubChapter(
                            title = "1.2 Méthodes spéciales (Dunder) et protocoles",
                            beginnerExplanation = "__str__ définit comment afficher l'objet avec print(), __len__ ce que renvoie len(objet).",
                            proDeepDive = "En Python, tout passe par le Duck Typing et les protocoles : implémenter __iter__/__next__ rend itérable ; __enter__/__exit__ crée un Context Manager compatible with."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Décorateurs, Générateurs & Asynchronisme",
                    overview = "Méta-programmation propre et haute concurrence I/O.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Décorateurs (@functools.wraps) & Générateurs (yield)",
                            beginnerExplanation = "Un décorateur enveloppe une fonction pour ajouter un comportement (chronomètre, log) sans toucher son code. yield renvoie les valeurs une par une au lieu de créer une énorme liste en RAM.",
                            proDeepDive = "functools.wraps(fn) préserve __name__ et __doc__ de la fonction décorée. Un générateur suspend son cadre d'exécution entre chaque next(), permettant de lire un fichier log de 10 Go avec quelques Ko de RAM.",
                            commandOrCode = "def lire_lignes(path):\n    with open(path, encoding=\"utf-8\") as f:\n        for ligne in f:\n            yield ligne.strip()"
                        ),
                        CourseSubChapter(
                            title = "2.2 Concurrence I/O avec asyncio (async / await)",
                            beginnerExplanation = "Pendant qu'une requête réseau attend la réponse d'un serveur, async/await laisse d'autres tâches avancer au lieu de bloquer tout le programme.",
                            proDeepDive = "asyncio exécute une boucle d'événements mono-thread coopérative idéale pour l'I/O (HTTP, DB). Utilisez asyncio.gather() pour lancer des coroutines en parallèle, et n'appelez jamais de code bloquant (time.sleep) dans une coroutine (utilisez asyncio.sleep)."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "POO, Générateurs & AsyncIO",
                    body = "Les @dataclass simplifient les modèles, yield évite de saturer la RAM, @wraps préserve les décorateurs et asyncio parallélise les appels réseau.",
                    keyPoints = listOf("@dataclass et super()", "yield pour flux infinis", "async/await + asyncio.gather")
                )
            ),
            codeExample = CodeExample(
                title = "POO Python : Classe Apprenant, Héritage & Sauvegarde",
                language = "Python",
                lines = listOf(
                    CodeLineExplanation(1, "class Apprenant:", "Définit la classe de base."),
                    CodeLineExplanation(2, "    def __init__(self, nom: str, serie: str):", "Constructeur initialisant les attributs d'instance."),
                    CodeLineExplanation(3, "        self.nom = nom", "Stocke le nom."),
                    CodeLineExplanation(4, "        self.serie = serie", "Stocke la série (H3/H4/H5)."),
                    CodeLineExplanation(5, "    def resume(self) -> str:", "Méthode publique retournant une description."),
                    CodeLineExplanation(6, "        return f\"{self.nom} ({self.serie})\"", "Retourne la chaîne formatée."),
                    CodeLineExplanation(7, "class Technicien(Apprenant):", "Classe dérivée héritant d'Apprenant."),
                    CodeLineExplanation(8, "    def __init__(self, nom: str, serie: str, specialite: str):", "Constructeur étendu."),
                    CodeLineExplanation(9, "        super().__init__(nom, serie)", "Appelle le constructeur de la classe mère."),
                    CodeLineExplanation(10, "        self.specialite = specialite", "Ajoute l'attribut spécifique.")
                )
            ),
            toolsRequired = listOf("Python 3.10+", "Modules standard dataclasses, functools, asyncio"),
            procedures = listOf(
                CourseProcedure(1, "Modéliser avec @dataclass", "Utilisez @dataclass pour vos classes de données afin d'éviter le code __init__ répétitif."),
                CourseProcedure(2, "Préserver les métadonnées", "Ajoutez @functools.wraps(func) dans tout décorateur personnalisé."),
                CourseProcedure(3, "Utiliser yield pour les gros fichiers", "Remplacez return [ligne for ligne in f] par yield ligne.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Oubli de await devant une coroutine", "RuntimeWarning: coroutine '...' was never awaited.", "Appeler ma_coroutine() sans le mot-clé await.", "Écrivez resultat = await ma_coroutine() ou asyncio.run(main())."),
                CourseErrorSolution("Appeler time.sleep() dans une fonction async", "Toute la boucle asyncio se bloque.", "time.sleep bloque le thread OS complet.", "Remplacez par await asyncio.sleep(1).")
            ),
            courseSummary = "La POO Python (@dataclass, super(), @property), les décorateurs (@wraps), les générateurs (yield) et l'asynchronisme (async/await) constituent la boîte à outils de l'ingénieur Python avancé.",
            courseGlossary = listOf(
                GlossaryTerm("Décorateur", "Python", "Fonction prenant une autre fonction pour étendre son comportement via la syntaxe @decorateur."),
                GlossaryTerm("Générateur (yield)", "Python", "Fonction produisant une séquence paresseuse élément par élément sans tout stocker en RAM."),
                GlossaryTerm("Coroutine (async def)", "Python", "Fonction asynchrone pouvant suspendre son exécution sur await.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP Python Avancé : Décorateur chronomètre + Générateur de nombres premiers",
                scenario = "Écrivez un décorateur @chrono utilisant time.perf_counter() et functools.wraps, puis un générateur gen_pairs(limite) produisant les nombres pairs jusqu'à limite.",
                tasks = listOf("Créer def chrono(fn) avec *args, **kwargs.", "Créer def gen_pairs(n) utilisant yield.", "Tester sur gen_pairs(10) converti en list."),
                detailedSolution = "import functools, time\ndef chrono(fn):\n    @functools.wraps(fn)\n    def wrapper(*args, **kwargs):\n        t0 = time.perf_counter()\n        res = fn(*args, **kwargs)\n        print(f\"{fn.__name__}: {time.perf_counter()-t0:.4f}s\")\n        return res\n    return wrapper\ndef gen_pairs(n):\n    for i in range(0, n + 1, 2):\n        yield i"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_python_avance",
                title = "Quiz Python Avancé (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.AVANCE,
                timeLimitMinutes = 15,
                questions = listOf(
                    QuizQuestion("qpa1", QuestionType.QCM, "Quel mot-clé transforme une fonction en générateur paresseux ?", listOf("return", "yield", "async", "generate"), 1, "", "yield suspend la fonction et émet la valeur suivante à la demande.", "Python Avancé"),
                    QuizQuestion("qpa2", QuestionType.QCM, "À quoi sert super() dans une classe fille ?", listOf("Supprimer la classe mère", "Appeler une méthode de la classe parente (ex: __init__)", "Créer un décorateur", "Activer le multithreading"), 1, "", "super() délègue à la classe parente suivant le MRO.", "Python Avancé"),
                    QuizQuestion("qpa3", QuestionType.QCM, "Pourquoi placer @functools.wraps(fn) dans un décorateur ?", listOf("Accélérer le CPU", "Conserver le __name__ et la docstring de la fonction d'origine", "Empêcher les exceptions", "Activer @dataclass"), 1, "", "Sans wraps, la fonction décorée prend le nom 'wrapper'.", "Python Avancé"),
                    QuizQuestion("qpa4", QuestionType.QCM, "Que génère automatiquement @dataclass ?", listOf("Une interface Web", "__init__, __repr__ et __eq__", "Une base SQLite", "Un environnement virtuel"), 1, "", "@dataclass génère les méthodes standard de données.", "Python Avancé"),
                    QuizQuestion("qpa5", QuestionType.QCM, "Quelle instruction attend sans bloquer 1 seconde dans une fonction async def ?", listOf("time.sleep(1)", "await asyncio.sleep(1)", "yield 1", "wait(1)"), 1, "", "asyncio.sleep cède le contrôle à la boucle d'événements.", "Python Avancé"),
                    QuizQuestion("qpa6", QuestionType.QCM, "Quelle méthode spéciale définit l'affichage lisible d'un objet dans print(obj) ?", listOf("__init__", "__str__", "__del__", "__call__"), 1, "", "__str__ est appelée par str() et print().", "Python Avancé"),
                    QuizQuestion("qpa7", QuestionType.VRAI_FAUX, "Un générateur charge tous ses éléments en RAM dès son appel.", listOf("Vrai", "Faux"), 1, "", "Un générateur produit chaque valeur à la volée (O(1) mémoire).", "Python Avancé"),
                    QuizQuestion("qpa8", QuestionType.QCM, "Quelle fonction exécute plusieurs coroutines simultanément et attend tous leurs résultats ?", listOf("asyncio.gather()", "asyncio.serial()", "thread.join()", "map()"), 0, "", "asyncio.gather(*coros) lance les coroutines concurremment.", "Python Avancé"),
                    QuizQuestion("qpa9", QuestionType.QCM, "Que fait le décorateur @property ?", listOf("Rend une classe abstraite", "Permet d'accéder à une méthode comme s'il s'agissait d'un attribut", "Supprime self", "Sauvegarde en JSON"), 1, "", "@property crée un accesseur propre sans parenthèses.", "Python Avancé"),
                    QuizQuestion("qpa10", QuestionType.QCM, "Que désigne self dans une méthode d'instance ?", listOf("La classe globale", "L'instance courante de l'objet", "Le module parent", "Un pointeur nul"), 1, "", "self référence l'objet spécifique sur lequel la méthode est appelée.", "Python Avancé")
                )
            )
        )
    )
    }
}
