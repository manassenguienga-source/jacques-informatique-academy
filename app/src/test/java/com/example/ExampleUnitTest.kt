package com.example

import com.example.data.curriculum.AcademyCatalog
import com.example.domain.model.CourseLevel
import com.example.domain.model.Department
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun builtInCatalog_has32UniqueCoursesCoveringAll3LevelsAndCompletePedagogy() {
        val courses = AcademyCatalog.builtInCourses
        assertEquals("Catalog must contain exactly 32 built-in courses", 32, courses.size)
        assertEquals(
            "Every course ID must be unique",
            courses.size,
            courses.map { it.id }.distinct().size
        )

        // Verify all 3 progression levels exist
        assertTrue(courses.any { it.level == CourseLevel.DEBUTANT })
        assertTrue(courses.any { it.level == CourseLevel.INTERMEDIAIRE })
        assertTrue(courses.any { it.level == CourseLevel.AVANCE })

        // Verify every single one of the 32 courses has complete structure
        courses.forEach { course ->
            assertTrue("${course.id} must have non-blank title", course.title.isNotBlank())
            assertTrue("${course.id} must have objectives", course.objectives.isNotEmpty())
            assertTrue("${course.id} must have prerequisites", course.prerequisites.isNotEmpty())
            assertTrue("${course.id} must have structured chapters", course.chapters.isNotEmpty())
            course.chapters.forEach { ch ->
                assertTrue("${course.id} ch${ch.number} must have subChapters", ch.subChapters.isNotEmpty())
            }
            assertTrue("${course.id} must have toolsRequired", course.toolsRequired.isNotEmpty())
            assertTrue("${course.id} must have procedures", course.procedures.isNotEmpty())
            assertTrue("${course.id} must have commonErrors", course.commonErrors.isNotEmpty())
            assertTrue("${course.id} must have courseSummary", course.courseSummary.isNotBlank())
            assertTrue("${course.id} must have courseGlossary", course.courseGlossary.isNotEmpty())

            val exercise = course.practicalExercise
            assertNotNull("${course.id} must have a practicalExercise", exercise)
            assertTrue("${course.id} exercise must have detailedSolution", exercise!!.detailedSolution.isNotBlank())

            val quiz = course.embeddedQuiz
            assertNotNull("${course.id} must have an embeddedQuiz", quiz)
            assertTrue(
                "${course.id} embeddedQuiz must have at least 10 questions (found ${quiz!!.questions.size})",
                quiz.questions.size >= 10
            )
            quiz.questions.forEach { q ->
                assertTrue("${course.id}/${q.id} must have explanation", q.explanation.isNotBlank())
                if (q.options.isNotEmpty()) {
                    assertTrue(
                        "${course.id}/${q.id} correctOptionIndex out of bounds",
                        q.correctOptionIndex in q.options.indices
                    )
                }
            }
        }
    }

    @Test
    fun builtInQuizzesAndLabs_areUniqueAndNonEmpty() {
        val quizzes = AcademyCatalog.builtInQuizzes
        assertTrue("Built-in quizzes should not be empty", quizzes.isNotEmpty())
        assertEquals(
            "Every quiz ID must be unique",
            quizzes.size,
            quizzes.map { it.id }.distinct().size
        )

        val labs = AcademyCatalog.practicalLabs
        assertEquals("Catalog must contain 13 practical labs", 13, labs.size)
        assertEquals(
            "Every lab ID must be unique",
            labs.size,
            labs.map { it.id }.distinct().size
        )
    }

    @Test
    fun technicalDepartments_eachCoverBeginnerIntermediateAndAdvancedLevels() {
        val departments = listOf(
            Department.MAINTENANCE,
            Department.OS,
            Department.RESEAUX,
            Department.PROGRAMMATION,
            Department.CYBERSECURITE
        )
        departments.forEach { dept ->
            val deptCourses = AcademyCatalog.builtInCourses.filter { it.department == dept }
            assertTrue(
                "${dept.name} should have DEBUTANT, INTERMEDIAIRE and AVANCE courses",
                deptCourses.any { it.level == CourseLevel.DEBUTANT } &&
                    deptCourses.any { it.level == CourseLevel.INTERMEDIAIRE } &&
                    deptCourses.any { it.level == CourseLevel.AVANCE }
            )
        }
    }
}
