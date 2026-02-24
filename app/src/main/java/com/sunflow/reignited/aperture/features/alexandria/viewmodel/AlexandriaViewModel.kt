package com.sunflow.reignited.aperture.features.alexandria.viewmodel

import androidx.lifecycle.ViewModel
import com.sunflow.reignited.aperture.features.alexandria.contract.AlexandriaEvent
import com.sunflow.reignited.aperture.features.alexandria.contract.AlexandriaUiState
import com.sunflow.reignited.aperture.features.alexandria.datasource.AlexandriaDataSource
import com.sunflow.reignited.aperture.features.alexandria.entity.ForbiddenGospel
import com.sunflow.reignited.aperture.features.alexandria.entity.SacredText
import com.sunflow.reignited.aperture.features.alexandria.entity.TextTradition
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class AlexandriaViewModel @Inject constructor(
    private val dataSource: AlexandriaDataSource,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AlexandriaUiState())
    val uiState: StateFlow<AlexandriaUiState> = _uiState.asStateFlow()

    fun onEvent(event: AlexandriaEvent) {
        when (event) {
            is AlexandriaEvent.ViewDidLoad -> loadContent()
            is AlexandriaEvent.SearchQueryChanged -> onSearch(event.query)
            is AlexandriaEvent.TraditionTapped -> onTraditionTapped(event.tradition)
            is AlexandriaEvent.TextTapped -> _uiState.update {
                it.copy(selectedText = event.text, selectedTradition = event.tradition)
            }
            is AlexandriaEvent.DismissTextDetail -> _uiState.update {
                it.copy(selectedText = null, selectedTradition = null)
            }
            is AlexandriaEvent.GospelTapped -> _uiState.update { it.copy(selectedGospel = event.gospel) }
            is AlexandriaEvent.DismissGospelDetail -> _uiState.update { it.copy(selectedGospel = null) }
            is AlexandriaEvent.ToggleForbiddenGospels -> _uiState.update {
                it.copy(showForbiddenGospels = !it.showForbiddenGospels)
            }
        }
    }

    private fun loadContent() {
        val traditions = dataSource.getTraditions()
        val gospels = dataSource.getForbiddenGospels()
        _uiState.update {
            it.copy(traditions = traditions, filteredTraditions = traditions, forbiddenGospels = gospels)
        }
    }

    private fun onSearch(query: String) {
        val lower = query.lowercase()
        val all = _uiState.value.traditions
        val filtered = if (query.isBlank()) all else all.filter { t ->
            t.name.lowercase().contains(lower) ||
            t.description.lowercase().contains(lower) ||
            t.texts.any { it.name.lowercase().contains(lower) || it.summary.lowercase().contains(lower) }
        }
        _uiState.update { it.copy(searchQuery = query, filteredTraditions = filtered) }
    }

    private fun onTraditionTapped(tradition: TextTradition) {
        _uiState.update {
            it.copy(expandedTraditionId = if (it.expandedTraditionId == tradition.id) null else tradition.id)
        }
    }
}
