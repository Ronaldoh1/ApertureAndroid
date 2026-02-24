package com.sunflow.reignited.aperture.features.awakening.courses.lightanddarkness
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun lightAndDarknessCourse() = GenericCourseData(
    id = "light_and_darkness", title = "Light & Darkness", subtitle = "Know both sides. Choose freely.",
    icon = "☯️", accentColor = ApertureColors.Violet,
    lessons = listOf(
        GenericLesson(
            "Light & Darkness",
            "Know both sides. Choose freely.",
            """Welcome to Light & Darkness.

Know both sides. Choose freely..

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

Know both sides. Choose freely. — this is where the real journey begins.""",
            "Know both sides. Choose freely."
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Light & Darkness'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
