package com.sunflow.reignited.aperture.features.awakening.courses.factoryminds

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun factoryMindsCourse(): GenericCourseData = GenericCourseData(
    id = "factory_minds",
    title = "Factory Minds",
    subtitle = "How school was built to obey, not think",
    modules = listOf(
        GenericModule("The Prussian Model", listOf(GenericLesson("Education's military origins"), GenericLesson("Bells, grades & compliance"), GenericLesson("Designed to produce workers"))),
        GenericModule("Deprogramming", listOf(GenericLesson("Critical thinking recovery"), GenericLesson("Self-directed learning"), GenericLesson("Unschooling the mind"))),
    )
)
