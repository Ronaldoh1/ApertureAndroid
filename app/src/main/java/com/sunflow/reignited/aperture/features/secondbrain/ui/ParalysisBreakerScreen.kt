package com.sunflow.reignited.aperture.features.secondbrain.ui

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
fun ParalysisBreakerScreen(onBack: () -> Unit = {}) {
    val color = Color(0xFFFF6600)
    var input by remember { mutableStateOf("") }
    var items by remember { mutableStateOf(listOf<String>()) }

    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Paralysis Breaker", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83D\uDE80", fontSize = 48.sp)
                Text("Paralysis Breaker", style = ApertureTypography.headlineLarge, color = color)
                Spacer(Modifier.height(8.dp))
                Text("ADHD paralysis isn't laziness. It's your PFC unable to sequence steps. This provides EXTERNAL sequencing.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary, textAlign = TextAlign.Center)
                Spacer(Modifier.height(20.dp))
                FeatureRow("micro-steps", "Auto-generate tiny tasks from big ones", color)
                    FeatureRow("energy check", "Adjust task size to energy", color)
                    FeatureRow("body doubling", "You're not alone countdown", color)
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Enter...") }, modifier = Modifier.fillMaxWidth().height(100.dp), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White))
                Spacer(Modifier.height(12.dp))
                Button(onClick = { if (input.isNotBlank()) { items = items + input; input = "" } }, colors = ButtonDefaults.buttonColors(containerColor = color), modifier = Modifier.fillMaxWidth()) { Text("Add") }
                items.reversed().forEach { item -> Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.06f)), shape = RoundedCornerShape(10.dp)) { Text(item, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary, modifier = Modifier.padding(12.dp)) } }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Composable
private fun FeatureRow(title: String, desc: String, color: Color) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp).clip(RoundedCornerShape(10.dp)).background(color.copy(alpha = 0.06f)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(8.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(10.dp))
        Column { Text(title.uppercase(), style = ApertureTypography.labelSmall, color = color); Text(desc, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary) }
    }
}
