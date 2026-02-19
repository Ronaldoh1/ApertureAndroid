package com.sunflow.reignited.aperture.features.landing.contract

import com.sunflow.reignited.aperture.features.landing.entity.LandingCard

/**
 * Landing route events — mirrors iOS LandingRoute.
 */
sealed interface LandingRoute {
    data object Profile : LandingRoute
    data object Settings : LandingRoute
}

/**
 * Landing UI state.
 */
data class LandingUiState(
    val headerTitle: String = "Welcome to Aperture",
    val headerSubtitle: String = "Your consciousness journey begins",
    val cards: List<LandingCard> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)

/**
 * Landing events from the view.
 */
sealed interface LandingEvent {
    data object ViewDidLoad : LandingEvent
    data class CardTapped(val card: LandingCard) : LandingEvent
    data object DismissError : LandingEvent
}
