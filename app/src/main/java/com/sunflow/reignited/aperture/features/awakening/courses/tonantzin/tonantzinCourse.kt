package com.sunflow.reignited.aperture.features.awakening.courses.tonantzin
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun tonantzinCourse() = GenericCourseData(
    id = "tonantzin", title = "Tonantzin — The Mother They Erased", subtitle = "The Virgin of Guadalupe decoded",
    icon = "🌺", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "Tonantzin — The Mother They Erased",
            "The Virgin of Guadalupe decoded",
            """Welcome to Tonantzin — The Mother They Erased.

The Virgin of Guadalupe decoded.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The Virgin of Guadalupe decoded — this is where the real journey begins.""",
            "The Virgin of Guadalupe decoded"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Tonantzin — The Mother They Erased'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
