package com.example.data.curriculum

import com.example.domain.model.AcademyCourse

object MaintenanceCurriculum {
    val courses: List<AcademyCourse> by lazy {
        MaintenanceArchAndHwCourses.courses + MaintenanceSwAndDiagCourses.courses
    }
}
