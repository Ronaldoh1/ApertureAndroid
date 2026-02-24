package com.sunflow.reignited.aperture.features.divedeeper.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiveDeeperScreen(onBack: () -> Unit = {}) {
    var selectedIceberg by remember { mutableStateOf<String?>(null) }
    val waterBlue = Color(0xFF4DB8E0)

    CosmicBackground {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
    TopAppBar(
                title = { Text("Dive Deeper", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
            }
        ) { pad ->
            Column(
                Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83D\uDC40", fontSize = 44.sp)
                Text("Dive Deeper", style = ApertureTypography.headlineLarge, color = waterBlue)
                Text("This is not vibes anymore. This is open-minded curiosity\naligned to interrogate beyond the surface level.\nYou will find more than meets the eye.",
                    style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
                Spacer(Modifier.height(24.dp))

                Text("EXPLORE", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = ApertureColors.TextMuted)
                Spacer(Modifier.height(12.dp))

                val icebergs = listOf(
                    Triple("\uD83D\uDD3A", "Gnosticism", "The buried map of reality they didn't want you to find"),
                    Triple("\u2696\uFE0F", "The Legal System", "Why the law doesn't mean what you think it means"),
                    Triple("\uD83C\uDFE6", "Banking & Currency", "Who really controls the money supply"),
                    Triple("\uD83C\uDF0D", "Hidden History", "What was erased and why"),
                    Triple("\uD83E\uDDEC", "Food & Health", "The war on your biology")
                )

                icebergs.forEach { (emoji, title, sub) ->
                    IcebergCard(emoji, title, sub, selectedIceberg == title) {
                        selectedIceberg = if (selectedIceberg == title) null else title
                    }
                }

                Spacer(Modifier.height(20.dp))
                Text("COMING SOON", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = ApertureColors.TextMuted.copy(alpha = 0.5f))
                Spacer(Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf("\uD83D\uDE80" to "Space", "\u26A0\uFE0F" to "Pharma").forEach { (e, t) ->
                        Box(
                            Modifier.weight(1f).clip(RoundedCornerShape(10.dp)).background(Color.White.copy(alpha = 0.02f)).padding(12.dp)
                        ) {
                            Column {
                                Text(e, fontSize = 22.sp)
                                Text(t, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted.copy(alpha = 0.4f))
                            }
                        }
                    }
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Composable
private fun IcebergCard(emoji: String, title: String, subtitle: String, expanded: Boolean, onClick: () -> Unit) {
    val depth = if (expanded) 0.12f else 0.05f
    Column(
        Modifier.fillMaxWidth().padding(vertical = 4.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFF4DB8E0).copy(alpha = depth))
            .border(0.5.dp, Color(0xFF4DB8E0).copy(alpha = 0.2f), RoundedCornerShape(14.dp))
            .clickable(onClick = onClick).padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(emoji, fontSize = 28.sp)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                Text(subtitle, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
            }
        }
        if (expanded) {
            Spacer(Modifier.height(12.dp))
            Text("Scroll deeper. Each layer unlocks the next. The surface level is accessible. The bottom changes everything.",
                style = ApertureTypography.bodySmall, color = Color(0xFF4DB8E0).copy(alpha = 0.8f))
            Spacer(Modifier.height(8.dp))
            // Depth layers preview
            listOf("Surface", "Below the Waterline", "Mid-Depth", "The Abyss", "The Void").forEachIndexed { i, label ->
                Row(
                    Modifier.fillMaxWidth().padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(8.dp).clip(CircleShape).background(Color(0xFF4DB8E0).copy(alpha = 1f - i * 0.18f)))
                    Spacer(Modifier.width(10.dp))
                    Text(label, style = ApertureTypography.labelSmall, color = Color(0xFF4DB8E0).copy(alpha = 1f - i * 0.18f))
                }
            }
        }
    }
}
