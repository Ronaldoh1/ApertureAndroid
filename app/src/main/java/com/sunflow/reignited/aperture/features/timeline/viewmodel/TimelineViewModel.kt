package com.sunflow.reignited.aperture.features.timeline.viewmodel

import androidx.lifecycle.ViewModel
import com.sunflow.reignited.aperture.features.timeline.entity.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class TimelineUiState(
    val allEras: List<TimelineEra> = TimelineEraData.comprehensiveTimeline,
    val filteredEras: List<TimelineEra> = TimelineEraData.comprehensiveTimeline,
    val selectedCategory: EraCategory? = null,
    val searchQuery: String = "",
    val showSearch: Boolean = false,
    val showFilter: Boolean = false,
    val dragonMessage: String = "You found me, seeker. Scroll through what they tried to erase...",
    val isLoading: Boolean = false,
)

/**
 * TimelineViewModel — mirrors iOS TimelinePresenter + TimelinePresenterBox.
 */
@HiltViewModel
class TimelineViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(TimelineUiState())
    val uiState: StateFlow<TimelineUiState> = _uiState.asStateFlow()

    fun selectCategory(category: EraCategory?) {
        _uiState.update { state ->
            val filtered = if (category == null) state.allEras
                else state.allEras.filter { it.category == category }
            state.copy(selectedCategory = category, filteredEras = applySearch(filtered, state.searchQuery))
        }
    }

    fun onSearchChanged(query: String) {
        _uiState.update { state ->
            val base = if (state.selectedCategory == null) state.allEras
                else state.allEras.filter { it.category == state.selectedCategory }
            state.copy(searchQuery = query, filteredEras = applySearch(base, query))
        }
    }

    fun toggleSearch() { _uiState.update { it.copy(showSearch = !it.showSearch) } }
    fun toggleFilter() { _uiState.update { it.copy(showFilter = !it.showFilter) } }

    private fun applySearch(eras: List<TimelineEra>, query: String): List<TimelineEra> {
        if (query.isBlank()) return eras
        return eras.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.subtitle.contains(query, ignoreCase = true) ||
            it.description.contains(query, ignoreCase = true)
        }
    }
}
