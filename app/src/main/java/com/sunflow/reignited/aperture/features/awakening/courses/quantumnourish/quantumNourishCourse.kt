package com.sunflow.reignited.aperture.features.awakening.courses.quantumnourish
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun quantumNourishCourse() = GenericCourseData(
    id = "quantum_nourish", title = "Quantum Nourish", subtitle = "Eat your way to enlightenment",
    icon = "🍃", accentColor = ApertureColors.Green,
    lessons = listOf(
        GenericLesson(
            "Quantum Nourish",
            "Eat your way to enlightenment",
            """Welcome to Quantum Nourish.

Eat your way to enlightenment.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

Eat your way to enlightenment — this is where the real journey begins.""",
            "Eat your way to enlightenment"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Quantum Nourish'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
