package com.example.domain.model

enum class Department(
    val title: String,
    val shortLabel: String,
    val subtitle: String
) {
    MAINTENANCE("Maintenance Informatique", "Maintenance", "Architecture, matériel, logiciel & dépannage"),
    OS("Systèmes d'Exploitation", "Systèmes OS", "Windows 10/11 & Linux (Ubuntu, Zorin, Mint, Kali)"),
    RESEAUX("Réseaux Informatiques", "Réseaux", "OSI, TCP/IP, IPv4/IPv6, VLAN, Câblage & Cisco PT"),
    PROGRAMMATION("Programmation", "Code & Dev", "Algorithmique, C, Python, Web & Android Kotlin"),
    H3("Série H3", "H3", "Espace scolaire technique H3 (Congo-Brazzaville)"),
    H4("Série H4", "H4", "Espace scolaire technique H4 (Congo-Brazzaville)"),
    H5("Série H5", "H5", "Espace scolaire technique H5 (Congo-Brazzaville)"),
    CYBERSECURITE("Cybersécurité", "Cybersécurité", "Protection, réseaux & laboratoires autorisés")
}

enum class CourseLevel(val label: String) {
    DEBUTANT("Débutant"),
    INTERMEDIAIRE("Intermédiaire"),
    AVANCE("Avancé"),
    H3("Série H3"),
    H4("Série H4"),
    H5("Série H5"),
    PRO("Professionnel")
}

enum class CourseDiagramType {
    NONE,
    VON_NEUMANN,
    PC_BOOT_POST,
    PC_PSU_RAILS,
    THERMAL_COOLING,
    OSI_ENCAPSULATION,
    CISCO_VLAN_TRUNK,
    RJ45_T568B,
    C_MEMORY_LAYOUT,
    WEB_BOX_MODEL,
    LINUX_FHS_PERMS,
    CYBER_CIA_DEFENSE
}

data class CodeLineExplanation(
    val lineNumber: Int,
    val code: String,
    val explanation: String
)

data class CodeExample(
    val title: String,
    val language: String,
    val lines: List<CodeLineExplanation>,
    val exercisePrompt: String = "",
    val exerciseSolution: String = ""
)

data class TroubleshootingCase(
    val title: String,
    val symptoms: List<String>,
    val causes: List<String>,
    val toolsRequired: List<String>,
    val diagnosisSteps: List<String>,
    val solutions: List<String>,
    val precautions: List<String>
)

data class OsGuideStep(
    val stepNumber: Int,
    val title: String,
    val detail: String,
    val command: String = "",
    val riskWarning: String = ""
)

data class LessonSection(
    val heading: String,
    val body: String,
    val keyPoints: List<String> = emptyList(),
    val warning: String = "",
    val commandBlock: String = ""
)

data class CourseSubChapter(
    val title: String,
    val beginnerExplanation: String,
    val proDeepDive: String,
    val concreteExample: String = "",
    val commandOrCode: String = "",
    val warning: String = ""
)

data class CourseChapter(
    val number: Int,
    val title: String,
    val overview: String,
    val subChapters: List<CourseSubChapter>
)

data class CourseProcedure(
    val stepNumber: Int,
    val title: String,
    val instruction: String,
    val command: String = "",
    val caution: String = ""
)

data class CourseErrorSolution(
    val errorTitle: String,
    val symptom: String,
    val rootCause: String,
    val solution: String
)

data class PracticalExercise(
    val title: String,
    val scenario: String,
    val tasks: List<String>,
    val detailedSolution: String
)

data class AcademyCourse(
    val id: String,
    val title: String,
    val department: Department,
    val level: CourseLevel,
    val subjectCategory: String,
    val durationMinutes: Int,
    val summary: String,
    val sections: List<LessonSection>,
    val troubleshooting: TroubleshootingCase? = null,
    val osSteps: List<OsGuideStep> = emptyList(),
    val codeExample: CodeExample? = null,
    val isFromCloud: Boolean = false,
    // Comprehensive 15-section pedagogical fields
    val introduction: String = "",
    val objectives: List<String> = emptyList(),
    val prerequisites: List<String> = emptyList(),
    val chapters: List<CourseChapter> = emptyList(),
    val diagramType: CourseDiagramType = CourseDiagramType.NONE,
    val diagramCaption: String = "",
    val toolsRequired: List<String> = emptyList(),
    val procedures: List<CourseProcedure> = emptyList(),
    val commonErrors: List<CourseErrorSolution> = emptyList(),
    val courseSummary: String = "",
    val courseGlossary: List<GlossaryTerm> = emptyList(),
    val embeddedQuiz: QuizExam? = null,
    val practicalExercise: PracticalExercise? = null
)

data class PracticalLabTp(
    val id: String,
    val title: String,
    val department: Department,
    val level: CourseLevel,
    val objective: String,
    val materials: List<String>,
    val prerequisites: List<String>,
    val instructions: String,
    val detailedSteps: List<String>,
    val expectedResult: String,
    val commonErrors: List<String>,
    val correction: String,
    val validationQuestions: List<String>,
    val simulatorTag: String = ""
)

enum class QuestionType {
    QCM,
    VRAI_FAUX,
    OUVERT,
    PRATIQUE
}

data class QuizQuestion(
    val id: String,
    val type: QuestionType,
    val prompt: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val openSampleAnswer: String = "",
    val explanation: String,
    val topicTag: String
)

data class QuizExam(
    val id: String,
    val title: String,
    val department: Department,
    val level: CourseLevel,
    val timeLimitMinutes: Int,
    val isCertificationPrep: Boolean = false,
    val certificationLabel: String = "",
    val questions: List<QuizQuestion>,
    val isFromCloud: Boolean = false
)

data class LibraryResource(
    val id: String,
    val title: String,
    val category: String,
    val level: CourseLevel,
    val docType: String,
    val summary: String,
    val content: String,
    val isFromCloud: Boolean = false
)

data class GlossaryTerm(
    val term: String,
    val category: String,
    val definition: String
)

data class BadgeDefinition(
    val id: String,
    val title: String,
    val description: String,
    val requiredXp: Int
)
