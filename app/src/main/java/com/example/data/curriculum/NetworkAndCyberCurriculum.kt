package com.example.data.curriculum

import com.example.domain.model.AcademyCourse

object NetworkAndCyberCurriculum {
    val courses: List<AcademyCourse> by lazy {
        NetworkCurriculum.courses + CyberCurriculum.courses
    }
}
