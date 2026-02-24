package com.sunflow.reignited.aperture.features.awakening.submodules.realitytheories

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
fun RealityTheoriesScreen(onBack: () -> Unit = {}) {
    val accent = Color(0xFF9C27B0)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("Theories About Reality", style = ApertureTypography.titleMedium, color = accent) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83C\uDF0C", fontSize = 52.sp)
                Text("Theories About Reality", style = ApertureTypography.headlineMedium.copy(fontSize = 24.sp), color = accent, textAlign = TextAlign.Center)
                Text("Do you dare to peek? \uD83D\uDC40", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
                
                Text("The Theories", style = ApertureTypography.titleMedium.copy(fontSize = 18.sp), color = accent, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83C\uDFAE", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Simulation Hypothesis", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("We\'re in a cosmic video game", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83C\uDF0C", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Holographic Universe", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Reality is a 2D projection", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\u267E\uFE0F", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Biocentrism", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Consciousness creates reality, not the other way", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83C\uDF00", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Many Worlds", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Every possibility exists in parallel", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\u2728", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Idealism", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Mind is fundamental, matter is derivative", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
