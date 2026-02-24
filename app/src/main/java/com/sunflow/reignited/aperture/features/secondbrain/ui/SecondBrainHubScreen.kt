package com.sunflow.reignited.aperture.features.secondbrain.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecondBrainHubScreen(onBack: () -> Unit = {}) {
    var currentTool by remember { mutableStateOf<String?>(null) }
    when (currentTool) {
        "dump" -> BrainDumpScreen(onBack = { currentTool = null })
        "mood" -> MoodTrackerScreen(onBack = { currentTool = null })
        "timer" -> HyperfocusTimerScreen(onBack = { currentTool = null })
        "impulse" -> ImpulseShieldScreen(onBack = { currentTool = null })
        "paralysis" -> ParalysisBreakerScreen(onBack = { currentTool = null })
        "reminders" -> AccountabilityRemindersScreen(onBack = { currentTool = null })
        "streaks" -> StreaksScreen(onBack = { currentTool = null })
        null -> SecondBrainHubContent(onBack = onBack, onTool = { currentTool = it })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SecondBrainHubContent(onBack: () -> Unit, onTool: (String) -> Unit) {
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Second Brain", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83E\uDDE0", fontSize = 48.sp)
                Text("SECOND BRAIN", style = ApertureTypography.headlineLarge.copy(letterSpacing = 1.sp), color = ApertureColors.Cyan)
                Text("Your external operating system.\n3 working memory slots \u2192 unlimited.", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
                Spacer(Modifier.height(24.dp))
                val tools = listOf(
                    Triple("dump", "\uD83E\uDDE0 Brain Dump", "Get it out of your head"),
                    Triple("mood", "\uD83D\uDCC8 Mood Tracker", "Name it to tame it"),
                    Triple("timer", "\u23F1\uFE0F Hyperfocus Timer", "ADHD-specific focus sprints"),
                    Triple("impulse", "\uD83D\uDEE1\uFE0F Impulse Shield", "5-second firewall"),
                    Triple("paralysis", "\uD83D\uDE80 Paralysis Breaker", "Emergency start button"),
                    Triple("reminders", "\u23F0 Reminders", "External prefrontal cortex"),
                    Triple("streaks", "\uD83D\uDD25 Streaks & Badges", "Track your consistency")
                )
                tools.forEach { (key, title, sub) ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 3.dp).clip(RoundedCornerShape(14.dp)).background(ApertureColors.Cyan.copy(alpha = 0.06f)).border(0.5.dp, ApertureColors.Cyan.copy(alpha = 0.15f), RoundedCornerShape(14.dp)).clickable { onTool(key) }.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) { Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary); Text(sub, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary) }
                        Text("\u203A", fontSize = 18.sp, color = ApertureColors.TextMuted)
                    }
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
