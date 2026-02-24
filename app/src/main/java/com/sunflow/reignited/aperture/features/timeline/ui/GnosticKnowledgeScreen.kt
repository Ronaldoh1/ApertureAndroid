package com.sunflow.reignited.aperture.features.timeline.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.timeline.entity.GnosticKnowledgeCardsData

/**
 * GnosticKnowledgeScreen — mirrors iOS GnosticKnowledgeCards view.
 * Deep-dive cards: Who Were the Gnostics, Demiurge, Sophia, Archons, Enemies.
 */
@Composable
fun GnosticKnowledgeScreen(onBack: () -> Unit = {}) {
    var expandedCard by remember { mutableStateOf<String?>(null) }

    CosmicBackground {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextSecondary) }
                Column {
                    Text("GNOSTIC KNOWLEDGE", style = ApertureTypography.labelSmall.copy(letterSpacing = 3.sp, fontWeight = FontWeight.Black), color = Color(0xFFFF6B35))
                    Text("${GnosticKnowledgeCardsData.cards.size} deep-dive cards", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(GnosticKnowledgeCardsData.cards, key = { it.id }) { card ->
                    val isExpanded = expandedCard == card.id
                    val shape = RoundedCornerShape(16.dp)

                    Column(
                        Modifier.fillMaxWidth().clip(shape)
                            .background(Color(0xFFFF6B35).copy(alpha = 0.04f))
                            .border(1.dp, Color(0xFFFF6B35).copy(alpha = if (isExpanded) 0.5f else 0.2f), shape)
                            .clickable { expandedCard = if (isExpanded) null else card.id }
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(card.emoji, fontSize = 28.sp)
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text(card.title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
                                Text(card.subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                            }
                        }

                        AnimatedVisibility(isExpanded) {
                            Column(Modifier.padding(top = 12.dp)) {
                                card.sections.forEach { section ->
                                    Spacer(Modifier.height(10.dp))
                                    Text(section.title, style = ApertureTypography.labelMedium.copy(fontWeight = FontWeight.Bold), color = Color(0xFFFF6B35))
                                    Spacer(Modifier.height(4.dp))
                                    Text(section.content, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary.copy(alpha = 0.85f), lineHeight = 22.sp)
                                }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(100.dp)) }
            }
        }
    }
}
