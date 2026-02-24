package com.sunflow.reignited.aperture.features.awakening.courses.twelveplusone
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun twelvePlusOneCourse() = GenericCourseData(
    id = "twelve_plus_one", title = "12 + 1 = 13", subtitle = "The sacred code hidden in plain sight",
    icon = "🔢", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "12 + 1 = 13",
            "The sacred code hidden in plain sight",
            """Welcome to 12 + 1 = 13.

The sacred code hidden in plain sight.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The sacred code hidden in plain sight — this is where the real journey begins.""",
            "The sacred code hidden in plain sight"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of '12 + 1 = 13'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
