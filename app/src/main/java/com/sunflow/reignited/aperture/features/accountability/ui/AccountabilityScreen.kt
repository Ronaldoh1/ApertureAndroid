package com.sunflow.reignited.aperture.features.accountability.ui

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
fun AccountabilityScreen(onBack: () -> Unit = {}) {
    var buddyName by remember { mutableStateOf("") }
    var hasBuddy by remember { mutableStateOf(false) }
    var showMorning by remember { mutableStateOf(false) }
    var showReport by remember { mutableStateOf(false) }
    var showGoals by remember { mutableStateOf(false) }
    var showSleep by remember { mutableStateOf(false) }
    var showCheckIn by remember { mutableStateOf(false) }
    var microCheckIns by remember { mutableIntStateOf(0) }

    CosmicBackground {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
    TopAppBar(
                title = { Text("Accountability", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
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
                Text("\uD83C\uDF1F", fontSize = 44.sp)
                Text("Accountability", style = ApertureTypography.headlineLarge, color = Color(0xFFF39C12))
                Text("Daily reports, morning routines & goals", style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(20.dp))

                // Buddy naming
                if (!hasBuddy) {
                    Card(
                        Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF39C12).copy(alpha = 0.08f)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Text("Name Your Buddy", style = ApertureTypography.titleSmall, color = Color(0xFFF39C12))
                            Spacer(Modifier.height(8.dp))
                            Text("Your accountability companion walks with you.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                            Spacer(Modifier.height(12.dp))
                            OutlinedTextField(
                                value = buddyName,
                                onValueChange = { buddyName = it },
                                label = { Text("Buddy name") },
                                modifier = Modifier.fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFFF39C12),
                                    unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White
                                )
                            )
                            Spacer(Modifier.height(12.dp))
                            Button(
                                onClick = { if (buddyName.isNotBlank()) hasBuddy = true },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF39C12)),
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Set Buddy") }
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                }

                // Quick actions grid
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    AccountCard("\uD83C\uDF05", "Morning\nRoutine", Color(0xFFF39C12), Modifier.weight(1f)) { showMorning = !showMorning }
                    AccountCard("\uD83D\uDCCA", "Daily\nReport", Color(0xFF00BCD4), Modifier.weight(1f)) { showReport = !showReport }
                }
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    AccountCard("\u26A1", "Check-In\n$microCheckIns today", Color(0xFF2ECC71), Modifier.weight(1f)) { microCheckIns++; showCheckIn = !showCheckIn }
                    AccountCard("\uD83D\uDE34", "Sleep /\nWake", Color(0xFF9B59B6), Modifier.weight(1f)) { showSleep = !showSleep }
                }
                Spacer(Modifier.height(12.dp))
                ToolCard("\uD83C\uDFAF", "Goal Setting", "Short-term & long-term goals", Color(0xFFF39C12)) { showGoals = !showGoals }

                if (showMorning) {
                    Spacer(Modifier.height(16.dp))
                    ExpandedSection("Morning Routine Builder", Color(0xFFF39C12),
                        "Design your ideal morning. Add steps, reorder, and track completion daily. Your routine anchors your day in sovereignty.")
                }
                if (showReport) {
                    Spacer(Modifier.height(16.dp))
                    ExpandedSection("End of Day Report", Color(0xFF00BCD4),
                        "Reflect on your day: What went well? What patterns did you notice? What will you do differently tomorrow? Your $buddyName wants to know.")
                }
                if (showGoals) {
                    Spacer(Modifier.height(16.dp))
                    ExpandedSection("Goal Setting", Color(0xFFF39C12),
                        "Set short-term goals (this week) and long-term visions (this year). Break them into actionable steps. Track your momentum.")
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Composable
private fun AccountCard(emoji: String, label: String, color: Color, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier.clip(RoundedCornerShape(14.dp))
            .background(color.copy(alpha = 0.08f))
            .border(0.5.dp, color.copy(alpha = 0.25f), RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(emoji, fontSize = 28.sp)
            Spacer(Modifier.height(6.dp))
            Text(label, style = ApertureTypography.labelSmall, color = ApertureColors.TextPrimary, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun ExpandedSection(title: String, color: Color, description: String) {
    var notes by remember { mutableStateOf("") }
    Card(
        Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.06f)),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = ApertureTypography.titleSmall, color = color)
            Spacer(Modifier.height(8.dp))
            Text(description, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = notes, onValueChange = { notes = it },
                label = { Text("Your notes...") },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = color, unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White)
            )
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
