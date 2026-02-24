package com.sunflow.reignited.aperture.features.alexandria.courses

import androidx.compose.ui.graphics.Color
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

data class AlexandriaCourse(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: String,
    val color: Color,
    val tier: Int,
    val isPremium: Boolean = false,
    val modules: List<ACModule>,
    val sources: List<String> = emptyList(),
    val guideComment: String,
) {
    val moduleCount: Int get() = modules.size
    val lessonCount: Int get() = modules.sumOf { it.lessons.size }
    val estimatedHours: Double get() = lessonCount * 0.25
}

data class ACModule(
    val id: String,
    val number: Int,
    val title: String,
    val subtitle: String,
    val icon: String,
    val lessons: List<ACLesson>,
)

data class ACLesson(
    val id: String,
    val title: String,
    val content: String,
    val keyInsight: String,
    val practice: String,
)
