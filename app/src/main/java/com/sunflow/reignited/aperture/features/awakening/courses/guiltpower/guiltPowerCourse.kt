package com.sunflow.reignited.aperture.features.awakening.courses.guiltpower
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun guiltPowerCourse() = GenericCourseData(
    id = "guilt_power", title = "Por Mi Culpa — Guilt & Power", subtitle = "The prayer that broke the spirit",
    icon = "⛓️", accentColor = ApertureColors.Red,
    lessons = listOf(
        GenericLesson(
            "Por Mi Culpa — Guilt & Power",
            "The prayer that broke the spirit",
            """Welcome to Por Mi Culpa — Guilt & Power.

The prayer that broke the spirit.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The prayer that broke the spirit — this is where the real journey begins.""",
            "The prayer that broke the spirit"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Por Mi Culpa — Guilt & Power'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
