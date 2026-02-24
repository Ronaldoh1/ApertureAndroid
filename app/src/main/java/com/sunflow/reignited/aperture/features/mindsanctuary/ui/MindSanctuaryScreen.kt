package com.sunflow.reignited.aperture.features.mindsanctuary.ui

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
fun MindSanctuaryScreen(onBack: () -> Unit = {}) {
    var section by remember { mutableStateOf("breathe") }
    var isBreathing by remember { mutableStateOf(false) }
    var breathCount by remember { mutableIntStateOf(0) }
    var currentMood by remember { mutableIntStateOf(5) }
    var moodNote by remember { mutableStateOf("") }

    val calm = Color(0xFF4A90D9)

    CosmicBackground {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
    TopAppBar(
                title = { Text("Mind Sanctuary", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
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
                Text("\uD83E\uDDD8", fontSize = 48.sp)
                Text("Mind Sanctuary", style = ApertureTypography.headlineLarge, color = calm)
                Text("Calm first. Then see clearly.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(16.dp))

                // Section selector
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("breathe" to "\uD83C\uDF2C\uFE0F Breathe", "ground" to "\uD83C\uDF33 Ground", "mood" to "\uD83D\uDCC8 Mood").forEach { (key, label) ->
                        Box(
                            Modifier.weight(1f).clip(RoundedCornerShape(10.dp))
                                .background(if (section == key) calm.copy(alpha = 0.2f) else Color.White.copy(alpha = 0.04f))
                                .clickable { section = key }.padding(10.dp),
                            contentAlignment = Alignment.Center
                        ) { Text(label, style = ApertureTypography.labelSmall, color = if (section == key) calm else ApertureColors.TextMuted) }
                    }
                }
                Spacer(Modifier.height(20.dp))

                when (section) {
                    "breathe" -> {
                        // Breathing circle
                        Box(
                            Modifier.size(200.dp).clip(CircleShape)
                                .background(Brush.radialGradient(listOf(calm.copy(alpha = 0.3f), calm.copy(alpha = 0.05f)))),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(if (isBreathing) "Breathe..." else "Tap to Start", style = ApertureTypography.titleMedium, color = calm)
                        }
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { isBreathing = !isBreathing; if (isBreathing) breathCount++ },
                            colors = ButtonDefaults.buttonColors(containerColor = calm),
                            modifier = Modifier.fillMaxWidth()
                        ) { Text(if (isBreathing) "Stop" else "Start 4-7-8 Breathing") }
                        Spacer(Modifier.height(8.dp))
                        Text("Sessions today: $breathCount", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                        Spacer(Modifier.height(16.dp))
                        listOf("4-7-8 Breathing" to "Classic anxiety relief", "Box Breathing" to "SEAL-approved focus", "Wim Hof" to "Energy & clarity").forEach { (t, s) ->
                            ToolCard("\uD83C\uDF2C\uFE0F", t, s, calm) {}
                        }
                    }
                    "ground" -> {
                        Text("5-4-3-2-1 Grounding", style = ApertureTypography.titleMedium, color = calm)
                        Spacer(Modifier.height(12.dp))
                        listOf("5 things you can SEE", "4 things you can TOUCH", "3 things you can HEAR", "2 things you can SMELL", "1 thing you can TASTE").forEach {
                            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = calm.copy(alpha = 0.06f)), shape = RoundedCornerShape(10.dp)) {
                                Text(it, style = ApertureTypography.bodyMedium, color = ApertureColors.TextPrimary, modifier = Modifier.padding(14.dp))
                            }
                        }
                    }
                    "mood" -> {
                        Text("How are you feeling?", style = ApertureTypography.titleMedium, color = calm)
                        Spacer(Modifier.height(12.dp))
                        Slider(value = currentMood.toFloat(), onValueChange = { currentMood = it.toInt() }, valueRange = 1f..10f, steps = 8, colors = SliderDefaults.colors(thumbColor = calm, activeTrackColor = calm))
                        Text("$currentMood / 10", style = ApertureTypography.headlineSmall, color = calm)
                        Spacer(Modifier.height(12.dp))
                        OutlinedTextField(
                            value = moodNote, onValueChange = { moodNote = it },
                            label = { Text("What's on your mind?") },
                            modifier = Modifier.fillMaxWidth().height(100.dp),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = calm, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White)
                        )
                    }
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
