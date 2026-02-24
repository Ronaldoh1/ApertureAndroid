package com.sunflow.reignited.aperture.features.awakening.courses.alchemygreatwork
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun alchemyGreatWorkCourse() = GenericCourseData(
    id = "alchemy_great_work", title = "The Great Work — Alchemy", subtitle = "The science of consciousness transformation",
    icon = "⚗️", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "The Great Work — Alchemy",
            "The science of consciousness transformation",
            """Welcome to The Great Work — Alchemy.

The science of consciousness transformation.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The science of consciousness transformation — this is where the real journey begins.""",
            "The science of consciousness transformation"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The Great Work — Alchemy'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
