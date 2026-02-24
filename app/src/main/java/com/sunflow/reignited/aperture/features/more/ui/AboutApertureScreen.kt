package com.sunflow.reignited.aperture.features.more.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * AboutApertureScreen — mirrors iOS AboutApertureView.
 * App philosophy, mission, and credits.
 */
@Composable
fun AboutApertureScreen(onBack: () -> Unit = {}) {
    CosmicBackground {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextSecondary) }
                Text("About Aperture", style = ApertureTypography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
            }

            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Logo
                Text("\uD83D\uDC41\uFE0F", fontSize = 60.sp)
                Text("APERTURE", style = ApertureTypography.headlineLarge.copy(fontWeight = FontWeight.Black, letterSpacing = 4.sp), color = Color(0xFFFFD700))
                Text("Open Your Eyes", style = ApertureTypography.bodySmall.copy(letterSpacing = 2.sp), color = ApertureColors.TextMuted)

                // Mission
                val shape = RoundedCornerShape(16.dp)
                Column(
                    Modifier.fillMaxWidth().clip(shape)
                        .background(Color(0xFFFFD700).copy(alpha = 0.04f))
                        .border(1.dp, Color(0xFFFFD700).copy(alpha = 0.15f), shape)
                        .padding(20.dp)
                ) {
                    Text("Our Mission", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = Color(0xFFFFD700))
                    Spacer(Modifier.height(10.dp))
                    Text("Aperture exists to reunify fragmented knowledge. Every civilization carried a piece of the truth. Institutions fragmented it — separating science from spirit, history from myth, you from yourself.", style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary, lineHeight = 22.sp)
                    Spacer(Modifier.height(10.dp))
                    Text("We\'re putting the puzzle back together. Not to tell you what to believe — but to show you the patterns they didn\'t want you to see.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary, lineHeight = 22.sp)
                }

                // Principles
                Column(
                    Modifier.fillMaxWidth().clip(shape)
                        .background(Color.White.copy(alpha = 0.03f))
                        .border(1.dp, Color.White.copy(alpha = 0.06f), shape)
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Core Principles", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
                    PrincipleRow("\uD83D\uDD0D", "Question Everything", "Including us")
                    PrincipleRow("\uD83C\uDF10", "All Paths, One Truth", "Comparative, not competitive")
                    PrincipleRow("\uD83D\uDCA1", "Direct Experience", "Gnosis over dogma")
                    PrincipleRow("\uD83D\uDD12", "Your Data, Your Journey", "Privacy is sacred")
                    PrincipleRow("\u2600\uFE0F", "The Sun Never Died", "It was obscured")
                }

                // Credits
                Text("\u2600\uFE0F SunFlow: Reignited", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                Text("Built with awakened intention", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted.copy(alpha = 0.5f))

                Spacer(Modifier.height(100.dp))
            }
        }
    }
}

@Composable
private fun PrincipleRow(emoji: String, title: String, subtitle: String) {
    Row(verticalAlignment = Alignment.Top) {
        Text(emoji, fontSize = 20.sp)
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary)
            Text(subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
        }
    }
}
