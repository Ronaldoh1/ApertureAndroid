package com.sunflow.reignited.aperture.features.awakening.courses.crucifixioninitiation
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun crucifixionInitiationCourse() = GenericCourseData(
    id = "crucifixion_initiation", title = "Death as Initiation", subtitle = "The universal death-rebirth mystery",
    icon = "☥", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "Death as Initiation",
            "The universal death-rebirth mystery",
            """Welcome to Death as Initiation.

The universal death-rebirth mystery.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The universal death-rebirth mystery — this is where the real journey begins.""",
            "The universal death-rebirth mystery"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Death as Initiation'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
