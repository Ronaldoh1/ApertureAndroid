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
fun VibeShieldScreen(onBack: () -> Unit = {}) {
    val color = Color(0xFF00E5FF)
    var shieldActive by remember { mutableStateOf(false) }

    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Vibe Shield", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83D\uDEE1\uFE0F", fontSize = 48.sp)
                Text("Vibe Shield", style = ApertureTypography.headlineLarge, color = color)
                Text("Energy protection protocols", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))
                Text("Your vibration is your shield. When you're in a high state, low-frequency energy can't attach. These protocols maintain your field.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { shieldActive = !shieldActive }, colors = ButtonDefaults.buttonColors(containerColor = if (shieldActive) color else color.copy(alpha = 0.3f)), modifier = Modifier.fillMaxWidth().height(56.dp)) { Text(if (shieldActive) "\uD83D\uDEE1\uFE0F SHIELD ACTIVE" else "Activate Shield", style = ApertureTypography.titleSmall) }
                    Spacer(Modifier.height(16.dp))
                    listOf("\uD83D\uDD25 Golden Light Visualization" to "Imagine golden light surrounding your body in a protective sphere.", "\uD83C\uDF0A Salt Bath Protocol" to "Epsom salt + sea salt bath. 20 minutes. Clears energetic attachments.", "\uD83C\uDF3F Sage & Palo Santo" to "Smoke cleansing for physical spaces. Counterclockwise then clockwise.", "\uD83E\uDDD8 Mirror Shield Meditation" to "Visualize mirrored surface around you. Others' energy reflects back to them.").forEach { (title, desc) -> Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) { Column(Modifier.padding(14.dp)) { Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary); Text(desc, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary) } } }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
