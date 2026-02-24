package com.sunflow.reignited.aperture.features.tutorial.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicButton
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicButtonStyle
import com.sunflow.reignited.aperture.core.designsystem.components.cosmicFormWidth
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.tutorial.contract.TutorialRoute
import com.sunflow.reignited.aperture.features.tutorial.viewmodel.TutorialViewModel

/**
 * Tutorial screen — pixel-perfect port of iOS TutorialView.
 * HorizontalPager (= iOS TabView .page style), cosmic background,
 * header bar with skip, page dots, footer with next/back.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TutorialScreen(
    onRoute: (TutorialRoute) -> Unit,
    viewModel: TutorialViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.routes.collect { onRoute(it) } }
    LaunchedEffect(Unit) { viewModel.onViewDidLoad() }

    val pagerState = rememberPagerState(
        initialPage = state.currentIndex,
        pageCount = { state.pages.size.coerceAtLeast(1) }
    )

    // Sync pager swipe → presenter
    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.currentPage }.collect { viewModel.onSwipe(it) }
    }

    // Sync presenter → pager (e.g. Next button tap)
    LaunchedEffect(state.currentIndex) {
        if (pagerState.currentPage != state.currentIndex) {
            pagerState.animateScrollToPage(state.currentIndex)
        }
    }

    CosmicBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 18.dp), // iOS: .padding(.horizontal, 24) .padding(.vertical, 18)
        ) {
            // ── Header bar (matching iOS headerBar) ──
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Aperture Tutorial",
                    style = ApertureTypography.titleMedium, // 18sp semibold
                    color = ApertureColors.TextPrimary,
                    maxLines = 1,
                )
                TextButton(onClick = { viewModel.onTapSkip() }) {
                    Text(
                        text = "Skip",
                        style = ApertureTypography.bodySmall, // 15sp semibold
                        color = ApertureColors.Cyan.copy(alpha = 0.95f),
                    )
                }
            }

            // ── Pager (= iOS TabView) ──
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f),
            ) { page ->
                if (page < state.pages.size) {
                    TutorialPageView(page = state.pages[page])
                }
            }

            // ── Page indicator dots (matching iOS .tabViewStyle(.page)) ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
            ) {
                state.pages.forEachIndexed { index, _ ->
                    val isSelected = index == state.currentIndex
                    Surface(
                        shape = CircleShape,
                        color = if (isSelected) ApertureColors.TextPrimary
                            else ApertureColors.TextMuted,
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(if (isSelected) 8.dp else 6.dp)
                    ) {}
                }
            }

            Spacer(modifier = Modifier.height(18.dp)) // iOS spacing: 18

            // ── Footer controls (matching iOS footerControls) ──
            Column(
                modifier = Modifier.cosmicFormWidth(maxWidth = 520.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp), // iOS: spacing: 12
            ) {
                CosmicButton(
                    title = if (state.isLast) "Continue" else "Next",
                    icon = Icons.AutoMirrored.Filled.ArrowForward,
                    style = CosmicButtonStyle.Primary,
                    onClick = {
                        if (state.isLast) viewModel.onTapFinish()
                        else viewModel.onTapNext()
                    }
                )

                if (state.currentIndex > 0) {
                    TextButton(onClick = {
                        viewModel.onSwipe(state.currentIndex - 1)
                    }) {
                        Text(
                            text = "Back",
                            style = ApertureTypography.bodySmall, // 15sp semibold
                            color = ApertureColors.TextSecondary,
                            modifier = Modifier.padding(vertical = 8.dp) // iOS: .padding(.vertical, 8)
                        )
                    }
                }
            }
        }
    }
}
