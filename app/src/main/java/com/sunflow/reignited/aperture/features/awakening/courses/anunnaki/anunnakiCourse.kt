package com.sunflow.reignited.aperture.features.awakening.courses.anunnaki
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun anunnakiCourse() = GenericCourseData(
    id = "anunnaki", title = "The Anunnaki", subtitle = "Before the beginning — 450,000 years of history",
    icon = "🛸", accentColor = ApertureColors.Cyan,
    lessons = listOf(
        GenericLesson(
            "The Anunnaki",
            "Before the beginning — 450,000 years of history",
            """Welcome to The Anunnaki.

Before the beginning — 450,000 years of history.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

Before the beginning — 450,000 years of history — this is where the real journey begins.""",
            "Before the beginning — 450,000 years of history"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The Anunnaki'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
