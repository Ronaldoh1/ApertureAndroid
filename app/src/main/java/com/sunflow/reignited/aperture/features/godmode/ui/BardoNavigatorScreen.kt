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
fun BardoNavigatorScreen(onBack: () -> Unit = {}) {
    val color = Color(0xFF4D1A4D)
    var selectedBardo by remember { mutableStateOf("dying") }

    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Bardo Navigator", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83D\uDEAA", fontSize = 48.sp)
                Text("Bardo Navigator", style = ApertureTypography.headlineLarge, color = color)
                Text("Death-rebirth consciousness practices", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))
                Text("The Tibetan Book of the Dead describes bardos \u2014 transitional states of consciousness. Understanding them is understanding the cycle of reality creation.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                    Spacer(Modifier.height(16.dp))
                    listOf(Triple("dying", "Bardo of Dying", "The dissolution of elements. Practice: Let go of attachments."), Triple("reality", "Bardo of Reality", "Pure luminosity appears. Practice: Recognize the clear light."), Triple("becoming", "Bardo of Becoming", "Consciousness seeks rebirth. Practice: Direct your next manifestation.")).forEach { (key, title, desc) -> Card(Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { selectedBardo = key }, colors = CardDefaults.cardColors(containerColor = if (selectedBardo == key) color.copy(alpha = 0.15f) else Color.White.copy(alpha = 0.03f)), shape = RoundedCornerShape(14.dp)) { Column(Modifier.padding(16.dp)) { Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary); Text(desc, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary) } } }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
