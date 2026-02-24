package com.sunflow.reignited.aperture.features.awakening.courses.psyopsdetector

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun psyopsDetectorCourse(): GenericCourseData = GenericCourseData(
    id = "psyops_detector",
    title = "Psyops Detector",
    subtitle = "Build your internal BS detector",
    modules = listOf(
        GenericModule("Detection Framework", listOf(GenericLesson("Logical fallacy radar"), GenericLesson("Source verification"), GenericLesson("Narrative analysis"))),
        GenericModule("Advanced Detection", listOf(GenericLesson("Controlled opposition"), GenericLesson("Limited hangout"), GenericLesson("Hegelian dialectic"))),
    )
)
