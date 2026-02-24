package com.sunflow.reignited.aperture.features.awakening.courses.abracadabra
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun abracadabraCourse() = GenericCourseData(
    id = "abracadabra", title = "ABRACADABRA", subtitle = "The word that creates reality",
    icon = "🪄", accentColor = ApertureColors.Violet,
    lessons = listOf(
        GenericLesson(
            "ABRACADABRA",
            "The word that creates reality",
            """Welcome to ABRACADABRA.

The word that creates reality.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The word that creates reality — this is where the real journey begins.""",
            "The word that creates reality"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'ABRACADABRA'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
