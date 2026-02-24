package com.sunflow.reignited.aperture.features.awakening.courses.thothteachings

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun thothTeachingsCourse(): GenericCourseData = GenericCourseData(
    id = "thoth_teachings",
    title = "Thoth's Teachings",
    subtitle = "Consciousness is the fabric, not the byproduct",
    modules = listOf(
        GenericModule("Emerald Foundations", listOf(GenericLesson("As above, so below"), GenericLesson("The 7 Hermetic principles"), GenericLesson("Mentalism decoded"))),
        GenericModule("Applied Thoth", listOf(GenericLesson("Vibrational mastery"), GenericLesson("Polarity transmutation"), GenericLesson("Rhythm & cycles"))),
    )
)
