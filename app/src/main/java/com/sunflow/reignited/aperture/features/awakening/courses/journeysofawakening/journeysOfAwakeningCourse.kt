package com.sunflow.reignited.aperture.features.awakening.courses.journeysofawakening
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun journeysOfAwakeningCourse() = GenericCourseData(
    id = "journeys_of_awakening", title = "Journeys of Awakening", subtitle = "Every tradition. Every path. Same territory.",
    icon = "🌅", accentColor = ApertureColors.Orange,
    lessons = listOf(
        GenericLesson(
            "Journeys of Awakening",
            "Every tradition. Every path. Same territory.",
            """Welcome to Journeys of Awakening.

Every tradition. Every path. Same territory..

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

Every tradition. Every path. Same territory. — this is where the real journey begins.""",
            "Every tradition. Every path. Same territory."
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Journeys of Awakening'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
