package com.sunflow.reignited.aperture.features.awakening.submodules.mirrorprinciple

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
fun MirrorPrincipleScreen(onBack: () -> Unit = {}) {
    val accent = Color(0xFFFFD700)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("The Mirror Principle", style = ApertureTypography.titleMedium, color = accent) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83E\uDE9E", fontSize = 52.sp)
                Text("The Mirror Principle", style = ApertureTypography.headlineMedium.copy(fontSize = 24.sp), color = accent, textAlign = TextAlign.Center)
                Text("Reality reflects your consciousness back to you", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
                
                Text("Core Teaching", style = ApertureTypography.titleMedium.copy(fontSize = 18.sp), color = accent, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83E\uDE9E", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("As Within, So Without", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Your external world is a mirror of your internal state", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDD25", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Triggers Are Teachers", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("What upsets you reveals unhealed parts of you", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\u2728", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Projection & Shadow", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Jung\'s shadow work through the lens of consciousness", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text("\uD83D\uDCA1", fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("Changing the Reflection", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text("Transform within, watch reality shift", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
