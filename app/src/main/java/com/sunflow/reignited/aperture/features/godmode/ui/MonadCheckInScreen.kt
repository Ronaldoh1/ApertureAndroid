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
fun MonadCheckInScreen(onBack: () -> Unit = {}) {
    val color = Color(0xFF33CC66)
    var vibration by remember { mutableIntStateOf(5) }
    var gratitude by remember { mutableStateOf("") }
    var intention by remember { mutableStateOf("") }

    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Monad Check-In", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\u2714\uFE0F", fontSize = 48.sp)
                Text("Monad Check-In", style = ApertureTypography.headlineLarge, color = color)
                Text("Daily vibration audit", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))
                Text("Daily check-in with your Monad \u2014 the divine spark within. How aligned are you today?", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                    Spacer(Modifier.height(20.dp))
                    Text("VIBRATION LEVEL", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = color)
                    Text("$vibration / 10", style = ApertureTypography.headlineLarge, color = color)
                    Slider(value = vibration.toFloat(), onValueChange = { vibration = it.toInt() }, valueRange = 1f..10f, steps = 8, colors = SliderDefaults.colors(thumbColor = color, activeTrackColor = color))
                    Spacer(Modifier.height(16.dp))
                    OutlinedTextField(value = gratitude, onValueChange = { gratitude = it }, label = { Text("3 things I'm grateful for") }, modifier = Modifier.fillMaxWidth().height(80.dp), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(value = intention, onValueChange = { intention = it }, label = { Text("Today's intention") }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { gratitude = ""; intention = ""; vibration = 5 }, colors = ButtonDefaults.buttonColors(containerColor = color), modifier = Modifier.fillMaxWidth()) { Text("Complete Check-In") }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
