package com.sunflow.reignited.aperture.features.awakening.courses.councilofnicaea
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun councilOfNicaeaCourse() = GenericCourseData(
    id = "council_of_nicaea", title = "The Council of Nicaea", subtitle = "1,700 years of programming exposed",
    icon = "⛪", accentColor = ApertureColors.Red,
    lessons = listOf(
        GenericLesson(
            "The Council of Nicaea",
            "1,700 years of programming exposed",
            """Welcome to The Council of Nicaea.

1,700 years of programming exposed.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

1,700 years of programming exposed — this is where the real journey begins.""",
            "1,700 years of programming exposed"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The Council of Nicaea'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
