package com.sunflow.reignited.aperture.features.alexandria.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.alexandria.contract.AlexandriaEvent
import com.sunflow.reignited.aperture.features.alexandria.viewmodel.AlexandriaViewModel

@Composable
fun AlexandriaScreen(
    viewModel: AlexandriaViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(AlexandriaEvent.ViewDidLoad)
    }

    // Detail sheets
    state.selectedText?.let { text ->
        SacredTextDetailSheet(
            text = text,
            tradition = state.selectedTradition,
            onDismiss = { viewModel.onEvent(AlexandriaEvent.DismissTextDetail) },
        )
    }
    state.selectedGospel?.let { gospel ->
        ForbiddenGospelDetailSheet(
            gospel = gospel,
            onDismiss = { viewModel.onEvent(AlexandriaEvent.DismissGospelDetail) },
        )
    }

    CosmicBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Alexandria",
                    style = ApertureTypography.headlineLarge.merge(
                        TextStyle(brush = ApertureGradients.titleGradient)
                    ),
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "The recovered wisdom they tried to destroy",
                    style = ApertureTypography.bodyMedium,
                    color = ApertureColors.TextSecondary,
                    textAlign = TextAlign.Center,
                )
            }

            // Search
            AlexandriaSearchBar(
                query = state.searchQuery,
                onQueryChange = { viewModel.onEvent(AlexandriaEvent.SearchQueryChanged(it)) },
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Scrollable content
            LazyColumn(modifier = Modifier.weight(1f)) {
                // ── Forbidden Gospels Section ────────────
                item(key = "forbidden_header") {
                    ForbiddenGospelsHeader(
                        isExpanded = state.showForbiddenGospels,
                        gospelCount = state.forbiddenGospels.size,
                        onToggle = { viewModel.onEvent(AlexandriaEvent.ToggleForbiddenGospels) },
                    )
                }

                // Forbidden gospels (collapsible)
                if (state.showForbiddenGospels) {
                    items(
                        items = state.forbiddenGospels,
                        key = { it.id },
                    ) { gospel ->
                        ForbiddenGospelCard(
                            gospel = gospel,
                            onClick = { viewModel.onEvent(AlexandriaEvent.GospelTapped(gospel)) },
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                        )
                    }
                }

                // ── Traditions Section ───────────────────
                item(key = "traditions_header") {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "SACRED TRADITIONS",
                        style = ApertureTypography.labelSmall,
                        color = ApertureColors.TextMuted,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp),
                    )
                }

                items(
                    items = state.filteredTraditions,
                    key = { it.id },
                ) { tradition ->
                    TraditionCard(
                        tradition = tradition,
                        isExpanded = state.expandedTraditionId == tradition.id,
                        onTap = { viewModel.onEvent(AlexandriaEvent.TraditionTapped(tradition)) },
                        onTextTap = { text ->
                            viewModel.onEvent(AlexandriaEvent.TextTapped(text, tradition))
                        },
                    )
                }

                // Empty state
                if (state.filteredTraditions.isEmpty() && state.searchQuery.isNotBlank()) {
                    item {
                        Text(
                            text = "No traditions found for \"${state.searchQuery}\"",
                            style = ApertureTypography.bodyMedium,
                            color = ApertureColors.TextMuted,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                        )
                    }
                }

                item { Spacer(modifier = Modifier.height(32.dp)) }
            }
        }
    }
}

@Composable
private fun ForbiddenGospelsHeader(
    isExpanded: Boolean,
    gospelCount: Int,
    onToggle: () -> Unit,
) {
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clip(shape)
            .background(ApertureColors.Red.copy(alpha = 0.06f))
            .border(1.dp, ApertureColors.Red.copy(alpha = 0.18f), shape)
            .clickable(onClick = onToggle)
            .padding(16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "🔥", modifier = Modifier.size(28.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Forbidden Gospels", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary)
                Text(text = "Texts they killed to keep hidden", style = ApertureTypography.labelMedium, color = ApertureColors.Red)
            }
            Text(
                text = "START HERE",
                style = ApertureTypography.labelSmall,
                color = ApertureColors.Gold,
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(ApertureColors.Gold.copy(alpha = 0.12f))
                    .padding(horizontal = 8.dp, vertical = 3.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                contentDescription = null, tint = ApertureColors.TextMuted,
            )
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "📜 \"They were not hidden to protect God — but so humans would not remember who THEY are.\"",
            style = ApertureTypography.labelMedium,
            color = ApertureColors.Gold.copy(alpha = 0.85f),
        )
    }
}
