package com.sunflow.reignited.aperture.features.awakening.submodules.levelsofthinking

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LevelsOfThinkingScreen(onBack: () -> Unit = {}) {
    val accent = Color(0xFF3498DB)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("Levels of Thinking", style = ApertureTypography.titleMedium, color = accent) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83E\uDDE0", fontSize = 52.sp)
                Text("Levels of Thinking", style = ApertureTypography.headlineMedium.copy(fontSize = 24.sp), color = accent, textAlign = TextAlign.Center)
                Text("Bloom\'s Pyramid: why society is stuck at the bottom", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
                
                Text("The Pyramid", style = ApertureTypography.titleMedium.copy(fontSize = 18.sp), color = accent, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("1\uFE0F\u20E3", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Remember", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Base level: memorize and regurgitate facts", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("2\uFE0F\u20E3", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Understand", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Explain ideas in your own words", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("3\uFE0F\u20E3", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Apply", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Use knowledge in new situations", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("4\uFE0F\u20E3", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Analyze", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Break apart arguments, find hidden assumptions", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("5\uFE0F\u20E3", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Evaluate", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Judge quality of reasoning and evidence", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("6\uFE0F\u20E3", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Create", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Synthesize new frameworks and solutions", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                Text("The Problem", style = ApertureTypography.titleMedium.copy(fontSize = 18.sp), color = accent, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\u26A0\uFE0F", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Schools Stop At Level 2", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("The system deliberately keeps you from levels 4-6", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDCA1", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Critical Thinking Is Trained Out", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Asking \'why\' is discouraged by design", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
