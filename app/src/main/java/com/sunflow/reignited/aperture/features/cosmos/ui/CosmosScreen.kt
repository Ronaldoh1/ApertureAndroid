package com.sunflow.reignited.aperture.features.cosmos.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.sunflow.reignited.aperture.features.cosmos.entity.*

/**
 * CosmosScreen — mirrors iOS CosmosView.swift (686 lines).
 * Main Cosmos module: Realms view, Religion Decoded, Pattern Recognition,
 * Kingdom Within, Christ Within, Global Sun Worship, Solar Disconnection.
 */
@Composable
fun CosmosScreen(modifier: Modifier = Modifier) {
    var selectedSegment by remember { mutableStateOf(CosmosSegment.SPHERES) }

    CosmicBackground {
        Column(modifier.fillMaxSize()) {
            // Header
            Column(Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                Text("\uD83C\uDF0C COSMOS", style = ApertureTypography.labelSmall.copy(letterSpacing = 3.sp, fontWeight = FontWeight.Black), color = ApertureColors.Cyan)
                Text("Gnostic Architecture of Reality", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
            }

            // Segmented control
            CosmosSegmentedControl(
                selectedSegment = selectedSegment,
                onSegmentSelected = { selectedSegment = it },
            )

            // Content
            when (selectedSegment) {
                CosmosSegment.SPHERES -> RealmsContent()
                CosmosSegment.TRADITIONS -> ReligionDecodedContent()
                CosmosSegment.ENTITIES -> PatternsContent()
            }
        }
    }
}

@Composable
private fun RealmsContent() {
    val realms = GnosticCosmology.realmsTopToBottom
    var selectedRealm by remember { mutableStateOf<CosmicRealm?>(null) }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("THE GNOSTIC MAP OF REALITY", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = Color(0xFFFFD700))
        Text("11 realms from the Pleroma to Hyle. Tap to explore.", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
        Spacer(Modifier.height(4.dp))

        realms.forEach { realm ->
            val colors = listOf(Color(0xFF2ECC71), ApertureColors.Cyan, Color(0xFF3498DB), Color(0xFF9B59B6), Color(0xFFFFD700), Color(0xFFE67E22), Color(0xFFE74C3C))
            val color = colors[realm.order % colors.size]
            val shape = RoundedCornerShape(16.dp)

            Column(
                Modifier.fillMaxWidth().clip(shape)
                    .background(color.copy(alpha = 0.05f))
                    .border(1.dp, color.copy(alpha = 0.2f), shape)
                    .clickable { selectedRealm = realm }
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("${realm.order}", style = ApertureTypography.headlineMedium.copy(fontWeight = FontWeight.Black), color = color.copy(alpha = 0.3f))
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(realm.name, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
                        Text(realm.subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        Text("\uD83D\uDC79 THE DEMONIZED ONES", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = Color(0xFFE74C3C))
        GnosticCosmology.demonizedOnes.forEach { entity ->
            DemonizedCard(entity)
        }

        Spacer(Modifier.height(100.dp))
    }
}

@Composable
private fun DemonizedCard(entity: CosmicEntity) {
    val shape = RoundedCornerShape(14.dp)
    var expanded by remember { mutableStateOf(false) }
    Column(
        Modifier.fillMaxWidth().clip(shape)
            .background(Color(0xFFE74C3C).copy(alpha = 0.04f))
            .border(1.dp, Color(0xFFE74C3C).copy(alpha = 0.15f), shape)
            .clickable { expanded = !expanded }
            .padding(14.dp)
    ) {
        Text(entity.name, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
        Text(entity.titles.joinToString(" \u2022 "), style = ApertureTypography.labelSmall, color = Color(0xFFE74C3C).copy(alpha = 0.7f))
        if (expanded) {
            Spacer(Modifier.height(8.dp))
            Text(entity.description, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary.copy(alpha = 0.85f), lineHeight = 22.sp)
        }
    }
}

@Composable
private fun ReligionDecodedContent() {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("RELIGION DECODED", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = Color(0xFF9B59B6))
        Text("Cross-tradition pattern recognition", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)

        ReligionDecodedData.sunWorshipConnections.forEach { (religion, connection) ->
            SunConnectionCard(religion, connection)
        }

        Spacer(Modifier.height(16.dp))
        Text("CONTROL MECHANISMS", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = Color(0xFFE74C3C))
        ReligionDecodedData.controlMechanisms.forEach { mech ->
            ControlMechanismCard(mech)
        }

        Spacer(Modifier.height(100.dp))
    }
}

@Composable
private fun SunConnectionCard(religion: String, connection: String) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        Modifier.fillMaxWidth().clip(shape)
            .background(Color(0xFFFFD700).copy(alpha = 0.04f))
            .border(1.dp, Color(0xFFFFD700).copy(alpha = 0.15f), shape)
            .padding(14.dp)
    ) {
        Text("\u2600\uFE0F $religion", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = Color(0xFFFFD700))
        Spacer(Modifier.height(6.dp))
        Text(connection, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary.copy(alpha = 0.85f), lineHeight = 22.sp)
    }
}

@Composable
private fun ControlMechanismCard(mech: ReligionControlMechanism) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        Modifier.fillMaxWidth().clip(shape)
            .background(Color(0xFFE74C3C).copy(alpha = 0.04f))
            .border(1.dp, Color(0xFFE74C3C).copy(alpha = 0.15f), shape)
            .padding(14.dp)
    ) {
        Text(mech.title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = Color(0xFFE74C3C))
        Spacer(Modifier.height(4.dp))
        Text(mech.mechanism, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary.copy(alpha = 0.8f))
        Spacer(Modifier.height(4.dp))
        Text("\uD83C\uDFAF ${mech.truth}", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
    }
}

@Composable
private fun PatternsContent() {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("PATTERN RECOGNITION", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = ApertureColors.Cyan)
        Text("See the connections they don't want you to see", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
        Spacer(Modifier.height(16.dp))

        Text("ETYMOLOGY REVEALS", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = Color(0xFF3498DB))
        Spacer(Modifier.height(8.dp))
        ReligionDecodedData.etymologyReveals.forEach { reveal ->
            val shape = RoundedCornerShape(14.dp)
            Column(
                Modifier.fillMaxWidth().clip(shape)
                    .background(Color(0xFF3498DB).copy(alpha = 0.04f))
                    .border(1.dp, Color(0xFF3498DB).copy(alpha = 0.15f), shape)
                    .padding(14.dp)
            ) {
                Text(reveal.word, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
                Text("Origin: ${reveal.origin}", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                Spacer(Modifier.height(6.dp))
                Text("\uD83D\uDD13 ${reveal.meaning}", style = ApertureTypography.bodySmall, color = Color(0xFF3498DB))
            }
            Spacer(Modifier.height(8.dp))
        }
        Spacer(Modifier.height(100.dp))
    }
}

@Composable
private fun KingdomWithinContent() {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("THE KINGDOM WITHIN", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = Color(0xFF2ECC71))
        Text(KingdomWithinData.revelation, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary.copy(alpha = 0.85f), lineHeight = 22.sp)
        Spacer(Modifier.height(8.dp))
        Text("THE 33 CONNECTION", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = Color(0xFFFFD700))
        KingdomWithinData.parallels.forEach { p ->
            val shape = RoundedCornerShape(14.dp)
            Column(Modifier.fillMaxWidth().clip(shape).background(Color(0xFFFFD700).copy(alpha = 0.04f)).border(1.dp, Color(0xFFFFD700).copy(alpha = 0.15f), shape).padding(14.dp)) {
                Text(p.first, style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color(0xFFFFD700))
                Spacer(Modifier.height(4.dp))
                Text(p.second, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary.copy(alpha = 0.8f))
            }
        }
        DemonizedCard(KingdomWithinData.luciferDecoded)
        DemonizedCard(KingdomWithinData.satanDecoded)
        Spacer(Modifier.height(100.dp))
    }
}

@Composable
private fun SunWorshipContent() {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("\u2600\uFE0F GLOBAL SUN WORSHIP", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = Color(0xFFFFD700))
        Text("Every civilization worshipped the sun. Then they were told to stop.", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)

        mapOf("\uD83C\uDF0E Americas" to ReligionDecodedData.GlobalSunTraditions.americas, "\uD83C\uDF0D Africa" to ReligionDecodedData.GlobalSunTraditions.africa, "\uD83C\uDF0D Europe" to ReligionDecodedData.GlobalSunTraditions.europe, "\uD83C\uDF0F Asia" to ReligionDecodedData.GlobalSunTraditions.asia).forEach { (region, traditions) ->
            Text(region, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
            traditions.forEach { (name, desc) ->
                SunConnectionCard(name, desc)
            }
            Spacer(Modifier.height(8.dp))
        }
        Spacer(Modifier.height(100.dp))
    }
}
