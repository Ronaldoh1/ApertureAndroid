package com.sunflow.reignited.aperture.features.godmode.ui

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
fun GodModeHubScreen(onBack: () -> Unit = {}) {
    var currentTool by remember { mutableStateOf<String?>(null) }

    when (currentTool) {
        "monad" -> MonadForgeScreen(onBack = { currentTool = null })
        "sats" -> SATSChamberScreen(onBack = { currentTool = null })
        "369" -> ThreeSixNineScreen(onBack = { currentTool = null })
        "revision" -> RevisionLabScreen(onBack = { currentTool = null })
        "diet" -> MentalDietScreen(onBack = { currentTool = null })
        "solar" -> SolarSyncScreen(onBack = { currentTool = null })
        "bardo" -> BardoNavigatorScreen(onBack = { currentTool = null })
        "shield" -> VibeShieldScreen(onBack = { currentTool = null })
        "checkin" -> MonadCheckInScreen(onBack = { currentTool = null })
        "sync" -> SyncTrackerScreen(onBack = { currentTool = null })
        null -> GodModeHubContent(onBack = onBack, onTool = { currentTool = it })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GodModeHubContent(onBack: () -> Unit, onTool: (String) -> Unit) {
    val gold = Color(0xFFFFD700)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(
                title = { Text("G O D M O D E", style = ApertureTypography.titleMedium.copy(letterSpacing = 4.sp, fontWeight = FontWeight.Black), color = gold) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(8.dp))
                Box(Modifier.size(80.dp).clip(CircleShape).background(Brush.radialGradient(listOf(gold.copy(alpha = 0.3f), Color.Transparent))), contentAlignment = Alignment.Center) { Text("\u26A1", fontSize = 40.sp) }
                Text("Reality is your operating system", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))

                // Primary Tools Grid
                Text("PRIMARY TOOLS", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = gold.copy(alpha = 0.5f))
                Spacer(Modifier.height(8.dp))
                val primaryTools = listOf(
                    Triple("monad", "\uD83D\uDD25 Monad Forge", "Create & track reality shifts"),
                    Triple("sats", "\uD83C\uDF19 SATS Chamber", "State Akin to Sleep sessions"),
                    Triple("369", "\uD83D\uDD22 3-6-9 Encoder", "Tesla encoding rituals"),
                    Triple("revision", "\u21BA Revision Lab", "Rewrite past events")
                )
                primaryTools.forEach { (key, title, sub) ->
                    GodToolCard(title, sub, gold) { onTool(key) }
                }

                Spacer(Modifier.height(16.dp))
                Text("CONSCIOUSNESS TOOLS", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = gold.copy(alpha = 0.5f))
                Spacer(Modifier.height(8.dp))
                val secondaryTools = listOf(
                    Triple("diet", "\uD83E\uDDE0 Mental Diet", "Catch & flip thoughts"),
                    Triple("solar", "\u2600\uFE0F Solar Sync", "Pineal activation"),
                    Triple("bardo", "\uD83D\uDEAA Bardo Navigator", "Death-rebirth practices"),
                    Triple("shield", "\uD83D\uDEE1\uFE0F Vibe Shield", "Energy protection"),
                    Triple("checkin", "\u2714\uFE0F Monad Check-In", "Daily vibration audit"),
                    Triple("sync", "\u2728 Sync Tracker", "Track synchronicities")
                )
                secondaryTools.forEach { (key, title, sub) ->
                    GodToolCard(title, sub, gold) { onTool(key) }
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Composable
private fun GodToolCard(title: String, subtitle: String, color: Color, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 3.dp).clip(RoundedCornerShape(14.dp))
            .background(color.copy(alpha = 0.06f)).border(0.5.dp, color.copy(alpha = 0.15f), RoundedCornerShape(14.dp))
            .clickable(onClick = onClick).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
            Text(subtitle, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
        }
        Text("\u203A", fontSize = 18.sp, color = ApertureColors.TextMuted)
    }
}
