package com.sunflow.reignited.aperture.features.auth.entity

import androidx.compose.ui.graphics.Color
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

/**
 * Auth field enum — mirrors iOS AuthField.
 */
enum class AuthField { Email, Password, ConfirmPassword }

/**
 * Realm enum — mirrors iOS Realm.
 */
enum class Realm(
    val displayName: String,
    val color: Color,
    val icon: String,
    val description: String,
) {
    Physical(
        displayName = "Physical",
        color = ApertureColors.RealmPhysical,
        icon = "figure_walk",
        description = "Master your body, energy, and physical presence"
    ),
    Mental(
        displayName = "Mental",
        color = ApertureColors.RealmMental,
        icon = "brain",
        description = "Develop consciousness, awareness, and mental clarity"
    ),
    Spiritual(
        displayName = "Spiritual",
        color = ApertureColors.RealmSpiritual,
        icon = "sparkles",
        description = "Connect to higher dimensions and universal truth"
    ),
}
