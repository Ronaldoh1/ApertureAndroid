package com.sunflow.reignited.aperture.features.awakening.courses.wordspellsdecoded

import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseData
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericModule
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericLesson

fun wordSpellsDecodedCourse(): GenericCourseData = GenericCourseData(
    id = "word_spells_decoded",
    title = "Word Spells Decoded",
    subtitle = "Truth hidden in the words themselves",
    modules = listOf(
        GenericModule("Etymology as Prophecy", listOf(GenericLesson("Spelling = casting spells"), GenericLesson("Government = govern mind"), GenericLesson("Universe = one verse"))),
        GenericModule("Corporate Occultism", listOf(GenericLesson("Logos & sigils"), GenericLesson("Legal language as binding spells"), GenericLesson("Breaking the spell"))),
    )
)
