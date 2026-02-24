package com.sunflow.reignited.aperture.features.awakening.courses.godmodeesoteric
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun godmodeEsotericCourse() = GenericCourseData(
    id = "godmode_esoteric", title = "GodMode: Esoteric Path", subtitle = "7 Gates to the operant power",
    icon = "✨", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "GodMode: Esoteric Path",
            "7 Gates to the operant power",
            """Welcome to GodMode: Esoteric Path.

7 Gates to the operant power.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

7 Gates to the operant power — this is where the real journey begins.""",
            "7 Gates to the operant power"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'GodMode: Esoteric Path'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
