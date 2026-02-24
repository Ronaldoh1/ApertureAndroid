package com.sunflow.reignited.aperture.features.awakening.courses.democracydecodedc2

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun democracyDecodedC2Course(): GenericCourseData = GenericCourseData(
    id = "democracy_decoded_c2",
    title = "Democracy Decoded II",
    subtitle = "Money in Politics",
    modules = listOf(
        GenericModule("Follow The Money", listOf(GenericLesson("Super PACs decoded"), GenericLesson("Citizens United impact"), GenericLesson("Corporate personhood"))),
        GenericModule("Taking It Back", listOf(GenericLesson("Campaign finance reform"), GenericLesson("Ranked choice voting"), GenericLesson("Direct democracy models"))),
    )
)
