package com.sunflow.reignited.aperture.features.sunflowstate.ui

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
fun SunFlowStateScreen(onBack: () -> Unit = {}) {
    var currentTool by remember { mutableStateOf<String?>(null) }
    when (currentTool) {
        "bootcamp" -> PhaseZeroBootcampScreen(onBack = { currentTool = null })
        "compass" -> NextLevelCompassScreen(onBack = { currentTool = null })
        "blueprint" -> WeeklyBlueprintScreen(onBack = { currentTool = null })
        "scorecard" -> ExecutionScorecardScreen(onBack = { currentTool = null })
        "errorlog" -> ErrorLogScreen(onBack = { currentTool = null })
        "context" -> LifeContextScreen(onBack = { currentTool = null })
        null -> SunFlowStateScreenContent(onBack = onBack, onTool = { currentTool = it })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SunFlowStateScreenContent(onBack: () -> Unit, onTool: (String) -> Unit) {
    val color = Color(0xFFF39C12)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Sun Flow State", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\u2600\uFE0F", fontSize = 48.sp)
                Text("Sun Flow State", style = ApertureTypography.headlineLarge, color = color)
                Spacer(Modifier.height(20.dp))
                val tools = listOf(
                    Triple("bootcamp", "\uD83C\uDFCB\uFE0F Phase Zero Bootcamp", "14-day psychological decompression"),
                    Triple("compass", "\uD83E\uDDED Next-Level Compass", "Define your 6-12 month vision with pillars"),
                    Triple("blueprint", "\uD83D\uDCCB Weekly Blueprint", "Plan your week aligned to compass pillars"),
                    Triple("scorecard", "\uD83D\uDCCA Execution Scorecard", "Rate how well you executed this week"),
                    Triple("errorlog", "\u26A0\uFE0F Error Log", "Track mistakes without self-judgment"),
                    Triple("context", "\uD83C\uDFE0 Life Context", "Tell us about your day so we can help better"),
                )
                tools.forEach { (key, title, sub) ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 3.dp).clip(RoundedCornerShape(14.dp)).background(color.copy(alpha = 0.06f)).border(0.5.dp, color.copy(alpha = 0.15f), RoundedCornerShape(14.dp)).clickable { onTool(key) }.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) { Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary); Text(sub, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary) }
                        Text("\u203A", fontSize = 18.sp, color = ApertureColors.TextMuted)
                    }
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
