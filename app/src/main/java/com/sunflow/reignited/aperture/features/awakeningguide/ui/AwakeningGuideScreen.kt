package com.sunflow.reignited.aperture.features.awakeningguide.ui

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
fun AwakeningGuideScreen(onBack: () -> Unit = {}) {
    val glow = Color(0xFF99CCF0)
    val warm = Color(0xFFFFD980)
    val heal = Color(0xFF66D99A)
    var phase by remember { mutableStateOf("landing") }

    CosmicBackground {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
    TopAppBar(
                title = { Text("Awakening Guide", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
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
                Text("\uD83D\uDCA1", fontSize = 48.sp)
                Text("You're Not Crazy.", style = ApertureTypography.headlineLarge, color = glow)
                Text("You're Waking Up.", style = ApertureTypography.headlineSmall, color = warm)
                Spacer(Modifier.height(8.dp))
                Text("This guide walks you through what's happening to your body, mind, and soul. Calmly. Privately. With love.",
                    style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary, textAlign = TextAlign.Center)
                Spacer(Modifier.height(24.dp))

                // Phase cards
                PhaseCard("\uD83D\uDEEC", "Emergency Landing", "\"I think something is happening to me\"", glow, phase == "landing") { phase = "landing" }
                PhaseCard("\u2764\uFE0F", "Acute Support (Day 1-7)", "Check-ins, grounding, biology explained", Color(0xFFFF6B6B), phase == "acute") { phase = "acute" }
                PhaseCard("\uD83C\uDF93", "Education", "Courses, birth chart, synchronicities, chakras", warm, phase == "education") { phase = "education" }
                PhaseCard("\uD83C\uDF31", "Integration", "Routines, journal, purpose alignment", heal, phase == "integration") { phase = "integration" }

                Spacer(Modifier.height(20.dp))
                // Symptom explainer
                ToolCard("\u2753", "What's Happening To Me?", "Every awakening symptom explained. Biology + Spirit + Relief.", glow) {}
                ToolCard("\uD83C\uDF00", "Chakra Healing", "7 energy centers. Guided healing. Prayers. Mantras. Yoga.", Color(0xFF9B59B6)) {}
                ToolCard("\u26A0\uFE0F", "Mental Health Screener", "Private self-assessment. We care about your safety.", Color(0xFFFF6B6B)) {}

                Spacer(Modifier.height(16.dp))
                Card(
                    Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.04f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        "\u26A0\uFE0F All data is local-only. Encrypted. No cloud sync. This is YOUR moment. Private. Sacred.",
                        style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted,
                        modifier = Modifier.padding(16.dp), textAlign = TextAlign.Center
                    )
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Composable
private fun PhaseCard(emoji: String, title: String, desc: String, color: Color, active: Boolean, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 4.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(if (active) color.copy(alpha = 0.12f) else color.copy(alpha = 0.04f))
            .border(if (active) 1.dp else 0.5.dp, color.copy(alpha = if (active) 0.5f else 0.15f), RoundedCornerShape(14.dp))
            .clickable(onClick = onClick).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(emoji, fontSize = 28.sp)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = ApertureTypography.titleSmall, color = if (active) color else ApertureColors.TextPrimary)
            Text(desc, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
        }
        if (active) Text("\u2714\uFE0F", fontSize = 18.sp)
    }
}

@Composable
private fun ToolCard(emoji: String, title: String, subtitle: String, color: Color, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(color.copy(alpha = 0.08f))
            .border(0.5.dp, color.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(emoji, fontSize = 28.sp)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
            Text(subtitle, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
        }
    }
}
