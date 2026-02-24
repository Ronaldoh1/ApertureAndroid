package com.sunflow.reignited.aperture.features.timeline.ui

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
fun DivineFeminineScreen(onBack: () -> Unit = {}) {
    val pink = Color(0xFFFF69B4)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("Divine Feminine Timeline", style = ApertureTypography.titleMedium, color = pink) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("\uD83C\uDF19", fontSize = 48.sp)
                Text("The Suppressed History of\nGoddess Worship", style = ApertureTypography.headlineLarge.copy(fontSize = 22.sp), color = pink, textAlign = TextAlign.Center)
                Spacer(Modifier.height(16.dp))
                listOf(
                    Triple("35,000 BCE", "Venus of Willendorf", "Earliest known goddess figures"),
                    Triple("6,500 BCE", "\u00C7atalh\u00F6y\u00FCk", "Goddess-centered civilization thrived"),
                    Triple("3,000 BCE", "Inanna / Ishtar", "Queen of Heaven worshipped across Mesopotamia"),
                    Triple("2,000 BCE", "Isis Cult", "Mother goddess tradition spans Egypt to Rome"),
                    Triple("500 BCE", "Sophia / Wisdom", "Gnostic divine feminine principle"),
                    Triple("325 CE", "Council of Nicaea", "Systematic erasure of feminine divinity begins"),
                    Triple("1,200 CE", "Cathars Destroyed", "Last European goddess tradition crushed"),
                    Triple("1,500 CE", "Witch Trials", "9 million healers and wise women murdered"),
                    Triple("1,950 CE", "Nag Hammadi", "Lost texts reveal suppressed feminine wisdom"),
                    Triple("NOW", "Reawakening", "The divine feminine returns to balance")
                ).forEach { (date, title, desc) ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = pink.copy(alpha = 0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp)) {
                            Text(date, style = ApertureTypography.labelSmall.copy(fontSize = 10.sp), color = pink, modifier = Modifier.width(70.dp))
                            Column {
                                Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                Text(desc, style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
