package com.sunflow.reignited.aperture.features.awakening.courses.urantiagaia
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun urantiaGaiaCourse() = GenericCourseData(
    id = "urantia_gaia", title = "Urantia & Gaia", subtitle = "Two names, one living Earth",
    icon = "🌍", accentColor = ApertureColors.Green,
    lessons = listOf(
        GenericLesson(
            "Urantia & Gaia",
            "Two names, one living Earth",
            """Welcome to Urantia & Gaia.

Two names, one living Earth.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

Two names, one living Earth — this is where the real journey begins.""",
            "Two names, one living Earth"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Urantia & Gaia'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
