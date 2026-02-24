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
import androidx.compose.foundation.horizontalScroll

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SyncTrackerScreen(onBack: () -> Unit = {}) {
    val color = Color(0xFFE666CC)
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Number Pattern") }
    var syncs by remember { mutableStateOf(listOf<Pair<String,String>>()) }

    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Sync Tracker", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\u2728", fontSize = 48.sp)
                Text("Sync Tracker", style = ApertureTypography.headlineLarge, color = color)
                Text("Track reality feedback", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))
                Text("Synchronicities are reality confirming your new assumptions. Track them to strengthen your faith.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                    Spacer(Modifier.height(16.dp))
                    val categories = listOf("Number Pattern", "Unexpected Contact", "Dream Message", "Physical Sign", "Inner Knowing", "Bridge of Incidents")
                    Text("CATEGORY", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) { categories.forEach { c -> Box(Modifier.clip(RoundedCornerShape(8.dp)).background(if (category == c) color.copy(alpha = 0.2f) else Color.White.copy(alpha = 0.04f)).clickable { category = c }.padding(horizontal = 10.dp, vertical = 6.dp)) { Text(c, style = ApertureTypography.labelSmall, color = if (category == c) color else ApertureColors.TextMuted, fontSize = 10.sp) } } }
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("What happened?") }, modifier = Modifier.fillMaxWidth().height(80.dp), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { if (description.isNotBlank()) { syncs = syncs + (category to description); description = "" } }, colors = ButtonDefaults.buttonColors(containerColor = color), modifier = Modifier.fillMaxWidth()) { Text("Log Synchronicity") }
                    if (syncs.isNotEmpty()) { Spacer(Modifier.height(16.dp)); Text("RECENT SYNCS", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = color) }
                    syncs.reversed().take(10).forEach { (cat, desc) -> Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.06f)), shape = RoundedCornerShape(10.dp)) { Column(Modifier.padding(12.dp)) { Text(cat, style = ApertureTypography.labelSmall, color = color); Text(desc, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary) } } }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
