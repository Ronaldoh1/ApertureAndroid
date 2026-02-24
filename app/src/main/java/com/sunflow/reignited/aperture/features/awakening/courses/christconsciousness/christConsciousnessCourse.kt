package com.sunflow.reignited.aperture.features.awakening.courses.christconsciousness
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun christConsciousnessCourse() = GenericCourseData(
    id = "christ_consciousness", title = "The Return — Christ Consciousness", subtitle = "A name or a collective activation?",
    icon = "✝️", accentColor = ApertureColors.Gold,
    lessons = listOf(
        GenericLesson(
            "The Return — Christ Consciousness",
            "A name or a collective activation?",
            """Welcome to The Return — Christ Consciousness.

A name or a collective activation?.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

A name or a collective activation? — this is where the real journey begins.""",
            "A name or a collective activation?"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The Return — Christ Consciousness'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
