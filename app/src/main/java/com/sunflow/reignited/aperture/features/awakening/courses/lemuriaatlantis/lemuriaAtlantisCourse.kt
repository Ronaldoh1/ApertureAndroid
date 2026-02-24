package com.sunflow.reignited.aperture.features.awakening.courses.lemuriaatlantis
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun lemuriaAtlantisCourse() = GenericCourseData(
    id = "lemuria_atlantis", title = "The Two Lost Worlds", subtitle = "Two civilizations destroyed by ego",
    icon = "🌊", accentColor = ApertureColors.Cyan,
    lessons = listOf(
        GenericLesson(
            "The Two Lost Worlds",
            "Two civilizations destroyed by ego",
            """Welcome to The Two Lost Worlds.

Two civilizations destroyed by ego.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

Two civilizations destroyed by ego — this is where the real journey begins.""",
            "Two civilizations destroyed by ego"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The Two Lost Worlds'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
