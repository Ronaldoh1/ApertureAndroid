package com.sunflow.reignited.aperture.features.more.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

/**
 * MoreScreen — mirrors iOS MoreView.swift.
 * Full menu hub with 22+ feature cards.
 */
@Composable
fun MoreScreen(
    modifier: Modifier = Modifier,
    onTabSelected: (Int) -> Unit = {},
) {
    CosmicBackground {
        Column(
            modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MoreHeaderSection()

            // Sacred Geometry Badges
            MoreMenuCard("\u2728", "Sacred Geometry", "Your earned badges & achievements", Color(0xFFFFD700), badge = "\u2728 0") {}

            // Revelations
            MoreMenuCard("\uD83D\uDC41\uFE0F", "Revelations", "App tracking, data harvesting & behavioral exploitation", Color(0xFFE74C3C), badge = "\uD83D\uDD2E NEW") {}

            // Accountability
            MoreMenuCard("\uD83E\uDDD1\u200D\uD83E\uDD1D\u200D\uD83E\uDDD1", "Accountability", "Daily reports, morning routines & goals", Color(0xFFFFD966), badge = "\u2600\uFE0F NEW") {}

            // Sun Flow State
            MoreMenuCard("\uD83E\uDDE0", "Sun Flow State", "Your mental operating system", Color(0xFFFFD966), badge = "\u2600\uFE0F OS") {}

            // Dive Deeper
            MoreMenuCard("\u2B07\uFE0F", "Dive Deeper", "Interrogate beyond the surface level \uD83D\uDC40", Color(0xFF4DB8E6), badge = "\uD83D\uDD3A") {}

            // Alexandria
            MoreMenuCard("\uD83D\uDCDA", "Alexandria", "Sacred Library & primary sources", Color(0xFF9B59B6)) { onTabSelected(4) }

            // Profile
            MoreMenuCard("\uD83D\uDC64", "Profile", "Your spiritual journey stats", ApertureColors.Cyan) {}

            // Journey Progress
            MoreMenuCard("\uD83D\uDCC8", "Journey Progress", "Track your awakening journey", Color(0xFF2ECC71)) {}

            // Bookmarks
            MoreMenuCard("\uD83D\uDD16", "Bookmarks", "Saved content for later", Color(0xFFFFD700)) {}

            // FlowState
            MoreMenuCard("\uD83E\uDDE0", "FlowState", "AI-guided focus sessions", Color(0xFF9B59B6), badge = "\u2728 PRO") {}

            // Cosmic Notes
            MoreMenuCard("\uD83D\uDCDD", "Cosmic Notes", "Notes, tasks & checklists — everywhere", Color(0xFF66B3FF), badge = "\uD83D\uDCDD NEW") {}

            // Unlearn
            MoreMenuCard("\uD83C\uDF0D", "Unlearn", "Deprogram inherited bias through awareness", Color(0xFF4DCC80), badge = "\uD83C\uDF0D NEW") {}

            // Signal vs Noise
            MoreMenuCard("\uD83D\uDCE1", "Signal vs Noise", "See through the media static", ApertureColors.Cyan, badge = "\uD83D\uDCE1 NEW") {}

            // Digital Hygiene
            MoreMenuCard("\uD83E\uDDF9", "Digital Hygiene", "Clean your feed, clear your mind", Color(0xFF33B3E6), badge = "\uD83E\uDDF9 NEW") {}

            // Economy Wake-Up
            MoreMenuCard("\uD83D\uDCB0", "Economy Wake-Up", "What\'s happening while you\'re distracted", Color(0xFFFFD966), badge = "\uD83D\uDCB0 NEW") {}

            // Print & Share
            MoreMenuCard("\uD83D\uDDA8\uFE0F", "Print & Share", "PDF cheat sheets for your fridge", Color(0xFF2ECC71), badge = "\uD83D\uDDA8\uFE0F NEW") {}

            // Voice Scanner
            MoreMenuCard("\uD83C\uDFA4", "Voice Scanner", "Hands-free label checking", ApertureColors.Cyan, badge = "\uD83C\uDFA4 NEW") {}

            // Systemic Exposure
            MoreMenuCard("\uD83D\uDD25", "Systemic Exposure", "What else did they lie about?", Color(0xFFE74C3C), badge = "\uD83D\uDD25 NEW") {}

            // Food Consciousness
            MoreMenuCard("\uD83C\uDF31", "Food Consciousness", "Scan ingredients, expose fast food & drinks", Color(0xFF2ECC71), badge = "\uD83E\uDDEC NEW") {}

            // Sources & Further Reading
            MoreMenuCard("\uD83D\uDCDA", "Sources & Further Reading", "Citations, primary texts, and transparency", Color(0xFFFFD700), badge = "\uD83D\uDCDA") {}

            // Voice Settings
            MoreMenuCard("\uD83D\uDDE3\uFE0F", "Voice Settings", "Choose narration voice, style & speed", ApertureColors.Cyan) {}

            // Settings
            MoreMenuCard("\u2699\uFE0F", "Settings", "Notifications, permissions & preferences", ApertureColors.TextMuted) {}

            // Send Feedback
            MoreMenuCard("\uD83D\uDCAC", "Send Feedback", "Bug reports, feature requests, love notes \u2600\uFE0F", Color(0xFF00BCD4)) {}

            // FAQ
            MoreMenuCard("\u2753", "FAQ", "Common questions answered", Color(0xFFFFD700)) {}

            // About
            MoreMenuCard("\u2139\uFE0F", "About Aperture", "The truth shall set you free", Color(0xFF9B59B6)) {}

            MoreAppInfoSection()

            Spacer(Modifier.height(100.dp))
        }
    }
}
