package com.sunflow.reignited.aperture.features.awakening.courses.generic

import androidx.compose.ui.graphics.Color

data class GenericLesson(val title: String, val subtitle: String = "", val content: String = "", val keyTakeaway: String = "")

data class GenericModule(val title: String, val lessons: List<GenericLesson>)

data class GenericCourseData(
    val id: String, val title: String, val subtitle: String,
    val icon: String = "", val accentColor: Color = Color.Unspecified,
    val modules: List<GenericModule> = emptyList(),
    val lessons: List<GenericLesson> = emptyList(),
    val quiz: List<CourseQuizQuestion> = emptyList()
)

data class CourseQuizQuestion(val question: String, val options: List<String>, val correctIndex: Int, val explanation: String)
