package com.sunflow.reignited.aperture.features.government.ui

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
fun GovernmentScreen(onBack: () -> Unit = {}) {
    var selectedView by remember { mutableStateOf("officials") }

    CosmicBackground {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
    TopAppBar(
                title = { Text("Government", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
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
                Text("\uD83C\uDFDB\uFE0F", fontSize = 44.sp)
                Text("Government", style = ApertureTypography.headlineLarge, color = Color(0xFF3498DB))
                Text("Know who represents you — and who pays them", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))

                // Toggle
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("officials" to "Officials", "2026" to "2026 Elections").forEach { (key, label) ->
                        Box(
                            Modifier.weight(1f).clip(RoundedCornerShape(10.dp))
                                .background(if (selectedView == key) Color(0xFF3498DB).copy(alpha = 0.2f) else Color.White.copy(alpha = 0.04f))
                                .border(0.5.dp, if (selectedView == key) Color(0xFF3498DB).copy(alpha = 0.5f) else Color.White.copy(alpha = 0.1f), RoundedCornerShape(10.dp))
                                .clickable { selectedView = key }.padding(12.dp),
                            contentAlignment = Alignment.Center
                        ) { Text(label, style = ApertureTypography.labelMedium, color = if (selectedView == key) Color(0xFF3498DB) else ApertureColors.TextSecondary) }
                    }
                }
                Spacer(Modifier.height(16.dp))

                if (selectedView == "officials") {
                    listOf("Executive" to "\uD83C\uDFDB\uFE0F", "Legislative" to "\u2696\uFE0F", "Judicial" to "\uD83D\uDD28", "State" to "\uD83C\uDFE2").forEach { (branch, emoji) ->
                        ToolCard(emoji, branch, "View $branch branch officials & donors", Color(0xFF3498DB)) {}
                    }
                } else {
                    ToolCard("\u2611\uFE0F", "2026 Campaign Tracker", "Who's running, where they stand, who pays them", Color(0xFF9B59B6)) {}
                    ToolCard("\uD83D\uDCCA", "Key Senate Races", "Competitive seats to watch", Color(0xFFE74C3C)) {}
                    ToolCard("\uD83D\uDD0D", "Research Candidates", "Follow the money, read the votes", Color(0xFF2ECC71)) {}
                }
                Spacer(Modifier.height(80.dp))
            }
        }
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
