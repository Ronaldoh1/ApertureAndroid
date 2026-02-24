package com.sunflow.reignited.aperture.features.awakening.courses.tarotarcana
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun tarotArcanaCourse() = GenericCourseData(
    id = "tarot_arcana", title = "The Arcana Within", subtitle = "The soul's map they called the devil's cards",
    icon = "🃏", accentColor = ApertureColors.Violet,
    lessons = listOf(
        GenericLesson(
            "The Arcana Within",
            "The soul's map they called the devil's cards",
            """Welcome to The Arcana Within.

The soul's map they called the devil's cards.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The soul's map they called the devil's cards — this is where the real journey begins.""",
            "The soul's map they called the devil's cards"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The Arcana Within'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
