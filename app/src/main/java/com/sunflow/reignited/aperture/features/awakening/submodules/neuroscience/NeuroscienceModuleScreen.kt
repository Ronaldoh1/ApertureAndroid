package com.sunflow.reignited.aperture.features.awakening.submodules.neuroscience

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
fun NeuroscienceModuleScreen(onBack: () -> Unit = {}) {
    val accent = Color(0xFFE91E63)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("Neuroscience of Manipulation", style = ApertureTypography.titleMedium, color = accent) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83E\uDDE0", fontSize = 52.sp)
                Text("Neuroscience of Manipulation", style = ApertureTypography.headlineMedium.copy(fontSize = 24.sp), color = accent, textAlign = TextAlign.Center)
                Text("Know your brain so they can\'t target it", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
                
                Text("Your Brain\'s Exploits", style = ApertureTypography.titleMedium.copy(fontSize = 18.sp), color = accent, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83E\uDDE0", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Amygdala Hijack", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Fear bypasses rational thought — news uses this constantly", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDC41\uFE0F", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Confirmation Bias", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("You see what you already believe", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDCF1", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Dopamine Loops", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Social media is engineered to be addictive", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDCAC", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Social Proof", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("If everyone believes it, it must be true... right?", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                Text("Defense Mechanisms", style = ApertureTypography.titleMedium.copy(fontSize = 18.sp), color = accent, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDEE1\uFE0F", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Metacognition", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Think about your thinking", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\u23F8\uFE0F", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("The Pause", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Insert a gap between stimulus and response", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDD2C", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Source Analysis", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Who benefits from you believing this?", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
