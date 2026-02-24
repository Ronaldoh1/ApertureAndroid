package com.sunflow.reignited.aperture.features.awakening.courses.surveillancestate

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun surveillanceStateCourse(): GenericCourseData = GenericCourseData(
    id = "surveillance_state",
    title = "Surveillance State",
    subtitle = "When safety becomes a cage",
    modules = listOf(
        GenericModule("The Architecture", listOf(GenericLesson("NSA programs exposed"), GenericLesson("Smart devices as surveillance"), GenericLesson("Social credit systems"))),
        GenericModule("Digital Resistance", listOf(GenericLesson("Encrypted communication"), GenericLesson("Privacy tools"), GenericLesson("Sovereign digital identity"))),
    )
)
