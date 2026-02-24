package com.sunflow.reignited.aperture.features.awakening.courses.moneyisenergy

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun moneyIsEnergyCourse(): GenericCourseData = GenericCourseData(
    id = "money_is_energy",
    title = "Money Is Energy",
    subtitle = "Understanding wealth as frequency",
    modules = listOf(
        GenericModule("Energy Economics", listOf(GenericLesson("Money as stored energy"), GenericLesson("Frequency of abundance"), GenericLesson("Scarcity programming"))),
        GenericModule("Sovereign Wealth", listOf(GenericLesson("Decoupling from the system"), GenericLesson("Value creation"), GenericLesson("Energetic investing"))),
    )
)
