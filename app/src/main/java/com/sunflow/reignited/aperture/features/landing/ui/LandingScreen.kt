package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.features.landing.viewmodel.LandingViewModel

/**
 * LandingScreen — mirrors iOS LandingView.swift.
 * Main landing page with header, saved, godmode portal, psyop scanner,
 * food consciousness, persona, growth features, navigation, quick actions, dragon.
 */
@Composable
fun LandingScreen(
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LandingViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.onViewDidLoad() }

    CosmicBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            // 1. Header — eye icon + APERTURE title + secret GodMode tap
            LandingHeaderSection(
                isGodModeUnlocked = state.isGodModeUnlocked,
                godModeTapCount = state.godModeTapCount,
                onSecretTap = viewModel::onSecretTap,
            )

            // 2. Saved bookmarks (only shows if non-empty)
            LandingSavedSection(
                bookmarks = state.bookmarks,
                onBookmarkTap = { viewModel.onBookmarkTap(it) },
                onBookmarkRemove = { viewModel.onBookmarkRemove(it) },
                onSeeAll = { /* show bookmarks sheet */ },
            )

            // 3. GodMode portal (only shows when unlocked)
            if (state.isGodModeUnlocked) {
                GodModePortalButton(
                    monadLevel = state.monadLevel,
                    monadLevelName = state.monadLevelName,
                    onClick = { /* open GodMode hub */ },
                )
            }

            // 4. Food Consciousness section
            FoodConsciousnessLandingSection()

            // 5. Growth Features (achievements + spark)
            GrowthFeaturesSection()

            // 6. Navigation grid (Timeline, Cosmos, Awakening, Alexandria)
            LandingNavigationSection(onTabSelected = onTabSelected)

            // 7. Quick Actions
            LandingQuickActionsSection(onTabSelected = onTabSelected)

            // 8. Dragon's Wisdom + Chronokeeper CTA
            LandingDragonSection(onTabSelected = onTabSelected)

            Spacer(Modifier.height(100.dp))
        }
    }
}
