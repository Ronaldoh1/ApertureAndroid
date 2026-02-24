package com.sunflow.reignited.aperture.features.alexandria.contract

import com.sunflow.reignited.aperture.features.alexandria.entity.ForbiddenGospel
import com.sunflow.reignited.aperture.features.alexandria.entity.SacredText
import com.sunflow.reignited.aperture.features.alexandria.entity.TextTradition

data class AlexandriaUiState(
    val traditions: List<TextTradition> = emptyList(),
    val filteredTraditions: List<TextTradition> = emptyList(),
    val forbiddenGospels: List<ForbiddenGospel> = emptyList(),
    val searchQuery: String = "",
    val expandedTraditionId: String? = null,
    val selectedText: SacredText? = null,
    val selectedTradition: TextTradition? = null,
    val selectedGospel: ForbiddenGospel? = null,
    val showForbiddenGospels: Boolean = false,
    val isLoading: Boolean = false,
)

sealed interface AlexandriaEvent {
    data object ViewDidLoad : AlexandriaEvent
    data class SearchQueryChanged(val query: String) : AlexandriaEvent
    data class TraditionTapped(val tradition: TextTradition) : AlexandriaEvent
    data class TextTapped(val text: SacredText, val tradition: TextTradition) : AlexandriaEvent
    data object DismissTextDetail : AlexandriaEvent
    data class GospelTapped(val gospel: ForbiddenGospel) : AlexandriaEvent
    data object DismissGospelDetail : AlexandriaEvent
    data object ToggleForbiddenGospels : AlexandriaEvent
}
