package com.sunflow.reignited.aperture.features.awakening.courses.psyopsbite

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun psyopsBiteCourse(): GenericCourseData = GenericCourseData(
    id = "psyops_bite",
    title = "Psyops Bite-Sized",
    subtitle = "Quick psychological operation awareness",
    modules = listOf(
        GenericModule("Spot It Fast", listOf(GenericLesson("5-second psyop test"), GenericLesson("Emotional manipulation signs"), GenericLesson("Media trigger patterns"))),
    )
)
