package com.sunflow.reignited.aperture.features.awakening.courses.democracydecodedc1

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun democracyDecodedC1Course(): GenericCourseData = GenericCourseData(
    id = "democracy_decoded_c1",
    title = "Democracy Decoded I",
    subtitle = "The system nobody fully explained to you",
    modules = listOf(
        GenericModule("Foundations", listOf(GenericLesson("Republic vs Democracy"), GenericLesson("Electoral college decoded"), GenericLesson("Lobbying exposed"))),
        GenericModule("Hidden Mechanics", listOf(GenericLesson("Dark money flows"), GenericLesson("Gerrymandering"), GenericLesson("Revolving door politics"))),
    )
)
