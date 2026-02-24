package com.sunflow.reignited.aperture.features.awakening.submodules.deprogramming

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
fun DeprogrammingScreen(onBack: () -> Unit = {}) {
    val accent = Color(0xFF27AE60)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("Both Sides Deprogramming", style = ApertureTypography.titleMedium, color = accent) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83E\uDE9E", fontSize = 52.sp)
                Text("Both Sides Deprogramming", style = ApertureTypography.headlineMedium.copy(fontSize = 24.sp), color = accent, textAlign = TextAlign.Center)
                Text("See past left vs right — it\'s up vs down", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
                
                Text("Democrat Blind Spots", style = ApertureTypography.titleMedium.copy(fontSize = 18.sp), color = accent, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDD35", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Corporate Capture", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("When \'progressive\' policies serve corporate interests", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDD35", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Censorship Creep", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("When \'protecting\' speech becomes controlling it", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                Text("Republican Blind Spots", style = ApertureTypography.titleMedium.copy(fontSize = 18.sp), color = accent, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDD34", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Billionaire Worship", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("When \'free market\' means rigged market", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDD34", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("War Machine", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("When \'national defense\' means endless profit", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                Text("The Synthesis", style = ApertureTypography.titleMedium.copy(fontSize = 18.sp), color = accent, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDFE2", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Vertical Awakening", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Stop looking left or right. Look UP.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDFE2", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Common Ground", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("What 90% of Americans actually agree on", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
