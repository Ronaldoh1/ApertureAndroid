package com.sunflow.reignited.aperture.features.awakening.courses.zodiacconnection
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun zodiacConnectionCourse() = GenericCourseData(
    id = "zodiac_connection", title = "Zodiac Connection", subtitle = "The celestial blueprint decoded",
    icon = "♈", accentColor = ApertureColors.Violet,
    lessons = listOf(
        GenericLesson(
            "Zodiac Connection",
            "The celestial blueprint decoded",
            """Welcome to Zodiac Connection.

The celestial blueprint decoded.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The celestial blueprint decoded — this is where the real journey begins.""",
            "The celestial blueprint decoded"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Zodiac Connection'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
