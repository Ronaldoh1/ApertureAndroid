package com.sunflow.reignited.aperture.features.awakening.courses.thothshiddenteachings

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun thotsHiddenTeachingsCourse(): GenericCourseData = GenericCourseData(
    id = "thoths_hidden_teachings",
    title = "Thoth's Hidden Teachings",
    subtitle = "What was removed from the record",
    modules = listOf(
        GenericModule("Lost Knowledge", listOf(GenericLesson("Hall of Records"), GenericLesson("Pre-flood civilization"), GenericLesson("Atlantean technology"))),
        GenericModule("Hidden Curriculum", listOf(GenericLesson("Sacred geometry of consciousness"), GenericLesson("Time as illusion"), GenericLesson("Merkaba activation"))),
    )
)
