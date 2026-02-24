package com.sunflow.reignited.aperture.features.more.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * SettingsScreen — mirrors iOS SettingsView.
 * Sections: Badges, Appearance, Notifications, Accessibility, Features, Security, Data, Feedback.
 */
@Composable
fun SettingsScreen(onBack: () -> Unit = {}) {
    var showBadgeNotifications by remember { mutableStateOf(true) }
    var darkModeEnabled by remember { mutableStateOf(true) }
    var dailyReminders by remember { mutableStateOf(false) }
    var weeklyDigest by remember { mutableStateOf(true) }
    var largeText by remember { mutableStateOf(false) }
    var hapticFeedback by remember { mutableStateOf(true) }

    CosmicBackground {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextSecondary) }
                Text("Settings", style = ApertureTypography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
            }

            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Dragon Settings
                SettingsSection("\uD83D\uDC09 Dragon Settings") {
                    SettingsToggle("Badge Notifications", "Show when you earn sacred geometry", showBadgeNotifications) { showBadgeNotifications = it }
                }

                // Appearance
                SettingsSection("\uD83C\uDFA8 Appearance") {
                    SettingsToggle("Dark Mode", "Optimized for cosmic viewing", darkModeEnabled) { darkModeEnabled = it }
                    Text("Aperture is optimized for dark mode. Light mode coming soon.", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                }

                // Notifications
                SettingsSection("\uD83D\uDD14 Notifications") {
                    SettingsToggle("Daily Reminders", "Gentle nudge to continue learning", dailyReminders) { dailyReminders = it }
                    SettingsToggle("Weekly Digest", "Summary of new content & progress", weeklyDigest) { weeklyDigest = it }
                }

                // Accessibility
                SettingsSection("\u267F Accessibility") {
                    SettingsToggle("Large Text", "Increase text size for readability", largeText) { largeText = it }
                    SettingsToggle("Haptic Feedback", "Vibration on interactions", hapticFeedback) { hapticFeedback = it }
                }

                // Feature Preferences
                SettingsSection("\u2699\uFE0F Feature Preferences") {
                    Text("Customize Features", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary)
                    Text("Enable or disable Food Consciousness, FlowState, etc.", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                }

                // Security
                SettingsSection("\uD83D\uDD12 Security") {
                    Text("Change Password", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary)
                    Text("Manage your account security settings", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                }

                // Data
                SettingsSection("\uD83D\uDCBE Data") {
                    Text("Export Data", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary)
                    Text("Download your progress & bookmarks", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                    Spacer(Modifier.height(8.dp))
                    Text("Delete Account", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = Color(0xFFE74C3C))
                    Text("Permanently remove all data", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                }

                Spacer(Modifier.height(100.dp))
            }
        }
    }
}

@Composable
private fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        Modifier.fillMaxWidth().clip(shape)
            .background(Color.White.copy(alpha = 0.03f))
            .border(1.dp, Color.White.copy(alpha = 0.06f), shape)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(title, style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp), color = ApertureColors.TextMuted)
        content()
    }
}

@Composable
private fun SettingsToggle(title: String, subtitle: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary)
            Text(subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange, colors = SwitchDefaults.colors(checkedThumbColor = Color(0xFFFFD700), checkedTrackColor = Color(0xFFFFD700).copy(alpha = 0.3f)))
    }
}
