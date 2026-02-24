package com.sunflow.reignited.aperture.features.awakening.courses.generic

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@Composable
fun CourseHubScreen(onBack: () -> Unit) {
    var active by remember { mutableStateOf<String?>(null) }
    active?.let { id -> CourseRouter.getCourse(id)?.let { GenericCourseScreen(it, onBack = { active = null }); return } }

    CosmicBackground {
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                Spacer(Modifier.height(48.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) }
                    Column { Text("Course Hub", style = ApertureTypography.headlineMedium.copy(fontSize = 28.sp), color = ApertureColors.Gold); Text("${CourseRouter.allCourseIds.size} playable courses", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted) }
                }
            }
            items(CourseRouter.allCourseIds) { id ->
                val c = CourseRouter.getCourse(id) ?: return@items
                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(c.accentColor.copy(alpha = .06f)).border(.5.dp, c.accentColor.copy(alpha = .15f), RoundedCornerShape(14.dp)).clickable { active = id }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(44.dp).clip(CircleShape).background(c.accentColor.copy(alpha = .15f)), contentAlignment = Alignment.Center) { Text(c.icon, fontSize = 22.sp) }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) { Text(c.title, style = ApertureTypography.titleMedium.copy(fontSize = 15.sp), color = c.accentColor); Text("${c.lessons.size} lessons \u2022 ${c.quiz.size} quiz", style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary) }
                    Icon(Icons.Filled.PlayArrow, null, tint = c.accentColor)
                }
            }
            item { Spacer(Modifier.height(32.dp)) }
        }
    }
}
