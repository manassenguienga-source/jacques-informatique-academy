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

object ProgrammingCCourses {
    val courses: List<AcademyCourse> by lazy {
        listOf(
        AcademyCourse(
            id = "prog_c_debutant",
            title = "Langage C (Débutant) : Syntaxe, Variables, Conditions & Boucles",
            department = Department.PROGRAMMATION,
            level = CourseLevel.DEBUTANT,
            subjectCategory = "Langage C",
            durationMinutes = 55,
            summary = "Premiers pas rigoureux en C : compilation GCC, types primitifs, entrées/sorties printf/scanf, conditions if/switch et boucles for/while.",
            introduction = "Créé par Dennis Ritchie en 1972, le langage C est la colonne vertébrale des systèmes d'exploitation (Linux, Windows), des pilotes matériels et de l'électronique embarquée. Maîtriser ses fondations donne une compréhension directe de la mémoire et de la logique machine indispensable aux séries techniques H4/H5 et aux futurs développeurs.",
            objectives = listOf(
                "Écrire, compiler et exécuter un programme C complet avec GCC.",
                "Choisir les bons types de variables (int, float, double, char) et leurs spécificateurs de format.",
                "Contrôler le flux d'exécution avec if/else, switch et les opérateurs logiques.",
                "Répéter des traitements efficacement grâce aux boucles for, while et do-while."
            ),
            prerequisites = listOf(
                "Notions de base en algorithmique (variables, conditions, boucles).",
                "Savoir ouvrir un terminal ou un IDE (Code::Blocks, VS Code, Termux/GCC)."
            ),
            diagramType = CourseDiagramType.C_MEMORY_LAYOUT,
            diagramCaption = "Organisation mémoire d'un programme C compilé : segment Code (.text), Données globales, Tas (Heap) et Pile (Stack).",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Anatomie d'un programme C, Compilation & Types",
                    overview = "Du code source main.c jusqu'au binaire exécutable.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Préprocesseur, fonction main() et chaîne de compilation",
                            beginnerExplanation = "Un ordinateur ne comprend pas le texte C directement : un traducteur appelé compilateur (GCC) transforme votre fichier .c en programme exécutable.",
                            proDeepDive = "La compilation GCC suit 4 étapes : Préprocesseur (-E : développe #include et #define), Compilation (-S : génère l'assembleur), Assemblage (-c : produit le fichier objet .o) et Édition de liens (Linker : relie printf depuis libc pour générer l'ELF/PE final). La signature standard est int main(void) retournant 0 au système en cas de succès.",
                            concreteExample = "gcc -Wall -Wextra -std=c11 main.c -o app active tous les avertissements utiles dès la compilation.",
                            commandOrCode = "gcc -Wall -Wextra -o mon_prog mon_prog.c && ./mon_prog"
                        ),
                        CourseSubChapter(
                            title = "1.2 Variables, constantes et entrées/sorties (printf / scanf)",
                            beginnerExplanation = "Une variable est une boîte étiquetée dans la RAM. printf affiche du texte ou des variables ; scanf lit ce que tape l'utilisateur au clavier.",
                            proDeepDive = "int occupe généralement 4 octets (-2^31 à 2^31-1), float 4 octets (IEEE 754 simple précision), double 8 octets, char 1 octet (code ASCII). scanf exige l'opérateur d'adresse & devant la variable cible (ex: scanf(\"%d\", &age)) afin de modifier directement l'emplacement en Pile. Attention au saut de ligne résiduel dans stdin avant un scanf(\" %c\", &c).",
                            warning = "Oublier & dans scanf(\"%d\", age) provoque un comportement indéfini (Segmentation Fault) car scanf écrit à une adresse aléatoire."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Structures conditionnelles & Boucles itératives",
                    overview = "Prendre des décisions et automatiser les répétitions sans fuite logique.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Conditions if / else if / switch et opérateurs logiques",
                            beginnerExplanation = "if vérifie si une condition est vraie. On combine plusieurs tests avec && (ET), || (OU) et ! (NON). switch remplace proprement une longue suite de tests d'égalité sur un entier ou caractère.",
                            proDeepDive = "En C, 0 vaut Faux et toute valeur non nulle vaut Vrai. Les opérateurs && et || pratiquent l'évaluation paresseuse (short-circuit) : dans (b != 0 && a / b > 2), la division n'est jamais exécutée si b == 0. Dans un switch, l'absence de break entraîne le fall-through vers le case suivant.",
                            concreteExample = "Toujours utiliser == pour comparer deux valeurs, jamais = (qui est une affectation)."
                        ),
                        CourseSubChapter(
                            title = "2.2 Boucles for, while et do-while",
                            beginnerExplanation = "for s'utilise quand on connaît le nombre de tours d'avance ; while tant qu'une condition reste vraie ; do-while garantit au moins un passage (pratique pour valider un menu).",
                            proDeepDive = "La boucle for(init; cond; maj) isole la variable de boucle dans sa portée depuis C99 (for(int i=0; ...)). break sort immédiatement de la boucle englobante ; continue passe directement à l'itération suivante.",
                            commandOrCode = "for (int i = 1; i <= 10; i++) {\n    printf(\"7 x %d = %d\\n\", i, 7 * i);\n}"
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Synthèse Débutant en Langage C",
                    body = "Le langage C exige rigueur sur les types, les points-virgules, le passage d'adresse (&) dans scanf et l'activation des warnings compilateur (-Wall -Wextra).",
                    keyPoints = listOf("gcc -Wall -Wextra", "printf / scanf avec &", "if / switch / for / while")
                )
            ),
            codeExample = CodeExample(
                title = "Calculatrice de moyenne d'élève avec validation (C)",
                language = "C",
                lines = listOf(
                    CodeLineExplanation(1, "#include <stdio.h>", "Inclut les déclarations de printf et scanf."),
                    CodeLineExplanation(2, "int main(void) {", "Point d'entrée du programme C standard."),
                    CodeLineExplanation(3, "    int n = 0; float note, somme = 0.0f;", "Déclare le compteur n et les flottants note/somme."),
                    CodeLineExplanation(4, "    printf(\"Combien de notes ? \");", "Invite l'utilisateur à saisir le nombre de notes."),
                    CodeLineExplanation(5, "    if (scanf(\"%d\", &n) != 1 || n <= 0) return 1;", "Vérifie que la saisie est un entier strictement positif."),
                    CodeLineExplanation(6, "    for (int i = 1; i <= n; i++) {", "Boucle de 1 jusqu'à n inclus."),
                    CodeLineExplanation(7, "        printf(\"Note %d : \", i); scanf(\"%f\", &note);", "Lit chaque note dans l'adresse mémoire de note."),
                    CodeLineExplanation(8, "        somme += note;", "Accumule la note dans somme."),
                    CodeLineExplanation(9, "    }", "Fin de la boucle for."),
                    CodeLineExplanation(10, "    printf(\"Moyenne = %.2f\\n\", somme / n);", "Affiche la moyenne avec 2 décimales."),
                    CodeLineExplanation(11, "    return 0;", "Retourne 0 : exécution terminée sans erreur.")
                ),
                exercisePrompt = "Ajoutez une condition affichant 'Admis' si moyenne >= 10, sinon 'Rattrapage'.",
                exerciseSolution = "float moy = somme / n; if (moy >= 10.0f) printf(\"Admis\\n\"); else printf(\"Rattrapage\\n\");"
            ),
            toolsRequired = listOf(
                "Compilateur GCC (MinGW-w64 sous Windows, build-essential sous Linux, clang/gcc sous macOS/Termux).",
                "Éditeur de code : VS Code (extension C/C++) ou Code::Blocks."
            ),
            procedures = listOf(
                CourseProcedure(1, "Vérifier l'installation de GCC", "Ouvrez le terminal et affichez la version du compilateur.", "gcc --version"),
                CourseProcedure(2, "Écrire le fichier source", "Créez un fichier main.c encodé en UTF-8 contenant int main(void) et #include <stdio.h>."),
                CourseProcedure(3, "Compiler avec avertissements", "Compilez en activant -Wall -Wextra pour détecter les fautes silencieuses.", "gcc -Wall -Wextra main.c -o programme"),
                CourseProcedure(4, "Exécuter et tester les cas limites", "Lancez ./programme (ou programme.exe sous Windows) avec des valeurs normales et invalides.", "./programme")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Segmentation fault au scanf", "Le programme plante juste après la saisie clavier.", "Oubli du symbole & devant la variable dans scanf(\"%d\", x).", "Écrivez scanf(\"%d\", &x) pour transmettre l'adresse mémoire de x."),
                CourseErrorSolution("Division entière inattendue (5 / 2 donne 2)", "Le résultat décimal est tronqué à l'entier inférieur.", "Division entre deux opérandes de type int.", "Forcez au moins un flottant : 5.0f / 2 ou (float)somme / n."),
                CourseErrorSolution("Condition toujours vraie avec = au lieu de ==", "if (note = 10) modifie note et évalue 10 (Vrai).", "Confusion entre affectation (=) et comparaison (==).", "Utilisez toujours == et activez -Wall qui signale ce piège.")
            ),
            courseSummary = "Un programme C débute dans main(), inclut <stdio.h>, déclare des variables strictement typées, utilise printf/scanf(&var) et structure sa logique via if/switch et for/while/do-while.",
            courseGlossary = listOf(
                GlossaryTerm("Compilateur GCC", "Langage C", "Outil traduisant le code source C en code machine exécutable nativement par le CPU."),
                GlossaryTerm("Spécificateur de format", "Langage C", "Code (%d, %f, %c, %s) indiquant à printf/scanf le type de donnée à lire ou afficher."),
                GlossaryTerm("Opérateur d'adresse (&)", "Langage C", "Retourne l'adresse mémoire en RAM d'une variable donnée.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP C Débutant : Distributeur de billets & parité",
                scenario = "Écrivez un programme C qui lit un montant entier positif multiple de 500 FCFA (entre 500 et 50000), rejette les montants invalides avec do-while, puis indique le nombre minimal de billets de 10000, 5000, 2000, 1000 et 500 FCFA.",
                tasks = listOf(
                    "Lire le montant dans une boucle do-while tant qu'il est <= 0 ou non multiple de 500.",
                    "Calculer avec / (quotient) et % (modulo) le nombre de chaque coupure.",
                    "Afficher le détail et vérifier qu'il n'y a aucun warning GCC."
                ),
                detailedSolution = "do { printf(\"Montant : \"); scanf(\"%d\", &m); } while (m <= 0 || m % 500 != 0);\nint b10 = m / 10000; m %= 10000;\nint b5 = m / 5000; m %= 5000;\nint b2 = m / 2000; m %= 2000;\nint b1 = m / 1000; m %= 1000;\nint b500 = m / 500;\nprintf(\"10k:%d 5k:%d 2k:%d 1k:%d 500:%d\\n\", b10, b5, b2, b1, b500);"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_c_debutant",
                title = "Quiz C Débutant (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.DEBUTANT,
                timeLimitMinutes = 12,
                questions = listOf(
                    QuizQuestion("qcd1", QuestionType.QCM, "Quelle directive inclut printf et scanf ?", listOf("#include <stdio.h>", "#include <math.h>", "import stdio", "using std"), 0, "", "stdio.h déclare les entrées/sorties standard.", "C Débutant"),
                    QuizQuestion("qcd2", QuestionType.QCM, "Quel opérateur fournit l'adresse mémoire d'une variable à scanf ?", listOf("*", "&", "->", "%"), 1, "", "&var transmet l'adresse mémoire où écrire la valeur saisie.", "C Débutant"),
                    QuizQuestion("qcd3", QuestionType.QCM, "Que renvoie l'expression (7 / 2) en C ?", listOf("3.5", "3", "4", "Erreur de compilation"), 1, "", "Entre deux entiers, / effectue une division euclidienne entière (3).", "C Débutant"),
                    QuizQuestion("qcd4", QuestionType.QCM, "Quel spécificateur affiche un float avec 2 chiffres après la virgule ?", listOf("%2d", "%.2f", "%f.2", "%c"), 1, "", "%.2f formate un flottant sur deux décimales.", "C Débutant"),
                    QuizQuestion("qcd5", QuestionType.VRAI_FAUX, "La boucle do-while exécute son bloc au moins une fois même si la condition est fausse au départ.", listOf("Vrai", "Faux"), 0, "", "do-while évalue la condition après la première itération.", "C Débutant"),
                    QuizQuestion("qcd6", QuestionType.QCM, "Quelle instruction empêche le passage au case suivant dans un switch ?", listOf("continue;", "stop;", "break;", "return;"), 2, "", "break quitte immédiatement le bloc switch.", "C Débutant"),
                    QuizQuestion("qcd7", QuestionType.QCM, "Quel flag GCC active les avertissements essentiels ?", listOf("-Wall", "-O0", "-c", "-S"), 0, "", "-Wall active tous les warnings courants.", "C Débutant"),
                    QuizQuestion("qcd8", QuestionType.QCM, "Quel opérateur teste l'égalité de deux entiers ?", listOf("=", "==", "===", ":="), 1, "", "= affecte ; == compare.", "C Débutant"),
                    QuizQuestion("qcd9", QuestionType.QCM, "Que retourne conventionnellement main() lorsque tout s'est bien passé ?", listOf("-1", "1", "0", "NULL"), 2, "", "Le code de sortie 0 signifie succès auprès du système d'exploitation.", "C Débutant"),
                    QuizQuestion("qcd10", QuestionType.QCM, "Quelle taille occupe exactement un char standard en C ?", listOf("1 octet", "2 octets", "4 octets", "8 octets"), 0, "", "sizeof(char) vaut toujours 1 octet par définition du standard C.", "C Débutant")
                )
            )
        ),
        AcademyCourse(
            id = "prog_c_lang",
            title = "Langage C (Intermédiaire) : Fonctions, Tableaux, Chaînes, Struct & Pointeurs",
            department = Department.PROGRAMMATION,
            level = CourseLevel.INTERMEDIAIRE,
            subjectCategory = "Langage C",
            durationMinutes = 65,
            summary = "Modularité par fonctions, tableaux et chaînes ASCIIZ, pointeurs (*, &), structures struct et fondations de l'encapsulation.",
            introduction = "Passé la syntaxe de base, la vraie puissance du langage C réside dans la modularité (fonctions et fichiers d'en-tête .h), la manipulation directe des tableaux en mémoire, les chaînes terminées par '\\0', les pointeurs et les structures (struct) qui posent les bases de la programmation orientée objet.",
            objectives = listOf(
                "Déclarer des prototypes de fonctions et maîtriser le passage par valeur vs passage par adresse.",
                "Manipuler des tableaux 1D/2D et des chaînes de caractères (<string.h>) sans débordement.",
                "Comprendre les pointeurs (*ptr, &var) et l'arithmétique d'adresses.",
                "Regrouper des données hétérogènes avec typedef struct et l'opérateur ->."
            ),
            prerequisites = listOf(
                "Avoir suivi le cours C Débutant (variables, boucles, conditions).",
                "Savoir compiler un programme C avec GCC."
            ),
            diagramType = CourseDiagramType.C_MEMORY_LAYOUT,
            diagramCaption = "Pointeurs sur la Stack pointant vers des variables locales ou des structures en mémoire.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Fonctions, Tableaux & Chaînes de caractères",
                    overview = "Découper un programme en modules fiables et manipuler des séquences en RAM.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 Prototypes, portée et passage par valeur vs adresse",
                            beginnerExplanation = "Une fonction reçoit des données et renvoie un résultat. Par défaut, le C copie la valeur reçue : modifier la copie ne change pas la variable d'origine, sauf si on lui passe un pointeur (adresse).",
                            proDeepDive = "Lors d'un appel, chaque fonction empile une Stack Frame contenant ses paramètres et variables locales. Pour modifier plusieurs variables (ex: void echanger(int *a, int *b)), on passe &x, &y et on déréférence via *a et *b. Séparez les déclarations dans module.h (avec include guards #ifndef) et les définitions dans module.c.",
                            commandOrCode = "void echanger(int *a, int *b) {\n    int tmp = *a; *a = *b; *b = tmp;\n}"
                        ),
                        CourseSubChapter(
                            title = "1.2 Tableaux contigus et chaînes terminées par '\\0'",
                            beginnerExplanation = "Un tableau int tab[5] réserve 5 cases numérotées de 0 à 4. Une chaîne char nom[20] est un tableau de caractères fini obligatoirement par le caractère nul '\\0'.",
                            proDeepDive = "Le nom d'un tableau dégénère (array decay) en pointeur vers son premier élément (tab == &tab[0]). L'accès tab[i] équivaut strictement à *(tab + i). Préférez fgets() à gets() (supprimée en C11 pour faille Buffer Overflow) et snprintf() à strcpy()/sprintf() non bornés.",
                            warning = "Lire ou écrire tab[5] dans un tableau de taille 5 corrompt la mémoire adjacente (Buffer Overflow)."
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Pointeurs & Structures (typedef struct)",
                    overview = "Manipuler des objets métiers composites et leurs adresses mémoire.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Maîtriser * et & sans confusion",
                            beginnerExplanation = "& lit l'adresse d'une variable ; * déclare un pointeur (int *p) OU lit la valeur rangée à l'adresse pointée (*p = 42). Toujours initialiser un pointeur inutilisé à NULL.",
                            proDeepDive = "Vérifiez toujours if (p != NULL) avant de déréférencer. Sur architecture 64 bits, sizeof(int*) == 8 octets quel que soit le type pointé ; le type détermine le pas d'incrémentation (p + 1 avance de sizeof(*p) octets) et l'interprétation des bits.",
                            concreteExample = "Un tableau passé à une fonction void afficher(const int *t, size_t n) doit toujours recevoir sa taille n en paramètre."
                        ),
                        CourseSubChapter(
                            title = "2.2 Structures struct et passage efficace par pointeur",
                            beginnerExplanation = "Une struct regroupe plusieurs informations liées (nom, âge, moyenne) sous un seul type personnalisé, comme une fiche d'identité.",
                            proDeepDive = "On utilise . sur une variable structure (etu.moyenne) et -> sur un pointeur vers une structure (ptr->moyenne, raccourci de (*ptr).moyenne). Passer une grosse struct par const Struct* évite de recopier des centaines d'octets sur la Pile. Attention au padding d'alignement mémoire du compilateur.",
                            commandOrCode = "typedef struct { char nom[32]; float moyenne; } Etudiant;\nvoid afficher(const Etudiant *e) { printf(\"%s : %.2f\\n\", e->nom, e->moyenne); }"
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Pointeurs, Mémoire et Structures en C",
                    body = "Le langage C offre un accès direct à la mémoire via les pointeurs (* et &). Une structure (struct) regroupe plusieurs champs hétérogènes ; en associant des fonctions prenant un pointeur vers cette struct, on comprend les fondations de l'encapsulation et de la programmation orientée objet.",
                    keyPoints = listOf("&var donne l'adresse mémoire ; *ptr lit/modifie la valeur pointée", "Utiliser -> sur un pointeur de struct")
                )
            ),
            codeExample = CodeExample(
                title = "Programme C : Structure Étudiant et Pointeur",
                language = "C",
                lines = listOf(
                    CodeLineExplanation(1, "#include <stdio.h>", "Inclut la bibliothèque d'entrée/sortie standard (printf)."),
                    CodeLineExplanation(2, "typedef struct { char nom[30]; float moyenne; } Etudiant;", "Définit une structure regroupant nom et moyenne."),
                    CodeLineExplanation(3, "void bonus(Etudiant *e, float pts) {", "Fonction recevant un pointeur vers Etudiant (passage par adresse)."),
                    CodeLineExplanation(4, "    e->moyenne += pts;", "L'opérateur -> accède au champ via le pointeur."),
                    CodeLineExplanation(5, "}", "Fin de la fonction bonus."),
                    CodeLineExplanation(6, "int main(void) {", "Point d'entrée du programme C."),
                    CodeLineExplanation(7, "    Etudiant etu = {\"Kévin\", 13.5f};", "Instancie et initialise une variable Etudiant."),
                    CodeLineExplanation(8, "    bonus(&etu, 1.5f);", "Passe l'adresse mémoire (&etu) pour modifier l'original."),
                    CodeLineExplanation(9, "    printf(\"%s : %.2f\\n\", etu.nom, etu.moyenne);", "Affiche le résultat formaté (15.00)."),
                    CodeLineExplanation(10, "    return 0;", "Indique au système que l'exécution a réussi.")
                ),
                exercisePrompt = "Ajoutez un tableau de 3 notes dans la structure Etudiant et calculez sa moyenne avec une boucle for.",
                exerciseSolution = "float notes[3]; float s=0; for(int i=0;i<3;i++) s+=e->notes[i]; e->moyenne=s/3.0f;"
            ),
            toolsRequired = listOf("GCC / Clang avec -Wall -Wextra -Werror", "Débogueur GDB ou extension C/C++ VS Code"),
            procedures = listOf(
                CourseProcedure(1, "Déclarer le prototype", "Placez la signature de chaque fonction avant main() ou dans un fichier .h."),
                CourseProcedure(2, "Protéger les lectures de chaînes", "Utilisez fgets(buf, sizeof(buf), stdin) et retirez '\\n' avec strcspn(buf, \"\\n\")."),
                CourseProcedure(3, "Passer les structs par pointeur", "Transmettez &monObjet et utilisez -> pour lire ou modifier ses champs.")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Déréférencement de pointeur non initialisé", "Crash aléatoire ou valeurs corrompues.", "int *p; *p = 10; sans avoir fait pointer p vers une adresse valide.", "Initialisez toujours int *p = NULL; et assignez p = &x; avant *p."),
                CourseErrorSolution("Comparer deux chaînes avec ==", "if (s1 == s2) renvoie faux même pour des textes identiques.", "== compare les adresses mémoire et non les caractères.", "Utilisez strcmp(s1, s2) == 0 depuis <string.h>.")
            ),
            courseSummary = "Les fonctions structurent le code, les tableaux et chaînes ASCIIZ stockent des séquences contiguës indexées à 0, les pointeurs (* / &) permettent le passage par adresse et les structs modélisent des entités complètes manipulées via ->.",
            courseGlossary = listOf(
                GlossaryTerm("Pointeur", "Langage C", "Variable contenant l'adresse mémoire d'une autre variable."),
                GlossaryTerm("Caractère nul ('\\0')", "Langage C", "Octet de valeur 0 marquant la fin d'une chaîne de caractères C."),
                GlossaryTerm("Opérateur flèche (->)", "Langage C", "Accède à un membre d'une structure à partir d'un pointeur sur celle-ci.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP C Intermédiaire : Gestion d'un mini-carnet d'élèves",
                scenario = "Définissez une structure Eleve { char nom[32]; float note; }, saisissez 5 élèves dans un tableau, puis écrivez une fonction Eleve* meilleur(Eleve tab[], int n) qui renvoie un pointeur vers le major de promotion.",
                tasks = listOf(
                    "Créer typedef struct Eleve.",
                    "Implémenter la fonction meilleur() parcourant le tableau.",
                    "Afficher le nom et la note du major depuis main() via ->."
                ),
                detailedSolution = "Eleve* meilleur(Eleve tab[], int n) {\n    Eleve *best = &tab[0];\n    for (int i = 1; i < n; i++) {\n        if (tab[i].note > best->note) best = &tab[i];\n    }\n    return best;\n}"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_c_lang",
                title = "Quiz C Intermédiaire (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.INTERMEDIAIRE,
                timeLimitMinutes = 14,
                questions = listOf(
                    QuizQuestion("qci1", QuestionType.QCM, "Quel est l'indice du dernier élément d'un tableau int t[10] ?", listOf("10", "9", "8", "11"), 1, "", "Les indices vont de 0 à N-1, soit 0 à 9.", "C Intermédiaire"),
                    QuizQuestion("qci2", QuestionType.QCM, "Quelle fonction compare deux chaînes de caractères en C ?", listOf("s1 == s2", "strcmp(s1, s2)", "strcopy(s1, s2)", "strlen(s1, s2)"), 1, "", "strcmp renvoie 0 lorsque les deux chaînes sont identiques.", "C Intermédiaire"),
                    QuizQuestion("qci3", QuestionType.QCM, "Quel caractère termine obligatoirement une chaîne C ?", listOf("'\\n'", "'\\0'", "EOF", "' '"), 1, "", "Le caractère nul '\\0' (code 0) indique la fin de la chaîne.", "C Intermédiaire"),
                    QuizQuestion("qci4", QuestionType.QCM, "Si ptr pointe vers une struct Etudiant, comment accéder au champ nom ?", listOf("ptr.nom", "ptr->nom", "*ptr->nom", "&ptr.nom"), 1, "", "L'opérateur -> déréférence le pointeur et accède au champ.", "C Intermédiaire"),
                    QuizQuestion("qci5", QuestionType.QCM, "Que fait l'instruction int *p = &x; ?", listOf("Stocke la valeur de x dans p", "Stocke l'adresse mémoire de x dans p", "Multiplie x par p", "Libère x"), 1, "", "&x donne l'adresse de x, stockée dans le pointeur p.", "C Intermédiaire"),
                    QuizQuestion("qci6", QuestionType.VRAI_FAUX, "Passer une variable par valeur permet à la fonction de modifier directement l'original chez l'appelant.", listOf("Vrai", "Faux"), 1, "", "Par valeur, seule une copie est transmise ; il faut passer un pointeur pour modifier l'original.", "C Intermédiaire"),
                    QuizQuestion("qci7", QuestionType.QCM, "Quelle fonction remplace avantageusement gets() pour lire une ligne au clavier ?", listOf("scanf(\"%s\")", "fgets()", "puts()", "strcat()"), 1, "", "fgets borne le nombre d'octets lus et protège contre les débordements.", "C Intermédiaire"),
                    QuizQuestion("qci8", QuestionType.QCM, "Que signifie le mot-clé const devant un paramètre (const Etudiant *e) ?", listOf("La fonction ne peut pas modifier les champs via e", "e vaut NULL", "La variable est globale", "e est alloué sur le Heap"), 0, "", "const garantit une lecture seule sécurisée.", "C Intermédiaire"),
                    QuizQuestion("qci9", QuestionType.QCM, "À quoi équivaut tab[3] en arithmétique de pointeurs ?", listOf("*(tab + 3)", "*tab + 3", "&tab + 3", "tab->3"), 0, "", "L'indexation tab[i] est strictement synonyme de *(tab + i).", "C Intermédiaire"),
                    QuizQuestion("qci10", QuestionType.QCM, "Quelle valeur faut-il assigner à un pointeur qui ne pointe vers rien ?", listOf("0xFFFF", "NULL", "-1", "void"), 1, "", "NULL garantit un état testable avant déréférencement.", "C Intermédiaire")
                )
            )
        ),
        AcademyCourse(
            id = "prog_c_avance",
            title = "Langage C (Avancé) : Mémoire dynamique, Listes chaînées & Fichiers",
            department = Department.PROGRAMMATION,
            level = CourseLevel.AVANCE,
            subjectCategory = "Langage C",
            durationMinutes = 70,
            summary = "Maîtrise experte de la mémoire Heap (malloc, calloc, realloc, free), structures de données dynamiques (listes chaînées) et persistance fichiers (FILE*).",
            introduction = "Les applications système réelles ignorent à la compilation combien d'utilisateurs ou d'enregistrements seront traités. Ce niveau avancé vous apprend à allouer dynamiquement sur le Tas (Heap), construire des listes chaînées, éliminer toute fuite mémoire avec Valgrind/ASan, et sauvegarder des données binaires ou textuelles sur disque via FILE*.",
            objectives = listOf(
                "Utiliser malloc, calloc, realloc et free sans fuite mémoire ni Use-After-Free.",
                "Implémenter une liste simplement chaînée (ajout, parcours, suppression, libération).",
                "Lire et écrire des fichiers texte et binaires (fopen, fprintf, fread, fwrite, fclose).",
                "Auditer un programme C avec AddressSanitizer (-fsanitize=address) ou Valgrind."
            ),
            prerequisites = listOf(
                "Maîtrise des pointeurs (*, &) et des structures (typedef struct)."
            ),
            diagramType = CourseDiagramType.C_MEMORY_LAYOUT,
            diagramCaption = "Allocation dynamique sur le Heap via malloc() pilotée par un pointeur résidant sur la Stack.",
            chapters = listOf(
                CourseChapter(
                    number = 1,
                    title = "Gestion dynamique du Tas (Heap) & Sécurité mémoire",
                    overview = "Allouer la juste quantité de RAM à l'exécution et la restituer proprement.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "1.1 malloc, calloc, realloc et règle d'or du free()",
                            beginnerExplanation = "malloc réserve un bloc de mémoire de la taille voulue ; calloc le remplit de zéros ; realloc l'agrandit ou le réduit ; free le rend au système quand on n'en a plus besoin.",
                            proDeepDive = "Toujours tester le retour de malloc (if (!ptr) exit(EXIT_FAILURE)). Ne jamais écrire ptr = realloc(ptr, ...) directement : utilisez un pointeur temporaire pour ne pas perdre l'ancien bloc si realloc échoue et renvoie NULL. Après free(ptr), affectez immédiatement ptr = NULL pour neutraliser les pointeurs fous (Dangling Pointers).",
                            commandOrCode = "int *arr = calloc(n, sizeof(int));\nif (!arr) return 1;\n/* utilisation */\nfree(arr);\narr = NULL;"
                        ),
                        CourseSubChapter(
                            title = "1.2 Détection de fuites : AddressSanitizer & Valgrind",
                            beginnerExplanation = "Si on oublie free(), le programme consomme de plus en plus de RAM jusqu'au crash. Des outils automatiques repèrent l'ligne exacte de l'oubli.",
                            proDeepDive = "Compiler avec gcc -g -fsanitize=address,undefined repère instantanément Heap Buffer Overflow, Use-After-Free et Memory Leaks dès la fin du programme.",
                            commandOrCode = "gcc -g -Wall -fsanitize=address,undefined app.c -o app && ./app"
                        )
                    )
                ),
                CourseChapter(
                    number = 2,
                    title = "Listes chaînées & Fichiers (FILE*)",
                    overview = "Structures dynamiques extensibles et persistance sur disque.",
                    subChapters = listOf(
                        CourseSubChapter(
                            title = "2.1 Liste simplement chaînée : Nœuds et pointeur suivant",
                            beginnerExplanation = "Au lieu d'un tableau de taille fixe, chaque élément (Nœud) contient sa donnée et l'adresse du nœud suivant, comme des wagons accrochés les uns aux autres.",
                            proDeepDive = "Insertion en tête en O(1), parcours linéaire en O(n). Lors de la destruction complète de la liste, sauvegardez next = curr->suivant AVANT d'appeler free(curr), sous peine de lire une mémoire déjà libérée.",
                            commandOrCode = "typedef struct Noeud { int val; struct Noeud *suivant; } Noeud;"
                        ),
                        CourseSubChapter(
                            title = "2.2 Entrées/Sorties fichiers (stdio.h)",
                            beginnerExplanation = "fopen ouvre un fichier en lecture ('r'), écriture ('w') ou ajout ('a'). fclose sauvegarde les tampons et libère le descripteur OS.",
                            proDeepDive = "Pour sérialiser des structures directement sur disque sans conversion texte, utilisez les modes binaires 'rb'/'wb' avec fread() et fwrite(). Toujours vérifier if (!f) perror(\"fopen\") pour diagnostiquer les erreurs de permission ou fichier absent."
                        )
                    )
                )
            ),
            sections = listOf(
                LessonSection(
                    heading = "Heap, Listes chaînées & FILE*",
                    body = "Le Heap permet des structures de taille dynamique comme les listes chaînées ou arbres, à condition de libérer chaque nœud avec free() et de fermer tout FILE* avec fclose().",
                    keyPoints = listOf("calloc initialise à zéro", "Toujours garder suivant avant free()", "Tester NULL sur malloc/fopen")
                )
            ),
            codeExample = CodeExample(
                title = "Allocation dynamique d'un tableau et sauvegarde fichier",
                language = "C",
                lines = listOf(
                    CodeLineExplanation(1, "#include <stdio.h>\n#include <stdlib.h>", "Inclut stdio pour FILE* et stdlib pour malloc/free."),
                    CodeLineExplanation(2, "int main(void) {", "Début du programme."),
                    CodeLineExplanation(3, "    int n = 4; int *t = malloc((size_t)n * sizeof *t);", "Alloue dynamiquement 4 entiers sur le Heap."),
                    CodeLineExplanation(4, "    if (!t) return 1;", "Vérifie que l'allocation a réussi."),
                    CodeLineExplanation(5, "    for (int i = 0; i < n; i++) t[i] = (i + 1) * 10;", "Remplit le tableau dynamique."),
                    CodeLineExplanation(6, "    FILE *f = fopen(\"scores.txt\", \"w\");", "Ouvre le fichier scores.txt en écriture."),
                    CodeLineExplanation(7, "    if (f) { for (int i = 0; i < n; i++) fprintf(f, \"%d\\n\", t[i]); fclose(f); }", "Écrit chaque valeur puis ferme le flux."),
                    CodeLineExplanation(8, "    free(t); t = NULL;", "Libère la RAM et remet le pointeur à NULL."),
                    CodeLineExplanation(9, "    return 0;", "Fin propre sans fuite mémoire.")
                )
            ),
            toolsRequired = listOf("GCC / Clang avec support -fsanitize=address", "Valgrind (Linux) pour l'audit mémoire"),
            procedures = listOf(
                CourseProcedure(1, "Allouer proprement", "Utilisez sizeof *ptr dans malloc(n * sizeof *ptr) pour éviter les erreurs de type."),
                CourseProcedure(2, "Vérifier NULL systématiquement", "Traitez l'échec d'allocation et l'échec de fopen() avant toute utilisation."),
                CourseProcedure(3, "Auditer avec AddressSanitizer", "Exécutez le binaire compilé avec -fsanitize=address pour garantir 0 leak.", "gcc -g -fsanitize=address app.c -o app && ./app")
            ),
            commonErrors = listOf(
                CourseErrorSolution("Use-After-Free dans une boucle de libération", "Crash ou corruption lors de la destruction d'une liste chaînée.", "Écrire free(p); p = p->suivant; accède à p déjà libéré.", "Faites Noeud *tmp = p->suivant; free(p); p = tmp;"),
                CourseErrorSolution("Double Free", "Aborted (core dumped) à la fin du programme.", "Appeler free(ptr) deux fois sur la même adresse.", "Mettez ptr = NULL immédiatement après free(ptr).")
            ),
            courseSummary = "Le C avancé repose sur l'allocation explicite du Heap (malloc/calloc/realloc/free), les structures auto-référencées (listes chaînées), l'utilisation rigoureuse des flux FILE* et la vérification automatique via Sanitizer.",
            courseGlossary = listOf(
                GlossaryTerm("Tas (Heap)", "Mémoire", "Zone mémoire allouée dynamiquement à la demande durant l'exécution et gérée manuellement en C."),
                GlossaryTerm("Fuite mémoire (Leak)", "Mémoire", "Mémoire allouée avec malloc qui n'est jamais rendue via free()."),
                GlossaryTerm("Dangling Pointer", "Mémoire", "Pointeur pointant encore vers une zone mémoire déjà libérée.")
            ),
            practicalExercise = PracticalExercise(
                title = "TP C Avancé : Liste chaînée d'étudiants + libération complète",
                scenario = "Implémentez une liste simplement chaînée d'entiers avec deux fonctions : Noeud* ajouter_tete(Noeud *tete, int v) et void liberer_liste(Noeud *tete), puis vérifiez l'absence de fuite mémoire.",
                tasks = listOf(
                    "Allouer chaque nouveau nœud via malloc(sizeof(Noeud)).",
                    "Chaîner nouveau->suivant = tete et retourner nouveau.",
                    "Libérer tous les nœuds sans Use-After-Free."
                ),
                detailedSolution = "Noeud* ajouter_tete(Noeud *tete, int v) {\n    Noeud *n = malloc(sizeof *n);\n    if (!n) return tete;\n    n->val = v; n->suivant = tete;\n    return n;\n}\nvoid liberer_liste(Noeud *tete) {\n    while (tete) { Noeud *suiv = tete->suivant; free(tete); tete = suiv; }\n}"
            ),
            embeddedQuiz = QuizExam(
                id = "quiz_prog_c_avance",
                title = "Quiz C Avancé (10 questions)",
                department = Department.PROGRAMMATION,
                level = CourseLevel.AVANCE,
                timeLimitMinutes = 15,
                questions = listOf(
                    QuizQuestion("qca1", QuestionType.QCM, "Quelle différence majeure distingue calloc() de malloc() ?", listOf("calloc libère automatiquement", "calloc initialise les octets alloués à zéro", "malloc alloue sur la Stack", "Aucune différence"), 1, "", "calloc(n, size) met toute la zone allouée à 0.", "C Avancé"),
                    QuizQuestion("qca2", QuestionType.QCM, "Que faut-il faire immédiatement après free(p) par bonne pratique ?", listOf("p = 0;", "p = NULL;", "realloc(p, 0);", "fclose(p);"), 1, "", "Mettre p = NULL évite tout Use-After-Free ou Double Free accidentel.", "C Avancé"),
                    QuizQuestion("qca3", QuestionType.QCM, "Dans quelle zone mémoire réside un bloc retourné par malloc() ?", listOf("La Pile (Stack)", "Le Tas (Heap)", "Le segment Code (.text)", "Les registres CPU"), 1, "", "Les allocations dynamiques utilisent le Tas (Heap).", "C Avancé"),
                    QuizQuestion("qca4", QuestionType.QCM, "Quel mode fopen() ouvre un fichier texte pour ajouter à la fin sans écraser ?", listOf("\"w\"", "\"r\"", "\"a\"", "\"wb\""), 2, "", "\"a\" (append) ajoute en fin de fichier.", "C Avancé"),
                    QuizQuestion("qca5", QuestionType.VRAI_FAUX, "En C, la libération des nœuds d'une liste chaînée nécessite de sauvegarder curr->suivant avant free(curr).", listOf("Vrai", "Faux"), 0, "", "Sinon lire curr->suivant après free(curr) est un Use-After-Free.", "C Avancé"),
                    QuizQuestion("qca6", QuestionType.QCM, "Pourquoi utiliser un pointeur temporaire avec realloc(ptr, nouvelle_taille) ?", listOf("Parce que realloc modifie aussi Stack", "Si realloc échoue et renvoie NULL, on ne perd pas l'adresse originale de ptr", "realloc est asynchrone", "Pour doubler la vitesse"), 1, "", "Conserver l'ancien pointeur évite une fuite mémoire si realloc échoue.", "C Avancé"),
                    QuizQuestion("qca7", QuestionType.QCM, "Quel couple de fonctions lit/écrit des blocs binaires bruts dans un FILE* ?", listOf("printf / scanf", "fread / fwrite", "fgets / fputs", "getc / putc"), 1, "", "fread et fwrite transfèrent directement des blocs d'octets bruts.", "C Avancé"),
                    QuizQuestion("qca8", QuestionType.QCM, "Quelle option GCC active AddressSanitizer à l'exécution ?", listOf("-fsanitize=address", "-Wall", "-O3", "-static"), 0, "", "-fsanitize=address détecte débordements, UAF et fuites mémoire.", "C Avancé"),
                    QuizQuestion("qca9", QuestionType.QCM, "Quelle est la complexité d'une insertion en tête dans une liste simplement chaînée ?", listOf("O(n)", "O(log n)", "O(1)", "O(n^2)"), 2, "", "Il suffit de relier le nouveau nœud à l'ancienne tête en temps constant O(1).", "C Avancé"),
                    QuizQuestion("qca10", QuestionType.QCM, "Que risque-t-on si on oublie fclose(f) après une écriture ?", listOf("Le tampon mémoire peut ne pas être écrit sur disque et le descripteur reste bloqué", "Le compilateur refuse de compiler", "La RAM est doublée", "Rien du tout"), 0, "", "fclose() vide les buffers d'écriture (flush) et libère le descripteur OS.", "C Avancé")
                )
            )
        )
    )
    }
}
