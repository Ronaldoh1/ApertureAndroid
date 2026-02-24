package com.sunflow.reignited.aperture.features.awakening.courses.democracydecodedc3

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun democracyDecodedC3Course(): GenericCourseData = GenericCourseData(
    id = "democracy_decoded_c3",
    title = "Democracy Decoded III",
    subtitle = "What's broken, what's better, how we get there",
    modules = listOf(
        GenericModule("Systemic Failures", listOf(GenericLesson("Two-party trap"), GenericLesson("Media manufacture consent"), GenericLesson("Voter suppression"))),
        GenericModule("New Paradigms", listOf(GenericLesson("Decentralized governance"), GenericLesson("Liquid democracy"), GenericLesson("Conscious citizenship"))),
    )
)
