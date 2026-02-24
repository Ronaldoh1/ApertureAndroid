package com.sunflow.reignited.aperture.features.timeline.contract

import com.sunflow.reignited.aperture.features.timeline.entity.TimelineCategory
import com.sunflow.reignited.aperture.features.timeline.entity.TimelineEvent

data class TimelineUiState(
    val events: List<TimelineEvent> = emptyList(),
    val selectedCategory: TimelineCategory? = null,
    val selectedEvent: TimelineEvent? = null,
    val isLoading: Boolean = false,
) {
    val filteredEvents: List<TimelineEvent>
        get() = if (selectedCategory == null) events else events.filter { it.category == selectedCategory }
}

sealed interface TimelineEvent2 {
    data object ViewDidLoad : TimelineEvent2
    data class SelectCategory(val category: TimelineCategory?) : TimelineEvent2
    data class SelectEvent(val event: TimelineEvent?) : TimelineEvent2
}
