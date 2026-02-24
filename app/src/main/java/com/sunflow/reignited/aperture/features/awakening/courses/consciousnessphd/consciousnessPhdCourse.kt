package com.sunflow.reignited.aperture.features.awakening.courses.consciousnessphd
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun consciousnessPhdCourse() = GenericCourseData(
    id = "consciousness_phd", title = "PhD Consciousness", subtitle = "The science & philosophy of mind",
    icon = "🎓", accentColor = ApertureColors.Cyan,
    lessons = listOf(
        GenericLesson(
            "PhD Consciousness",
            "The science & philosophy of mind",
            """Welcome to PhD Consciousness.

The science & philosophy of mind.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The science & philosophy of mind — this is where the real journey begins.""",
            "The science & philosophy of mind"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'PhD Consciousness'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
