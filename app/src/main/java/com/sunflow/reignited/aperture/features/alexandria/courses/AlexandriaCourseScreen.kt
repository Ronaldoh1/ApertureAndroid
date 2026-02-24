package com.sunflow.reignited.aperture.features.alexandria.courses

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlexandriaCourseListScreen(onDismiss: () -> Unit) {
    var selectedCourse by remember { mutableStateOf<AlexandriaCourse?>(null) }
    var expandedModuleId by remember { mutableStateOf<String?>(null) }

    selectedCourse?.let { course ->
        ModalBottomSheet(
            onDismissRequest = { selectedCourse = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = ApertureColors.GradientStart,
        ) {
            CourseDetailContent(course, expandedModuleId, { expandedModuleId = if (expandedModuleId == it) null else it })
        }
    }

    CosmicBackground {
        LazyColumn(modifier = androidx.compose.ui.Modifier.padding(horizontal = 16.dp)) {
            item {
                Column(
                    modifier = Modifier.padding(vertical = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("📚", modifier = Modifier.size(48.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Alexandria Courses", style = ApertureTypography.headlineLarge, color = ApertureColors.Gold, textAlign = TextAlign.Center)
                    Text("19 deep-dive courses into hidden knowledge", style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary, textAlign = TextAlign.Center)
                }
            }
            items(AlexandriaCourseRegistry.allCourses, key = { it.id }) { course ->
                CourseCard(course) { selectedCourse = course }
            }
            item { Spacer(modifier = Modifier.height(32.dp)) }
        }
    }
}

@Composable
private fun CourseCard(course: AlexandriaCourse, onClick: () -> Unit) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(shape)
            .background(course.color.copy(alpha = 0.06f))
            .border(1.dp, course.color.copy(alpha = 0.18f), shape)
            .clickable(onClick = onClick)
            .padding(14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(course.icon, modifier = Modifier.size(28.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(course.title, style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary)
                Text(course.subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            }
            if (course.isPremium) {
                Text("PRO", style = ApertureTypography.labelSmall, color = ApertureColors.Gold, modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(ApertureColors.Gold.copy(alpha = 0.12f)).padding(horizontal = 6.dp, vertical = 2.dp))
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text("${course.moduleCount} modules • ${course.lessonCount} lessons • ~${"%.1f".format(course.estimatedHours)}h", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
    }
}

@Composable
private fun CourseDetailContent(course: AlexandriaCourse, expandedId: String?, onToggle: (String) -> Unit) {
    LazyColumn(modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(course.icon, modifier = Modifier.size(40.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(course.title, style = ApertureTypography.headlineMedium, color = ApertureColors.TextPrimary)
                    Text(course.subtitle, style = ApertureTypography.labelMedium, color = ApertureColors.TextMuted)
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            // Guide comment
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(ApertureColors.Cyan.copy(alpha = 0.06f)).border(0.5.dp, ApertureColors.Cyan.copy(alpha = 0.15f), RoundedCornerShape(12.dp)).padding(12.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Text("📜", modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(course.guideComment, style = ApertureTypography.labelMedium, color = ApertureColors.Cyan)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("MODULES", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            Spacer(modifier = Modifier.height(8.dp))
        }
        items(course.modules, key = { it.id }) { module ->
            ModuleCard(module, expandedId == module.id) { onToggle(module.id) }
        }
        item { Spacer(modifier = Modifier.height(40.dp)) }
    }
}

@Composable
private fun ModuleCard(module: ACModule, isExpanded: Boolean, onToggle: () -> Unit) {
    val shape = RoundedCornerShape(12.dp)
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp).clip(shape).background(ApertureColors.TextPrimary.copy(alpha = 0.04f)).border(0.5.dp, ApertureColors.TextPrimary.copy(alpha = 0.08f), shape).clickable(onClick = onToggle).padding(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(module.icon, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Module ${module.number}: ${module.title}", style = ApertureTypography.labelMedium, color = ApertureColors.TextPrimary)
                Text(module.subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            }
            Icon(if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown, null, tint = ApertureColors.TextMuted)
        }
        AnimatedVisibility(isExpanded, enter = expandVertically() + fadeIn(), exit = shrinkVertically() + fadeOut()) {
            Column(modifier = Modifier.padding(top = 10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                module.lessons.forEach { lesson ->
                    Column(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(ApertureColors.Cyan.copy(alpha = 0.04f)).padding(12.dp)) {
                        Text(lesson.title, style = ApertureTypography.labelMedium, color = ApertureColors.Cyan)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(lesson.content, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("💡 KEY INSIGHT", style = ApertureTypography.labelSmall, color = ApertureColors.Gold)
                        Text(lesson.keyInsight, style = ApertureTypography.bodyMedium, color = ApertureColors.Gold.copy(alpha = 0.85f))
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("🔬 PRACTICE", style = ApertureTypography.labelSmall, color = ApertureColors.Violet)
                        Text(lesson.practice, style = ApertureTypography.bodyMedium, color = ApertureColors.Violet.copy(alpha = 0.85f))
                    }
                }
            }
        }
    }
}
