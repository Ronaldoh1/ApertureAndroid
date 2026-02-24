package com.sunflow.reignited.aperture.features.awakening.courses.the144k
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun the144KCourse() = GenericCourseData(
    id = "the_144k", title = "The 144,000", subtitle = "The Number That Isn't a Number",
    icon = "\uD83D\uDD22", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson("Revelation 7:4 Decoded", "Not a headcount", "144,000 = 12 \u00d7 12 \u00d7 1,000\n\n12 = completion (tribes, disciples, zodiac, cranial nerves)\n12 \u00d7 12 = completion squared\n\u00d7 1,000 = cosmic scale\n\nNot a headcount. A FREQUENCY.\n\nRepresents critical mass of awakened consciousness \u2014 when enough beings activate, the collective tips.", "144,000 is a frequency, not a headcount."),
        GenericLesson("The Sacred Mathematics", "Why 12 appears everywhere", "12 IN RELIGION: 12 tribes, 12 disciples, 12 Imams, 12 Olympians\n12 IN ASTRONOMY: 12 zodiac, 12 months, 12 houses\n12 IN THE BODY: 12 cranial nerves, 12 thoracic vertebrae, 12 rib pairs\n12 IN MUSIC: 12 notes in chromatic scale\n\n144 = 12 squared. The 12th Fibonacci number is 144.", "12 appears everywhere in nature, astronomy, and the body."),
        GenericLesson("Critical Mass Theory", "When individual becomes collective", "IN PHYSICS: Phase transitions \u2014 water to gas, suddenly.\nIN SOCIOLOGY: The tipping point.\nIN CONSCIOUSNESS: The Maharishi Effect.\n\nYour individual awakening contributes to the collective field. At some threshold, the field tips.", "Individual awakening contributes to the collective field."),
        GenericLesson("Are You Part of the 144K?", "Not chosen \u2014 choosing", "SIGNS:\n\u2022 You feel something is fundamentally wrong\n\u2022 You cannot go back to 'normal'\n\u2022 Synchronicities increase\n\u2022 You're reading this right now\n\nBUT: You are not special for being part of the 144K. You are RESPONSIBLE.\n\nThe question is not 'Am I chosen?' The question is 'Am I choosing?'", "The 144,000 are not chosen \u2014 they are choosing to awaken.")
    ),
    quiz = listOf(
        CourseQuizQuestion("What does 144,000 represent?", listOf("Exact count","Critical mass frequency","Number of angels","Bible error"), 1, "144,000 = completion squared at cosmic scale."),
        CourseQuizQuestion("Why does 12 appear everywhere?", listOf("Coincidence","Mathematical expression of cosmic completion","Bible invented it","Counting error"), 1, "12 is cosmic completion."),
        CourseQuizQuestion("The 144,000 are...", listOf("Pre-selected by God","From one religion","Those who CHOOSE to awaken","Already dead"), 2, "Not chosen \u2014 choosing.")
    )
)
