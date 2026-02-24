package com.sunflow.reignited.aperture.features.awakening.courses.baphometmirror
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun baphometMirrorCourse() = GenericCourseData(
    id = "baphomet_mirror", title = "Baphomet — The Mirror", subtitle = "The truth behind the symbol of fear",
    icon = "🪞", accentColor = ApertureColors.Violet,
    lessons = listOf(
        GenericLesson(
            "Baphomet — The Mirror",
            "The truth behind the symbol of fear",
            """Welcome to Baphomet — The Mirror.

The truth behind the symbol of fear.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The truth behind the symbol of fear — this is where the real journey begins.""",
            "The truth behind the symbol of fear"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Baphomet — The Mirror'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
