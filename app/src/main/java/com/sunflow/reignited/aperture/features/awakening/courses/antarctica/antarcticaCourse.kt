package com.sunflow.reignited.aperture.features.awakening.courses.antarctica
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun antarcticaCourse() = GenericCourseData(
    id = "antarctica", title = "Antarctica — Beyond the Ice Wall", subtitle = "The final mystery",
    icon = "🧊", accentColor = ApertureColors.Cyan,
    lessons = listOf(
        GenericLesson(
            "Antarctica — Beyond the Ice Wall",
            "The final mystery",
            """Welcome to Antarctica — Beyond the Ice Wall.

The final mystery.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The final mystery — this is where the real journey begins.""",
            "The final mystery"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Antarctica — Beyond the Ice Wall'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
