package com.sunflow.reignited.aperture.features.awakening.courses.exposingmatrix

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun exposingMatrixCourse(): GenericCourseData = GenericCourseData(
    id = "exposing_matrix",
    title = "Exposing The Matrix",
    subtitle = "See the code behind the simulation",
    modules = listOf(
        GenericModule("System Architecture", listOf(GenericLesson("The matrix of control"), GenericLesson("Programming layers"), GenericLesson("Exit protocols"))),
        GenericModule("Red Pill Integration", listOf(GenericLesson("Pattern recognition mastery"), GenericLesson("Living outside the matrix"), GenericLesson("Teaching others to see"))),
    )
)
