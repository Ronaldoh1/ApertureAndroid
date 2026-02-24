package com.sunflow.reignited.aperture.features.cosmos.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlobalSunWorshipScreen(onBack: () -> Unit = {}) {
    val color = Color(0xFFFFD700)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("Global Sun Worship", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(16.dp))
                Text("\u2600\uFE0F", fontSize = 48.sp)
                Text("Global Sun Worship", style = ApertureTypography.headlineLarge, color = color)
                Text("Every ancient civilization worshipped the same sun", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary, textAlign = TextAlign.Center)
                Spacer(Modifier.height(24.dp))
                val sections = listOf("Overview" to "Deep dive into the patterns", "Evidence" to "Historical and archaeological support", "Connections" to "Links to other traditions", "Practice" to "How to apply this understanding")
                sections.forEach { (t, s) -> Card(Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.06f)), shape = RoundedCornerShape(14.dp)) { Column(Modifier.padding(16.dp)) { Text(t, style = ApertureTypography.titleSmall, color = color); Text(s, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary) } } }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
