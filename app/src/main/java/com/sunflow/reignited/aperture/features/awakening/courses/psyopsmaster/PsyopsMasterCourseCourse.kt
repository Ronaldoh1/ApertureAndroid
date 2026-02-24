package com.sunflow.reignited.aperture.features.awakening.courses.psyopsmaster

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun psyopsMasterCourse(): GenericCourseData = GenericCourseData(
    id = "psyops_master",
    title = "Psyops Master Class",
    subtitle = "Full-spectrum awareness training",
    modules = listOf(
        GenericModule("History of Psyops", listOf(GenericLesson("MKUltra to social media"), GenericLesson("Operation Mockingbird"), GenericLesson("Manufactured consent"))),
        GenericModule("Counter-Intelligence", listOf(GenericLesson("Information warfare defense"), GenericLesson("Sovereign media diet"), GenericLesson("Teaching others"))),
    )
)
