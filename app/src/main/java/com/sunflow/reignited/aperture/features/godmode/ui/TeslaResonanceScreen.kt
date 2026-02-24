package com.sunflow.reignited.aperture.features.godmode.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeslaResonanceScreen(onBack: () -> Unit = {}) {
    val gold = Color(0xFFFFD700)
    val weeks = listOf(
        Triple("Week 1-2", "Frequency Foundations", "Understand 3-6-9 as vibrational keys"),
        Triple("Week 3-4", "Resonant Body", "Align your physical vessel to Earth\'s frequency"),
        Triple("Week 5-6", "Electromagnetic Self", "Activate your bioelectric field"),
        Triple("Week 7", "Scalar Waves", "Access zero-point energy through intention"),
        Triple("Week 8", "Aetheric Connection", "Tesla\'s hidden wireless transmission of consciousness"),
        Triple("Week 9", "Integration", "Embody resonant awakening in daily life")
    )
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("Resonant Awakening", style = ApertureTypography.titleMedium, color = gold) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("\u26A1", fontSize = 48.sp)
                Text("Tesla\'s Vibrational Keys", style = ApertureTypography.headlineLarge.copy(fontSize = 26.sp), color = gold)
                Text("Energy, frequency & soul evolution \u00B7 9 weeks", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                Spacer(Modifier.height(20.dp))
                weeks.forEach { (week, title, desc) ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = gold.copy(alpha = 0.06f)), shape = RoundedCornerShape(14.dp)) {
                        Column(Modifier.padding(16.dp)) {
                            Text(week, style = ApertureTypography.labelSmall, color = gold)
                            Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                            Text(desc, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                        }
                    }
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
