package com.sunflow.reignited.aperture.features.awakening.courses.nephilimwatchers
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun nephilimWatchersCourse() = GenericCourseData(
    id = "nephilim_watchers", title = "Nephilim & The Watchers", subtitle = "The forbidden union that changed everything",
    icon = "👼", accentColor = ApertureColors.Violet,
    lessons = listOf(
        GenericLesson(
            "Nephilim & The Watchers",
            "The forbidden union that changed everything",
            """Welcome to Nephilim & The Watchers.

The forbidden union that changed everything.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The forbidden union that changed everything — this is where the real journey begins.""",
            "The forbidden union that changed everything"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'Nephilim & The Watchers'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
