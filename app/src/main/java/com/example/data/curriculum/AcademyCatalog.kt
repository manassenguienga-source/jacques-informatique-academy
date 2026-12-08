package com.example.data.curriculum

import com.example.domain.model.AcademyCourse
import com.example.domain.model.BadgeDefinition
import com.example.domain.model.CourseLevel
import com.example.domain.model.CustomCourseDto
import com.example.domain.model.CustomQuizDto
import com.example.domain.model.Department
import com.example.domain.model.GlossaryTerm
import com.example.domain.model.LessonSection
import com.example.domain.model.LibraryDocDto
import com.example.domain.model.LibraryResource
import com.example.domain.model.PracticalLabTp
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizExam
import com.example.domain.model.QuizQuestion

object AcademyCatalog {
    val builtInCourses: List<AcademyCourse> by lazy {
        MaintenanceCurriculum.courses +
            OsCurriculum.courses +
            NetworkAndCyberCurriculum.courses +
            ProgrammingAndSchoolCurriculum.courses
    }

    val practicalLabs: List<PracticalLabTp> by lazy { LabsQuizzesAndLibraryCatalog.practicalLabs }
    val builtInQuizzes: List<QuizExam> by lazy { LabsQuizzesAndLibraryCatalog.quizzes }
    val builtInLibrary: List<LibraryResource> by lazy { LabsQuizzesAndLibraryCatalog.libraryResources }
    val glossary: List<GlossaryTerm> by lazy { LabsQuizzesAndLibraryCatalog.glossaryTerms }
    val badges: List<BadgeDefinition> by lazy { LabsQuizzesAndLibraryCatalog.badges }

    fun mapCloudCourse(dto: CustomCourseDto): AcademyCourse {
        val dept = Department.entries.firstOrNull { it.name == dto.department } ?: Department.H4
        val lvl = CourseLevel.entries.firstOrNull { it.name == dto.level } ?: CourseLevel.H4
        return AcademyCourse(
            id = "cloud_${dto.id}",
            title = dto.title,
            department = dept,
            level = lvl,
            subjectCategory = dto.subjectType,
            durationMinutes = dto.durationMinutes.toInt().coerceAtLeast(5),
            summary = dto.summary,
            sections = listOf(
                LessonSection(
                    heading = "Contenu officiel vérifié (${dto.subjectType})",
                    body = dto.contentMarkdown
                )
            ),
            isFromCloud = true
        )
    }

    fun mapCloudLibraryDoc(dto: LibraryDocDto): LibraryResource {
        val lvl = CourseLevel.entries.firstOrNull { it.name == dto.level } ?: CourseLevel.DEBUTANT
        return LibraryResource(
            id = "cloud_lib_${dto.id}",
            title = dto.title,
            category = dto.category,
            level = lvl,
            docType = dto.docType,
            summary = dto.summary,
            content = dto.bodyContent,
            isFromCloud = true
        )
    }

    fun mapCloudQuiz(dto: CustomQuizDto): QuizExam {
        val dept = Department.entries.firstOrNull { it.name == dto.department } ?: Department.RESEAUX
        val lvl = CourseLevel.entries.firstOrNull { it.name == dto.level } ?: CourseLevel.INTERMEDIAIRE
        val parsedQuestions = dto.questions.mapIndexed { idx, map ->
            val prompt = map["prompt"] as? String ?: "Question ${idx + 1}"
            @Suppress("UNCHECKED_CAST")
            val options = (map["options"] as? List<*>)?.mapNotNull { it as? String } ?: emptyList()
            val correctIdx = (map["correctIndex"] as? Number)?.toInt() ?: 0
            val explanation = map["explanation"] as? String ?: ""
            val topicTag = map["topicTag"] as? String ?: dept.shortLabel
            QuizQuestion(
                id = "cq_${dto.id}_$idx",
                type = QuestionType.QCM,
                prompt = prompt,
                options = options,
                correctOptionIndex = correctIdx.coerceIn(0, (options.size - 1).coerceAtLeast(0)),
                explanation = explanation,
                topicTag = topicTag
            )
        }
        return QuizExam(
            id = "cloud_quiz_${dto.id}",
            title = dto.title,
            department = dept,
            level = lvl,
            timeLimitMinutes = dto.timeLimitMinutes.toInt().coerceIn(1, 180),
            questions = parsedQuestions,
            isFromCloud = true
        )
    }
}
