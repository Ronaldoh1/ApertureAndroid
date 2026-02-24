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
fun SolarSyncScreen(onBack: () -> Unit = {}) {
    val color = Color(0xFFFFD700)
    var phase by remember { mutableStateOf("sunrise") }

    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Solar Sync", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\u2600\uFE0F", fontSize = 48.sp)
                Text("Solar Sync", style = ApertureTypography.headlineLarge, color = color)
                Text("Pineal activation protocol", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))
                Text("The pineal gland is your connection to source consciousness. Solar gazing at safe hours activates it.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                    Spacer(Modifier.height(16.dp))
                    listOf(Triple("sunrise", "\uD83C\uDF05 Sunrise Protocol", "First 30 min after sunrise. Soft gaze. 10-30 seconds."), Triple("noon", "\u2600\uFE0F Midday Activation", "Eyes closed, face the sun. Feel warmth on third eye. 3-5 min."), Triple("sunset", "\uD83C\uDF07 Sunset Integration", "Last 30 min before sunset. Soft gaze. Gratitude practice.")).forEach { (key, title, desc) -> Card(Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { phase = key }, colors = CardDefaults.cardColors(containerColor = if (phase == key) color.copy(alpha = 0.12f) else color.copy(alpha = 0.04f)), shape = RoundedCornerShape(14.dp)) { Column(Modifier.padding(16.dp)) { Text(title, style = ApertureTypography.titleSmall, color = if (phase == key) color else ApertureColors.TextPrimary); Text(desc, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary) } } }
                    Spacer(Modifier.height(16.dp))
                    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFFFF6B6B).copy(alpha = 0.08f)), shape = RoundedCornerShape(12.dp)) { Text("\u26A0\uFE0F Never stare at the sun during peak hours. Only during the first/last 30 minutes. Start with seconds, not minutes.", style = ApertureTypography.labelSmall, color = Color(0xFFFF6B6B), modifier = Modifier.padding(14.dp)) }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
