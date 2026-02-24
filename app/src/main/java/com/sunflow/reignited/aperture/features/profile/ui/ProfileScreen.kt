package com.sunflow.reignited.aperture.features.profile.ui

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
fun ProfileScreen(onBack: () -> Unit = {}) {
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Profile", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(20.dp))
                ProfileHeaderSection()
                Spacer(Modifier.height(24.dp))

                ProfileCard("Journey Progress", ApertureColors.Cyan) {
                    Text("Awakening Level: Seeker", style = ApertureTypography.bodyMedium, color = ApertureColors.TextPrimary)
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(progress = { 0.35f }, modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)), color = ApertureColors.Cyan, trackColor = ApertureColors.Cyan.copy(alpha = 0.1f))
                    Text("35% to Questioner", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                }

                ProfileCard("Achievements", ApertureColors.Gold) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        listOf("\uD83C\uDFAF First Course", "\uD83D\uDD25 7-Day Streak", "\uD83E\uDDE0 Brain Dumper").forEach {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(it.split(" ")[0], fontSize = 24.sp)
                                Text(it.substringAfter(" "), style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
                            }
                        }
                    }
                }

                ProfileCard("Settings", ApertureColors.TextMuted) {
                    listOf("Notifications" to true, "Dark Mode" to true, "Haptic Feedback" to true).forEach { (label, default) ->
                        var checked by remember { mutableStateOf(default) }
                        Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(label, style = ApertureTypography.bodyMedium, color = ApertureColors.TextPrimary, modifier = Modifier.weight(1f))
                            Switch(checked = checked, onCheckedChange = { checked = it }, colors = SwitchDefaults.colors(checkedThumbColor = ApertureColors.Cyan, checkedTrackColor = ApertureColors.Cyan.copy(alpha = 0.3f)))
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE74C3C).copy(alpha = 0.2f)), modifier = Modifier.fillMaxWidth()) { Text("Sign Out", color = Color(0xFFE74C3C)) }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
