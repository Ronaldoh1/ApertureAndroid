package com.sunflow.reignited.aperture.features.awakening.courses.alchemyunveiled

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun alchemyUnveiledCourse(): GenericCourseData = GenericCourseData(
    id = "alchemy_unveiled",
    title = "Alchemy Unveiled",
    subtitle = "The inner transmutation they don't want you to know",
    modules = listOf(
        GenericModule("Prima Materia", listOf(GenericLesson("Lead to gold as metaphor"), GenericLesson("Nigredo: the dark night"), GenericLesson("Albedo: purification"))),
        GenericModule("The Great Work", listOf(GenericLesson("Rubedo: the philosopher's stone"), GenericLesson("Inner gold"), GenericLesson("Consciousness as alchemy"))),
    )
)
