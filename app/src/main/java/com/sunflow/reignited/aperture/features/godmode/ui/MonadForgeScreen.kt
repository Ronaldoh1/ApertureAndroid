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
fun MonadForgeScreen(onBack: () -> Unit = {}) {
    val color = Color(0xFFFF8000)
    var desire by remember { mutableStateOf("") }
    var scene by remember { mutableStateOf("") }
    var feeling by remember { mutableStateOf("") }
    var shifts by remember { mutableStateOf(listOf<String>()) }

    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Monad Forge", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83D\uDD25", fontSize = 48.sp)
                Text("Monad Forge", style = ApertureTypography.headlineLarge, color = color)
                Text("Create & track reality shifts", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))
                Text("Define your desire with absolute clarity. What would you see, hear, feel if it were already done?",
                        style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                    Spacer(Modifier.height(16.dp))
                    OutlinedTextField(value = desire, onValueChange = { desire = it }, label = { Text("Your Desire") }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(value = scene, onValueChange = { scene = it }, label = { Text("SATS Scene (5-10 seconds)") }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(value = feeling, onValueChange = { feeling = it }, label = { Text("Dominant Feeling") }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { if (desire.isNotBlank()) { shifts = shifts + desire; desire = ""; scene = ""; feeling = "" } }, colors = ButtonDefaults.buttonColors(containerColor = color), modifier = Modifier.fillMaxWidth()) { Text("Create Reality Shift") }
                    if (shifts.isNotEmpty()) { Spacer(Modifier.height(16.dp)); Text("ACTIVE SHIFTS", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = color) }
                    shifts.forEach { s -> Card(Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f)), shape = RoundedCornerShape(12.dp)) { Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) { Text("\uD83D\uDD25", fontSize = 20.sp); Spacer(Modifier.width(10.dp)); Text(s, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary) } } }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
