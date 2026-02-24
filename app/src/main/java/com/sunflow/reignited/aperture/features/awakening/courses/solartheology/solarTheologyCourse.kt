package com.sunflow.reignited.aperture.features.awakening.courses.solartheology
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun solarTheologyCourse() = GenericCourseData(
    id = "solar_theology", title = "Solar Theology", subtitle = "All religions trace back to sun worship",
    icon = "☀️", accentColor = ApertureColors.Orange,
    lessons = listOf(
        GenericLesson(
            "Solar Theology",
            "The Astrotheological Origins of Religion",
            """Solar Theology""",
            "Solar Theology"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Solar Theology'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
