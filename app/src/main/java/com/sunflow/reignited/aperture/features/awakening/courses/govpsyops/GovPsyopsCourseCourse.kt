package com.sunflow.reignited.aperture.features.awakening.courses.govpsyops

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun govPsyopsCourse(): GenericCourseData = GenericCourseData(
    id = "gov_psyops",
    title = "Government Psyops",
    subtitle = "Declassified mind control programs",
    modules = listOf(
        GenericModule("Declassified Files", listOf(GenericLesson("MKUltra documents"), GenericLesson("COINTELPRO"), GenericLesson("Operation Northwoods"))),
        GenericModule("Modern Programs", listOf(GenericLesson("Social media manipulation"), GenericLesson("Algorithmic radicalization"), GenericLesson("Digital psyops"))),
    )
)
