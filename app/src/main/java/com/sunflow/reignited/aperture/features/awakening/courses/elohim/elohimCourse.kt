package com.sunflow.reignited.aperture.features.awakening.courses.elohim
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun elohimCourse() = GenericCourseData(
    id = "elohim", title = "The Divine Plural — Elohim", subtitle = "Who was never a single god",
    icon = "👁", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "The Divine Plural — Elohim",
            "Who was never a single god",
            """Welcome to The Divine Plural — Elohim.

Who was never a single god.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

Who was never a single god — this is where the real journey begins.""",
            "Who was never a single god"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The Divine Plural — Elohim'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
