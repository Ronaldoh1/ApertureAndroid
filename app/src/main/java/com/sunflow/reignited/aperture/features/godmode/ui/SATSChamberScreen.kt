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
fun SATSChamberScreen(onBack: () -> Unit = {}) {
    val color = Color(0xFF4D4DCC)
    var scene by remember { mutableStateOf("") }
    var feeling by remember { mutableStateOf("") }
    var duration by remember { mutableIntStateOf(14) }
    var isActive by remember { mutableStateOf(false) }
    var phase by remember { mutableStateOf("Preparation") }

    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("SATS Chamber", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83C\uDF19", fontSize = 48.sp)
                Text("SATS Chamber", style = ApertureTypography.headlineLarge, color = color)
                Text("State Akin to Sleep", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))
                if (!isActive) {
                        Text("Neville Goddard's manifestation technique:\n1. Lie down ready to sleep\n2. Relax completely\n3. Create a short scene implying wish fulfilled\n4. Loop until you fall asleep\n5. FEEL it real", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                        Spacer(Modifier.height(16.dp))
                        OutlinedTextField(value = scene, onValueChange = { scene = it }, label = { Text("Your Scene (5-10 seconds)") }, modifier = Modifier.fillMaxWidth().height(100.dp), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(value = feeling, onValueChange = { feeling = it }, label = { Text("Dominant feeling when fulfilled") }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                        Spacer(Modifier.height(12.dp))
                        Text("COMMITMENT", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) { listOf(7, 14, 21, 30).forEach { d -> Box(Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(if (duration == d) color.copy(alpha = 0.3f) else Color.White.copy(alpha = 0.04f)).clickable { duration = d }.padding(10.dp), contentAlignment = Alignment.Center) { Text("$d nights", style = ApertureTypography.labelSmall, color = if (duration == d) color else ApertureColors.TextMuted) } } }
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = { isActive = true }, enabled = scene.isNotBlank(), colors = ButtonDefaults.buttonColors(containerColor = color), modifier = Modifier.fillMaxWidth()) { Text("Begin SATS Session") }
                    } else {
                        Spacer(Modifier.height(40.dp))
                        Text(phase.uppercase(), style = ApertureTypography.labelSmall.copy(letterSpacing = 4.sp), color = color)
                        Spacer(Modifier.height(20.dp))
                        Box(Modifier.size(200.dp).clip(CircleShape).background(Brush.radialGradient(listOf(color.copy(alpha = 0.3f), Color.Transparent))), contentAlignment = Alignment.Center) { Text("\uD83C\uDF19", fontSize = 80.sp) }
                        Spacer(Modifier.height(20.dp))
                        Text("Close your eyes.\nSee your scene.\nFEEL it done.", style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary, textAlign = TextAlign.Center)
                        Spacer(Modifier.height(24.dp))
                        listOf("Preparation" to "Relaxation", "Relaxation" to "Visualization", "Visualization" to "Feeling", "Feeling" to "Completion").forEach { (from, to) -> if (phase == from) { Button(onClick = { phase = to }, colors = ButtonDefaults.buttonColors(containerColor = color.copy(alpha = 0.3f)), modifier = Modifier.fillMaxWidth()) { Text("Next: $to") } } }
                        if (phase == "Completion") { Text("Session complete. Sleep with the feeling.", style = ApertureTypography.titleSmall, color = color); Spacer(Modifier.height(12.dp)); Button(onClick = { isActive = false; phase = "Preparation" }, colors = ButtonDefaults.buttonColors(containerColor = color), modifier = Modifier.fillMaxWidth()) { Text("Done") } }
                    }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
