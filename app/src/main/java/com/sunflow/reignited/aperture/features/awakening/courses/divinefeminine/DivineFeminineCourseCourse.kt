package com.sunflow.reignited.aperture.features.awakening.courses.divinefeminine

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun divineFeminineCourse(): GenericCourseData = GenericCourseData(
    id = "divine_feminine",
    title = "Divine Feminine",
    subtitle = "The suppressed history of goddess worship",
    modules = listOf(
        GenericModule("Ancient Roots", listOf(GenericLesson("Venus figurines"), GenericLesson("Goddess civilizations"), GenericLesson("Inanna to Isis"))),
        GenericModule("The Erasure", listOf(GenericLesson("Council of Nicaea"), GenericLesson("Witch trials"), GenericLesson("Nag Hammadi restoration"))),
    )
)
