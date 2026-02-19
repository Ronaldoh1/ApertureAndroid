package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.components.cosmicFormWidth
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureDimens
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.landing.contract.LandingEvent
import com.sunflow.reignited.aperture.features.landing.contract.LandingRoute
import com.sunflow.reignited.aperture.features.landing.viewmodel.LandingViewModel

/**
 * Landing screen — pixel-matched to iOS LandingView.
 * Configurable header + data-driven content cards.
 */
@Composable
fun LandingScreen(
    onRoute: (LandingRoute) -> Unit = {},
    viewModel: LandingViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // Collect routes
    LaunchedEffect(Unit) {
        viewModel.routes.collect { route -> onRoute(route) }
    }

    // Trigger load
    LaunchedEffect(Unit) {
        viewModel.onEvent(LandingEvent.ViewDidLoad)
    }

    CosmicBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = ApertureDimens.SpacingXXL), // 24dp like iOS
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // ── Header Section ──────────────────────────
            // iOS: 32sp bold, gradient top→bottom (white → cyan*0.75)
            Text(
                text = state.headerTitle,
                style = ApertureTypography.headlineLarge.copy(
                    fontSize = androidx.compose.ui.unit.TextUnit(32f, androidx.compose.ui.unit.TextUnitType.Sp)
                ).merge(
                    TextStyle(brush = ApertureGradients.titleGradient)
                ),
                textAlign = TextAlign.Center,
                maxLines = 2,
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = state.headerSubtitle,
                style = ApertureTypography.bodyMedium,
                color = ApertureColors.TextSecondary,
                textAlign = TextAlign.Center,
                maxLines = 2,
            )

            Spacer(modifier = Modifier.height(24.dp))

            // ── Content Section (configurable cards) ────
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                state.cards.forEach { card ->
                    CosmicCard(
                        card = card,
                        onClick = { viewModel.onEvent(LandingEvent.CardTapped(card)) },
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}
