package com.sunflow.reignited.aperture.features.lightanddarkness.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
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
fun LightAndDarknessScreen(onBack: () -> Unit = {}) {
    val gold = Color(0xFFFFD15C)
    val deep = Color(0xFF8C59FF)
    var selectedModule by remember { mutableStateOf(0) }
    val modules = listOf(
        Triple("The Solar Christ", "Every savior is the Sun personified", "\u2600\uFE0F"),
        Triple("Saturn's Shadow", "The dark cube hiding in plain sight", "\uD83D\uDD32"),
        Triple("The 12 Houses", "Zodiac = 12 apostles = 12 tribes", "\u2728"),
        Triple("Etymology of God", "EL, Elohim, Saturn — the linguistic trail", "\uD83D\uDCDC"),
        Triple("Religious Programming", "How institutions hijacked solar wisdom", "\u26D3\uFE0F"),
        Triple("The Decoded Cross", "\u2020 = Solar portal, not execution device", "\u271D\uFE0F"),
        Triple("Pattern Recognition", "Once you see it, you can't unsee it", "\uD83E\uDDE9")
    )
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("Light & Darkness", style = ApertureTypography.titleMedium, color = gold) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\u2600\uFE0F", fontSize = 56.sp)
                Text("The Greatest Story\nEver Told. Decoded.", style = ApertureTypography.headlineMedium.copy(fontSize = 24.sp), color = gold, textAlign = TextAlign.Center)
                Spacer(Modifier.height(4.dp))
                Text("Jordan Maxwell research · Astro-theology · Pattern recognition", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
                Spacer(Modifier.height(20.dp))
                modules.forEachIndexed { i, (title, sub, emoji) ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { selectedModule = i },
                        colors = CardDefaults.cardColors(containerColor = if (selectedModule == i) gold.copy(alpha = 0.12f) else Color.White.copy(alpha = 0.03f)),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(emoji, fontSize = 24.sp)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text(sub, style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = gold.copy(alpha = 0.06f)), shape = RoundedCornerShape(14.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("\uD83D\uDC09", fontSize = 20.sp)
                        Text("Every religion on Earth traces back to the same astronomical observations. The Sun dies for 3 days at winter solstice and is born again. This is the original story.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                    }
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
