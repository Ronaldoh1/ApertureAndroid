package com.sunflow.reignited.aperture.features.awakening.courses.solarsovereignty
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun solarSovereigntyCourse() = GenericCourseData(
    id = "solar_sovereignty", title = "Solar Sovereignty", subtitle = "Align with the oldest rhythm",
    icon = "☀️", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "Solar Sovereignty",
            "Align with the oldest rhythm",
            """Welcome to Solar Sovereignty.

Align with the oldest rhythm.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

Align with the oldest rhythm — this is where the real journey begins.""",
            "Align with the oldest rhythm"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Solar Sovereignty'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
