package com.sunflow.reignited.aperture.features.awakening.courses.alchemyunveiledbite

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun alchemyUnveiledBiteCourse(): GenericCourseData = GenericCourseData(
    id = "alchemy_unveiled_bite",
    title = "Alchemy Bite-Sized",
    subtitle = "Quick alchemical insights",
    modules = listOf(
        GenericModule("Quick Transmutations", listOf(GenericLesson("Daily alchemical practice"), GenericLesson("Transmuting emotions"), GenericLesson("The emerald formula"))),
    )
)
