package com.sunflow.reignited.aperture.features.awakening.courses.gospeljudas
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun gospelJudasCourse() = GenericCourseData(
    id = "gospel_judas", title = "The Gospel of Judas", subtitle = "Traitor or guardian of the forbidden secret?",
    icon = "📖", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "The Gospel of Judas",
            "Traitor or guardian of the forbidden secret?",
            """Welcome to The Gospel of Judas.

Traitor or guardian of the forbidden secret?.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

Traitor or guardian of the forbidden secret? — this is where the real journey begins.""",
            "Traitor or guardian of the forbidden secret?"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The Gospel of Judas'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
