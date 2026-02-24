package com.sunflow.reignited.aperture.features.awakening.courses.chosenones

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun chosenOnesCourse(): GenericCourseData = GenericCourseData(
    id = "chosen_ones",
    title = "The Chosen Ones",
    subtitle = "Discover which archetype you were built to embody",
    modules = listOf(
        GenericModule("The Archetype", listOf(GenericLesson("What is a Chosen One?"), GenericLesson("Historical patterns"), GenericLesson("The hero's journey decoded"))),
        GenericModule("Your Blueprint", listOf(GenericLesson("Identifying your archetype"), GenericLesson("Strengths & shadows"), GenericLesson("The call to awakening"))),
    )
)
