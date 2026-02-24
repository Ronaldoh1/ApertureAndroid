package com.sunflow.reignited.aperture.features.awakening.courses.onefortyfourk
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun oneFortyFourKCourse() = GenericCourseData(
    id = "one_forty_four_k", title = "The 144,000", subtitle = "Critical mass of awakened consciousness",
    icon = "🔢", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "The 144,000",
            "Critical mass of awakened consciousness",
            """Welcome to The 144,000.

Critical mass of awakened consciousness.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

Critical mass of awakened consciousness — this is where the real journey begins.""",
            "Critical mass of awakened consciousness"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The 144,000'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
