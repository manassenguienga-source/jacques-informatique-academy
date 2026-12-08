package com.example.data.curriculum

import com.example.domain.model.AcademyCourse

object OsCurriculum {
    val courses: List<AcademyCourse> by lazy {
        WindowsCurriculum.courses + LinuxCurriculum.courses
    }
}
