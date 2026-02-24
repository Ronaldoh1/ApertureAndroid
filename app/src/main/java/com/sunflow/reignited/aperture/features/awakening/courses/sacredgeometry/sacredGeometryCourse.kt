package com.sunflow.reignited.aperture.features.awakening.courses.sacredgeometry
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun sacredGeometryCourse() = GenericCourseData(
    id = "sacred_geometry", title = "Sacred Geometry", subtitle = "The language of creation",
    icon = "🔯", accentColor = ApertureColors.Violet,
    lessons = listOf(
        GenericLesson(
            "Sacred Geometry",
            "The language of creation",
            """Welcome to Sacred Geometry.

The language of creation.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The language of creation — this is where the real journey begins.""",
            "The language of creation"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Sacred Geometry'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
