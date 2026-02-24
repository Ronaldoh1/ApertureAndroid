package com.sunflow.reignited.aperture.features.landing.entity

/**
 * Configurable landing card — data-driven so content can be
 * updated remotely via API or local config without code changes.
 */
data class LandingCard(
    val id: String,
    val icon: String,       // Material icon name or SF Symbol equivalent
    val title: String,
    val description: String,
    val route: String? = null,  // Optional deep link / nav route
    val sortOrder: Int = 0,
)
