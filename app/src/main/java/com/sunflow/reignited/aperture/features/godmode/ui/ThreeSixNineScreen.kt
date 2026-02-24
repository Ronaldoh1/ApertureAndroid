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
fun ThreeSixNineScreen(onBack: () -> Unit = {}) {
    val color = Color(0xFF9933FF)
    var intention by remember { mutableStateOf("") }
    var currentPhase by remember { mutableIntStateOf(3) }
    var reps by remember { mutableIntStateOf(0) }
    var sessions by remember { mutableStateOf(listOf<String>()) }

    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("3-6-9 Encoder", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83D\uDD22", fontSize = 48.sp)
                Text("3-6-9 Encoder", style = ApertureTypography.headlineLarge, color = color)
                Text("Tesla's method for reality imprinting", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))
                Text("Tesla said: \"If you only knew the magnificence of the 3, 6, and 9, then you would have a key to the universe.\"", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary, fontStyle = FontStyle.Italic)
                    Spacer(Modifier.height(16.dp))
                    Text("THE METHOD", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = color)
                    Text("3x morning (plant) \u2192 6x afternoon (embody) \u2192 9x evening (complete)", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
                    Spacer(Modifier.height(16.dp))
                    OutlinedTextField(value = intention, onValueChange = { intention = it }, label = { Text("Your Intention (present tense)") }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                    Spacer(Modifier.height(16.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) { listOf(3 to "Plant", 6 to "Embody", 9 to "Complete").forEach { (n, label) -> Box(Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(if (currentPhase == n) color.copy(alpha = 0.2f) else Color.White.copy(alpha = 0.04f)).border(if (currentPhase == n) 1.dp else 0.5.dp, if (currentPhase == n) color.copy(alpha = 0.5f) else Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp)).clickable { currentPhase = n; reps = 0 }.padding(14.dp), contentAlignment = Alignment.Center) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Text("$n", style = ApertureTypography.headlineSmall, color = if (currentPhase == n) color else ApertureColors.TextMuted); Text(label, style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary) } } } }
                    Spacer(Modifier.height(16.dp))
                    Text("Repetitions: $reps / $currentPhase", style = ApertureTypography.titleSmall, color = color)
                    LinearProgressIndicator(progress = { reps.toFloat() / currentPhase }, modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)), color = color, trackColor = color.copy(alpha = 0.1f))
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { if (reps < currentPhase) reps++ }, enabled = intention.isNotBlank() && reps < currentPhase, colors = ButtonDefaults.buttonColors(containerColor = color), modifier = Modifier.fillMaxWidth()) { Text(if (reps < currentPhase) "Write Intention ($reps/$currentPhase)" else "Phase Complete \u2714\uFE0F") }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
