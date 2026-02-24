package com.sunflow.reignited.aperture.features.timeline.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.timeline.entity.*
import com.sunflow.reignited.aperture.features.timeline.viewmodel.TimelineViewModel

/**
 * TimelineScreen — mirrors iOS TimelineView.swift.
 * Scrollable timeline with era cards, category filter chips,
 * dragon dialog system, and detail sheet.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimelineScreen(
    modifier: Modifier = Modifier,
    viewModel: TimelineViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    var selectedEra by remember { mutableStateOf<TimelineEra?>(null) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    CosmicBackground {
        Column(modifier.fillMaxSize()) {
            // ── Header ──
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text("\uD83D\uDC09 TIMELINE", style = ApertureTypography.labelSmall.copy(letterSpacing = 3.sp, fontWeight = FontWeight.Black), color = Color(0xFFFFD700))
                    Text("Hidden History", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
                }
                IconButton(onClick = { viewModel.toggleSearch() }) {
                    Icon(Icons.Filled.Search, "Search", tint = ApertureColors.TextSecondary)
                }
                IconButton(onClick = { viewModel.toggleFilter() }) {
                    Icon(Icons.Filled.FilterList, "Filter", tint = ApertureColors.TextSecondary)
                }
            }

            // ── Search bar ──
            AnimatedVisibility(state.showSearch) {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = viewModel::onSearchChanged,
                    placeholder = { Text("Search eras...", color = ApertureColors.TextMuted) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFFD700),
                        unfocusedBorderColor = Color.White.copy(alpha = 0.1f),
                        focusedTextColor = ApertureColors.TextPrimary,
                        cursorColor = Color(0xFFFFD700),
                    )
                )
            }

            // ── Category filter chips ──
            AnimatedVisibility(state.showFilter) {
                Row(
                    Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = state.selectedCategory == null,
                        onClick = { viewModel.selectCategory(null) },
                        label = { Text("All", fontSize = 12.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFFFFD700).copy(alpha = 0.2f),
                            selectedLabelColor = Color(0xFFFFD700),
                        )
                    )
                    EraCategory.entries.forEach { cat ->
                        FilterChip(
                            selected = state.selectedCategory == cat,
                            onClick = { viewModel.selectCategory(cat) },
                            label = { Text(cat.displayName, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = cat.color.copy(alpha = 0.2f),
                                selectedLabelColor = cat.color,
                            )
                        )
                    }
                }
            }

            // ── Dragon greeting ──
            if (state.dragonMessage.isNotEmpty()) {
                DragonBubble(state.dragonMessage)
            }

            // ── Era list ──
            LazyColumn(
                state = listState,
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                itemsIndexed(state.filteredEras, key = { _, era -> era.id }) { index, era ->
                    TimelineEraCard(
                        era = era,
                        index = index,
                        onClick = { selectedEra = era }
                    )
                }
                item { Spacer(Modifier.height(100.dp)) }
            }
        }

        // ── Detail sheet ──
        selectedEra?.let { era ->
            ModalBottomSheet(
                onDismissRequest = { selectedEra = null },
                sheetState = sheetState,
                containerColor = Color(0xFF0D0D1A),
            ) {
                TimelineDetailContent(era)
            }
        }
    }
}

@Composable
private fun DragonBubble(message: String) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text("\uD83D\uDC09", fontSize = 24.sp)
        Spacer(Modifier.width(10.dp))
        Box(
            Modifier.clip(RoundedCornerShape(14.dp))
                .background(Color(0xFFFFD700).copy(alpha = 0.06f))
                .border(1.dp, Color(0xFFFFD700).copy(alpha = 0.2f), RoundedCornerShape(14.dp))
                .padding(12.dp)
        ) {
            Text(message, style = ApertureTypography.bodySmall.copy(fontStyle = FontStyle.Italic), color = Color(0xFFFFD700).copy(alpha = 0.9f))
        }
    }
}

@Composable
private fun TimelineEraCard(era: TimelineEra, index: Int, onClick: () -> Unit) {
    val shape = RoundedCornerShape(16.dp)
    Row(Modifier.fillMaxWidth()) {
        // Timeline spine
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(48.dp)) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(36.dp).clip(CircleShape)
                    .background(era.category.color.copy(alpha = 0.2f))
                    .border(2.dp, era.category.color.copy(alpha = 0.6f), CircleShape)
            ) {
                Text(era.yearDisplay.take(4), fontSize = 8.sp, fontWeight = FontWeight.Bold, color = era.category.color)
            }
            if (index < 34) {
                Box(Modifier.width(2.dp).height(80.dp).background(
                    Brush.verticalGradient(listOf(era.category.color.copy(alpha = 0.3f), Color.Transparent))
                ))
            }
        }

        Spacer(Modifier.width(12.dp))

        // Card
        Column(
            Modifier.weight(1f).clip(shape)
                .background(Color.White.copy(alpha = 0.03f))
                .border(1.dp, era.category.color.copy(alpha = 0.2f), shape)
                .clickable(onClick = onClick)
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(era.yearDisplay, style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Bold), color = era.category.color)
                Spacer(Modifier.width(8.dp))
                Text(era.category.displayName, style = ApertureTypography.labelSmall.copy(fontSize = 10.sp), color = ApertureColors.TextMuted)
            }
            Spacer(Modifier.height(6.dp))
            Text(era.title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
            Spacer(Modifier.height(2.dp))
            Text(era.subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary)
            Spacer(Modifier.height(8.dp))
            Text(era.description, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary.copy(alpha = 0.75f), maxLines = 3, overflow = TextOverflow.Ellipsis)

            if (era.dragonComment.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text("\uD83D\uDC09 ${era.dragonComment}", style = ApertureTypography.labelSmall.copy(fontStyle = FontStyle.Italic), color = Color(0xFFFFD700).copy(alpha = 0.7f), maxLines = 2)
            }
        }
    }
}

@Composable
private fun TimelineDetailContent(era: TimelineEra) {
    Column(
        Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(24.dp)
    ) {
        Text(era.yearDisplay, style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Bold), color = era.category.color)
        Spacer(Modifier.height(4.dp))
        Text(era.title, style = ApertureTypography.headlineMedium, color = ApertureColors.TextPrimary)
        Spacer(Modifier.height(4.dp))
        Text(era.subtitle, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)
        Spacer(Modifier.height(16.dp))
        Text(era.description, style = ApertureTypography.bodyMedium, color = ApertureColors.TextPrimary.copy(alpha = 0.85f), lineHeight = 24.sp)

        if (era.institutionalRot.isNotEmpty()) {
            Spacer(Modifier.height(20.dp))
            Text("INSTITUTIONAL ROT", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = Color(0xFFE74C3C))
            Spacer(Modifier.height(12.dp))
            era.institutionalRot.forEach { control ->
                InstitutionalControlCard(control)
                Spacer(Modifier.height(8.dp))
            }
        }

        if (era.dragonComment.isNotEmpty()) {
            Spacer(Modifier.height(20.dp))
            DragonBubble(era.dragonComment)
        }

        Spacer(Modifier.height(40.dp))
    }
}

@Composable
private fun InstitutionalControlCard(control: InstitutionalControl) {
    val shape = RoundedCornerShape(12.dp)
    Column(
        Modifier.fillMaxWidth().clip(shape)
            .background(control.institution.color.copy(alpha = 0.06f))
            .border(1.dp, control.institution.color.copy(alpha = 0.2f), shape)
            .padding(14.dp)
    ) {
        Text(control.institution.displayName, style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Bold), color = control.institution.color)
        Spacer(Modifier.height(6.dp))
        Text(control.mechanism, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary.copy(alpha = 0.8f))
        Spacer(Modifier.height(6.dp))
        Text("\uD83D\uDCA1 ${control.truth}", style = ApertureTypography.labelSmall.copy(fontStyle = FontStyle.Italic), color = Color(0xFFFFD700).copy(alpha = 0.85f))
    }
}
