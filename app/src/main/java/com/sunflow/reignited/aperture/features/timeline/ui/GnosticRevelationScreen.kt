package com.sunflow.reignited.aperture.features.timeline.ui

import androidx.compose.animation.*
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.timeline.entity.*

/**
 * GnosticRevelationScreen — mirrors iOS GnosticRevelationView.
 * Displays all 18 gnostic revelations as expandable cards.
 */
@Composable
fun GnosticRevelationScreen(onBack: () -> Unit = {}) {
    val revelations = GnosticRevelationsData.allRevelations
    var expandedId by remember { mutableStateOf<String?>(null) }

    CosmicBackground {
        Column(Modifier.fillMaxSize()) {
            // Header
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextSecondary) }
                Column {
                    Text("GNOSTIC REVELATIONS", style = ApertureTypography.labelSmall.copy(letterSpacing = 3.sp, fontWeight = FontWeight.Black), color = Color(0xFFFF6B35))
                    Text("${revelations.size} mind-bending reveals", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(revelations, key = { it.id }) { revelation ->
                    val isExpanded = expandedId == revelation.id
                    val typeColor = when (revelation.revealType) {
                        RevealType.ETYMOLOGY -> Color(0xFF3498DB)
                        RevealType.SYMBOLISM -> Color(0xFF9B59B6)
                        RevealType.CALENDAR -> Color(0xFFFFD700)
                        RevealType.INSTITUTIONAL -> Color(0xFFE74C3C)
                        RevealType.MYTHOLOGY -> Color(0xFF2ECC71)
                    }
                    val shape = RoundedCornerShape(16.dp)

                    Column(
                        Modifier.fillMaxWidth().clip(shape)
                            .background(typeColor.copy(alpha = 0.04f))
                            .border(1.dp, typeColor.copy(alpha = if (isExpanded) 0.5f else 0.2f), shape)
                            .clickable { expandedId = if (isExpanded) null else revelation.id }
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(revelation.revealType.name.lowercase().replaceFirstChar { it.uppercase() },
                                style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Bold), color = typeColor)
                            Spacer(Modifier.weight(1f))
                            repeat(revelation.impactLevel) { Text("\uD83D\uDD25", fontSize = 10.sp) }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(revelation.title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
                        Text(revelation.subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)

                        AnimatedVisibility(isExpanded) {
                            Column {
                                Spacer(Modifier.height(12.dp))
                                Text(revelation.mainReveal, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary.copy(alpha = 0.85f), lineHeight = 22.sp)
                                Spacer(Modifier.height(10.dp))
                                Box(
                                    Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                        .background(Color.White.copy(alpha = 0.03f))
                                        .padding(12.dp)
                                ) {
                                    Text("\uD83D\uDCCB ${revelation.evidence}", style = ApertureTypography.labelSmall.copy(fontStyle = FontStyle.Italic), color = ApertureColors.TextSecondary)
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
