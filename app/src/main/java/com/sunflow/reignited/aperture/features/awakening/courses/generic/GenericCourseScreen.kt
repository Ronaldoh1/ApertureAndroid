package com.sunflow.reignited.aperture.features.awakening.courses.generic

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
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
fun GenericCourseScreen(course: GenericCourseData, onBack: () -> Unit) {
    var sel by remember { mutableIntStateOf(-1) }
    var showQuiz by remember { mutableStateOf(false) }

    if (showQuiz && course.quiz.isNotEmpty()) { CourseQuizScreen(course, onDismiss = { showQuiz = false }); return }

    if (sel in course.lessons.indices) {
        val l = course.lessons[sel]
        CosmicBackground {
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
                Spacer(Modifier.height(48.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { sel = -1 }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) }
                    Text("Lesson ${sel + 1} of ${course.lessons.size}", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                }
                Spacer(Modifier.height(8.dp))
                Text(l.title, style = ApertureTypography.headlineMedium.copy(fontSize = 24.sp), color = course.accentColor)
                Text(l.subtitle, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)
                Spacer(Modifier.height(16.dp))
                Text(l.content, style = ApertureTypography.bodyMedium.copy(fontSize = 15.sp, lineHeight = 24.sp), color = Color.White)
                Spacer(Modifier.height(24.dp))
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(course.accentColor.copy(alpha = .10f)).border(1.dp, course.accentColor.copy(alpha = .2f), RoundedCornerShape(12.dp)).padding(16.dp)) {
                    Text("Key Takeaway", style = ApertureTypography.labelMedium, color = course.accentColor)
                    Spacer(Modifier.height(4.dp))
                    Text(l.keyTakeaway, style = ApertureTypography.bodyMedium, color = Color.White)
                }
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (sel > 0) OutlinedButton(onClick = { sel-- }, Modifier.weight(1f)) { Text("Previous") }
                    if (sel < course.lessons.size - 1) Button(onClick = { sel++ }, Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = course.accentColor)) { Text("Next") }
                    else if (course.quiz.isNotEmpty()) Button(onClick = { showQuiz = true }, Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = ApertureColors.Gold)) { Text("Take Quiz", color = Color.Black) }
                }
                Spacer(Modifier.height(32.dp))
            }
        }
        return
    }

    CosmicBackground {
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                Spacer(Modifier.height(48.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) }
                    Text(course.icon, fontSize = 36.sp)
                    Spacer(Modifier.width(12.dp))
                    Column { Text(course.title, style = ApertureTypography.headlineMedium.copy(fontSize = 24.sp), color = course.accentColor); Text(course.subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary) }
                }
                Spacer(Modifier.height(4.dp))
                Text("${course.lessons.size} lessons", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            }
            itemsIndexed(course.lessons) { i, lesson ->
                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(course.accentColor.copy(alpha = .06f)).border(.5.dp, course.accentColor.copy(alpha = .15f), RoundedCornerShape(12.dp)).clickable { sel = i }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(36.dp).clip(CircleShape).background(course.accentColor.copy(alpha = .15f)), contentAlignment = Alignment.Center) { Text("${i + 1}", style = ApertureTypography.labelMedium, color = course.accentColor) }
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) { Text(lesson.title, style = ApertureTypography.titleMedium.copy(fontSize = 15.sp), color = Color.White); Text(lesson.subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary) }
                    Icon(Icons.Filled.ChevronRight, null, tint = ApertureColors.TextMuted)
                }
            }
            if (course.quiz.isNotEmpty()) { item { Spacer(Modifier.height(8.dp)); Button(onClick = { showQuiz = true }, Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = ApertureColors.Gold)) { Text("Take Quiz (${course.quiz.size} questions)", color = Color.Black) } } }
            item { Spacer(Modifier.height(32.dp)) }
        }
    }
}

@Composable
private fun CourseQuizScreen(course: GenericCourseData, onDismiss: () -> Unit) {
    var idx by remember { mutableIntStateOf(0) }
    var pick by remember { mutableIntStateOf(-1) }
    var answered by remember { mutableStateOf(false) }
    var correct by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }
    val q = course.quiz

    CosmicBackground {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
            Spacer(Modifier.height(48.dp))
            Row(verticalAlignment = Alignment.CenterVertically) { IconButton(onClick = onDismiss) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) }; Text("${course.title} Quiz", style = ApertureTypography.titleMedium, color = course.accentColor) }
            Spacer(Modifier.height(16.dp))

            if (done) {
                val pct = if (q.isNotEmpty()) (correct * 100 / q.size) else 0
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text(if (pct >= 70) "\uD83C\uDF89" else "\uD83D\uDCDA", fontSize = 60.sp)
                    Spacer(Modifier.height(12.dp))
                    Text(if (pct >= 70) "Passed!" else "Keep Learning", style = ApertureTypography.headlineMedium.copy(fontSize = 28.sp), color = if (pct >= 70) ApertureColors.Gold else ApertureColors.Orange)
                    Text("$correct / ${q.size} correct ($pct%)", style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)
                    Spacer(Modifier.height(24.dp))
                    Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = course.accentColor)) { Text("Done") }
                }
            } else if (idx in q.indices) {
                val question = q[idx]
                Text("Question ${idx + 1} of ${q.size}", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                Spacer(Modifier.height(8.dp))
                Text(question.question, style = ApertureTypography.titleMedium, color = Color.White)
                Spacer(Modifier.height(16.dp))
                question.options.forEachIndexed { i, opt ->
                    val isRight = i == question.correctIndex
                    val bg = when { !answered -> if (pick == i) course.accentColor.copy(alpha = .15f) else Color.Transparent; isRight -> Color(0xFF00C853).copy(alpha = .15f); pick == i -> ApertureColors.Red.copy(alpha = .15f); else -> Color.Transparent }
                    val bc = when { !answered -> if (pick == i) course.accentColor.copy(alpha = .4f) else ApertureColors.TextMuted.copy(alpha = .2f); isRight -> Color(0xFF00C853).copy(alpha = .5f); pick == i -> ApertureColors.Red.copy(alpha = .5f); else -> ApertureColors.TextMuted.copy(alpha = .1f) }
                    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp).clip(RoundedCornerShape(10.dp)).background(bg).border(1.dp, bc, RoundedCornerShape(10.dp)).clickable(enabled = !answered) { pick = i }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(opt, style = ApertureTypography.bodyMedium, color = Color.White, modifier = Modifier.weight(1f))
                        if (answered && isRight) Text("\u2713", color = Color(0xFF00C853), fontSize = 18.sp)
                        if (answered && pick == i && !isRight) Text("\u2717", color = ApertureColors.Red, fontSize = 18.sp)
                    }
                }
                if (answered) { Spacer(Modifier.height(12.dp)); Text(question.explanation, style = ApertureTypography.bodyMedium.copy(fontSize = 14.sp), color = ApertureColors.TextSecondary) }
                Spacer(Modifier.height(20.dp))
                if (!answered) Button(onClick = { if (pick >= 0) { answered = true; if (pick == question.correctIndex) correct++ } }, enabled = pick >= 0, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = course.accentColor)) { Text("Submit") }
                else Button(onClick = { if (idx < q.size - 1) { idx++; pick = -1; answered = false } else done = true }, Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = course.accentColor)) { Text(if (idx < q.size - 1) "Next" else "See Results") }
            }
            Spacer(Modifier.height(32.dp))
        }
    }
}
