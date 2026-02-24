package com.sunflow.reignited.aperture.features.awakening.courses.monadvsgod

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun monadVsGodCourse(): GenericCourseData = GenericCourseData(
    id = "monad_vs_god",
    title = "The Monad",
    subtitle = "Beyond the God you were given",
    modules = listOf(
        GenericModule("The Demiurge Problem", listOf(GenericLesson("Gnostic cosmology"), GenericLesson("The false creator"), GenericLesson("Archons decoded"))),
        GenericModule("The True Source", listOf(GenericLesson("The Monad vs Yahweh"), GenericLesson("Direct gnosis"), GenericLesson("Becoming sovereign"))),
    )
)
