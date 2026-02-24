package com.sunflow.reignited.aperture.features.awakening.courses.antichristdecoded
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun antichristDecodedCourse() = GenericCourseData(
    id = "antichrist_decoded", title = "The Anti-Christ Decoded", subtitle = "The lie behind the greatest fear",
    icon = "🔥", accentColor = ApertureColors.Red,
    lessons = listOf(
        GenericLesson(
            "The Anti-Christ Decoded",
            "The lie behind the greatest fear",
            """Welcome to The Anti-Christ Decoded.

The lie behind the greatest fear.

This course will challenge everything you thought you knew. Open your mind, question everything, and let the patterns reveal themselves.

The lie behind the greatest fear — this is where the real journey begins.""",
            "The lie behind the greatest fear"
        )
    ),
    quiz = listOf(
        CourseQuizQuestion(
            "What is the key insight of 'The Anti-Christ Decoded'?",
            listOf("Surface narrative", "Pattern recognition reveals truth", "Accept without question", "Ignore the evidence"),
            1,
            "Pattern recognition is the key to awakening."
        )
    )
)
