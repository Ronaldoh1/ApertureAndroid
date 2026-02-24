package com.sunflow.reignited.aperture.features.awakening.courses.psyopswarfare

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun psyopsWarfareCourse(): GenericCourseData = GenericCourseData(
    id = "psyops_warfare",
    title = "Psyops Warfare",
    subtitle = "How wars are sold to the public",
    modules = listOf(
        GenericModule("Manufacturing Wars", listOf(GenericLesson("Gulf of Tonkin"), GenericLesson("WMDs that never existed"), GenericLesson("Atrocity propaganda"))),
        GenericModule("Modern Warfare", listOf(GenericLesson("Information warfare"), GenericLesson("Economic warfare"), GenericLesson("Consciousness warfare"))),
    )
)
