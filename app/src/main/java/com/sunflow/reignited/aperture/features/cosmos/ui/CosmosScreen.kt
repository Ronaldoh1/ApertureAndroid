package com.sunflow.reignited.aperture.features.cosmos.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.cosmos.contract.CosmosEvent
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmosSegment
import com.sunflow.reignited.aperture.features.cosmos.viewmodel.CosmosViewModel

@Composable
fun CosmosScreen(
    viewModel: CosmosViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    // Load content on appear
    LaunchedEffect(Unit) {
        viewModel.onEvent(CosmosEvent.ViewDidLoad)
    }

    // Listen for minimap scroll requests
    LaunchedEffect(Unit) {
        viewModel.scrollToRealm.collect { realmId ->
            val index = state.realms.indexOfFirst { it.id == realmId }
            if (index >= 0) {
                listState.animateScrollToItem(index + 1) // +1 for header
            }
        }
    }

    // Track current visible realm for minimap highlight
    LaunchedEffect(listState) {
        snapshotFlow { listState.firstVisibleItemIndex }
            .collect { index ->
                val realmIndex = (index - 1).coerceIn(0, state.realms.lastIndex)
                viewModel.onEvent(CosmosEvent.ScrolledToRealm(realmIndex))
            }
    }

    // Entity detail sheet
    state.selectedEntity?.let { entity ->
        EntityDetailSheet(
            entity = entity,
            realm = state.selectedEntityRealm,
            onDismiss = { viewModel.onEvent(CosmosEvent.DismissEntityDetail) },
        )
    }

    CosmicBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            // Segmented control at top
            CosmosSegmentedControl(
                selectedSegment = state.selectedSegment,
                onSegmentSelected = { viewModel.onEvent(CosmosEvent.SegmentChanged(it)) },
                modifier = Modifier.padding(top = 12.dp, bottom = 8.dp),
            )

            Row(modifier = Modifier.weight(1f)) {
                // Main content
                LazyColumn(
                    state = listState,
                    modifier = Modifier.weight(1f),
                ) {
                    // Header
                    item {
                        Column(
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = "Cosmos",
                                style = ApertureTypography.headlineLarge.merge(
                                    TextStyle(brush = ApertureGradients.titleGradient)
                                ),
                                textAlign = TextAlign.Center,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = when (state.selectedSegment) {
                                    CosmosSegment.SPHERES -> "Map the unseen realms"
                                    CosmosSegment.TRADITIONS -> "Question the narratives"
                                    CosmosSegment.ENTITIES -> "Know the cosmic beings"
                                },
                                style = ApertureTypography.bodyMedium,
                                color = ApertureColors.TextSecondary,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }

                    when (state.selectedSegment) {
                        CosmosSegment.SPHERES -> {
                            itemsIndexed(
                                items = state.realms,
                                key = { _, realm -> realm.id },
                            ) { _, realm ->
                                RealmCard(
                                    realm = realm,
                                    isExpanded = state.expandedRealmId == realm.id,
                                    onTap = { viewModel.onEvent(CosmosEvent.RealmTapped(realm)) },
                                    onEntityTap = { entity ->
                                        viewModel.onEvent(CosmosEvent.EntityTapped(entity, realm))
                                    },
                                )
                            }
                        }

                        CosmosSegment.TRADITIONS -> {
                            itemsIndexed(
                                items = state.traditions,
                                key = { _, item -> item.id },
                            ) { _, item ->
                                CosmosItemCard(item = item)
                            }
                        }

                        CosmosSegment.ENTITIES -> {
                            itemsIndexed(
                                items = state.standaloneEntities,
                                key = { _, item -> item.id },
                            ) { _, item ->
                                CosmosItemCard(item = item)
                            }
                        }
                    }

                    // Bottom spacer
                    item { Spacer(modifier = Modifier.height(32.dp)) }
                }

                // Minimap — only show for Spheres
                if (state.selectedSegment == CosmosSegment.SPHERES && state.realms.isNotEmpty()) {
                    TappableMiniMap(
                        realms = state.realms,
                        currentRealmIndex = state.currentRealmIndex,
                        onRealmTap = { realmId ->
                            viewModel.onEvent(CosmosEvent.MinimapRealmTapped(realmId))
                        },
                    )
                }
            }
        }
    }
}
