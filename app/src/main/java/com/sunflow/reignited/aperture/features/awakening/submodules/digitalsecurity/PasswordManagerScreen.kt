package com.sunflow.reignited.aperture.features.awakening.submodules.digitalsecurity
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasswordManagerScreen(onBack: () -> Unit = {}) {
    val accent = Color(0xFF00BFA5)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("Password Security", color = accent) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(20.dp)) {
                Text("\uD83D\uDD10", fontSize = 48.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
                Text("Password Hygiene", style = ApertureTypography.headlineMedium, color = accent, modifier = Modifier.align(Alignment.CenterHorizontally))
                Spacer(Modifier.height(16.dp))
                listOf("Use a password manager (Bitwarden recommended)", "Generate 20+ character random passwords", "Enable 2FA everywhere (use an app, not SMS)", "Never reuse passwords across sites", "Change passwords for critical accounts quarterly").forEachIndexed { i, tip ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp), colors = CardDefaults.cardColors(containerColor = accent.copy(0.06f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp)) {
                            Text("${i+1}", style = ApertureTypography.titleSmall, color = accent, modifier = Modifier.width(24.dp))
                            Text(tip, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary)
                        }
                    }
                }
            }
        }
    }
}
