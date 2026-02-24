package com.sunflow.reignited.aperture.features.awakening.courses.education
import com.sunflow.reignited.aperture.features.awakening.courses.generic.*
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

fun sunflowEducationCourse() = GenericCourseData(
    id = "sunflow_education", title = "SunFlow Education", subtitle = "Why People Hate Learning",
    icon = "\uD83C\uDF93", accentColor = ApertureColors.Cyan,
    lessons = listOf(
        GenericLesson("The Conditioning Machine", "Why school killed curiosity", "Every child asks 300+ questions per day by age 5. By high school, most learned questions are risky.\n\nHOW:\n1. PUNISHMENT FOR MISTAKES: Red marks, failing grades\n2. EXTERNAL VALIDATION: Grades replace curiosity\n3. FORCED PACE: Everyone at the same speed\n4. DISCONNECTION: Subjects without connection to life\n5. SITTING STILL: 7 hours, designed for movement\n\nYou did not fail at learning. The system failed at teaching.", "School was designed for compliance, not curiosity."),
        GenericLesson("Curiosity Before Symbols", "Experience first, abstraction second", "Traditional: 'Area = pi * r^2. Memorize.'\nSunFlow: Give them a round garden bed. How much soil? They discover it. THEN the formula.\n\nExperiential learning engages motor cortex, visual cortex, emotional centers simultaneously. Symbol-only engages language centers.\n\nYou don't learn to ride a bike by reading about it.", "Experience the phenomenon first, then name it."),
        GenericLesson("No Punishment Loops", "Mistakes are data", "When the brain is wrong, dopamine neurons fire a 'prediction error' pattern that STRENGTHENS learning. But only when emotional state is safe.\n\nWhen mistakes trigger fear, amygdala hijacks learning.\n\nPUNISHMENT CREATES AVOIDANCE, NOT LEARNING.\n\nA child punished for wrong answers learns to avoid answering.", "Punishment activates fear, shutting down learning."),
        GenericLesson("Visible Progress", "Replace grades with growth", "SUNFLOW REPLACES GRADES WITH:\n\u2022 SKILL TREES: Like a video game\n\u2022 MASTERY LEVELS: Exploring > Practicing > Competent > Proficient > Master\n\u2022 PORTFOLIO OVER TESTS\n\u2022 SELF-ASSESSMENT\n\nVideo games use these principles and people play THOUSANDS of hours voluntarily.", "Replace grades with skill trees and visible progress."),
        GenericLesson("No Busy Work", "Every task should level you up", "THE TEST: 'If the student completes this, what can they do now that they couldn't before?'\n\nIf the answer is 'nothing new' \u2014 it's busy work. Eliminate it.\n\nThe brain craves optimal challenge \u2014 slightly beyond current ability. Too easy = boredom. Too hard = frustration. The sweet spot is flow state.", "Every task should be a level-up \u2014 design for flow state.")
    ),
    quiz = listOf(
        CourseQuizQuestion("Why do children stop asking questions?", listOf("Less curious","School conditions risk aversion","Know everything","Teachers answer all"), 1, "School conditions risk aversion."),
        CourseQuizQuestion("What is 'prediction error'?", listOf("Brain damage","Brain's primary learning signal when wrong","Computer bug","Memory problem"), 1, "Dopamine neurons fire to strengthen learning."),
        CourseQuizQuestion("SunFlow's alternative to grades?", listOf("No assessment","Harder tests","Skill trees, mastery levels, portfolios","More homework"), 2, "Visible progress through skill trees and mastery.")
    )
)
