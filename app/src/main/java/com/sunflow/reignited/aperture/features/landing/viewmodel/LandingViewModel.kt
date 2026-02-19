package com.sunflow.reignited.aperture.features.landing.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sunflow.reignited.aperture.core.logging.AppLogger
import com.sunflow.reignited.aperture.features.landing.contract.LandingEvent
import com.sunflow.reignited.aperture.features.landing.contract.LandingRoute
import com.sunflow.reignited.aperture.features.landing.contract.LandingUiState
import com.sunflow.reignited.aperture.features.landing.datasource.LandingDataSource
import com.sunflow.reignited.aperture.features.landing.entity.LandingCard
import com.sunflow.reignited.aperture.navigation.TabNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Landing ViewModel — mirrors iOS LandingPresenter.
 * Card taps route to the appropriate tab via TabNavigator.
 */
@HiltViewModel
class LandingViewModel @Inject constructor(
    private val dataSource: LandingDataSource,
    private val tabNavigator: TabNavigator,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LandingUiState())
    val uiState: StateFlow<LandingUiState> = _uiState.asStateFlow()

    private val _routes = MutableSharedFlow<LandingRoute>()
    val routes: SharedFlow<LandingRoute> = _routes.asSharedFlow()

    fun onEvent(event: LandingEvent) {
        when (event) {
            is LandingEvent.ViewDidLoad -> loadContent()
            is LandingEvent.CardTapped -> onCardTapped(event.card)
            is LandingEvent.DismissError -> _uiState.update { it.copy(error = null) }
        }
    }

    private fun loadContent() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val cards = dataSource.getCards().sortedBy { it.sortOrder }
                val title = dataSource.getHeaderTitle()
                val subtitle = dataSource.getHeaderSubtitle()

                _uiState.update {
                    it.copy(
                        headerTitle = title,
                        headerSubtitle = subtitle,
                        cards = cards,
                        isLoading = false,
                    )
                }
                AppLogger.info("Landing: Loaded ${cards.size} cards", category = "Landing")
            } catch (e: Exception) {
                AppLogger.error("Landing: Failed to load — ${e.message}", category = "Landing")
                _uiState.update {
                    it.copy(isLoading = false, error = e.message ?: "Failed to load content")
                }
            }
        }
    }

    private fun onCardTapped(card: LandingCard) {
        AppLogger.info("Landing: Card tapped — ${card.title} → route=${card.route}", category = "Landing")
        val tab = tabNavigator.routeToTab(card.route)
        if (tab != null) {
            tabNavigator.navigateToTab(tab)
        }
    }
}
