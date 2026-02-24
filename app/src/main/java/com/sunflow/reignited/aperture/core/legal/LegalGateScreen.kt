package com.sunflow.reignited.aperture.core.legal

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import kotlinx.coroutines.delay

/**
 * Legal gate screen — pixel-matched to iOS LegalGateView.swift.
 * Multi-step flow: Welcome → Age → Terms → Privacy → Disclaimer → Complete
 */
@Composable
fun LegalGateScreen(
    legalGateManager: LegalGateManager,
    onComplete: () -> Unit,
) {
    var currentStep by remember { mutableIntStateOf(0) }
    var ageError by remember { mutableStateOf<String?>(null) }
    // Default to ~25 years ago
    var selectedYear by remember { mutableIntStateOf(2001) }
    var selectedMonth by remember { mutableIntStateOf(1) }
    var selectedDay by remember { mutableIntStateOf(15) }
    var agreedToTerms by remember { mutableStateOf(false) }
    var agreedToPrivacy by remember { mutableStateOf(false) }
    var agreedToDisclaimer by remember { mutableStateOf(false) }

    val gold = ApertureColors.Gold
    val bgTop = Color(0xFF0A0A0A)
    val bgMid = Color(0xFF1A0A15)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(bgTop, bgMid, bgTop))
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Progress indicator (steps 1-4)
            if (currentStep in 1..4) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 40.dp, vertical = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    for (step in 1..4) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(4.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(
                                    if (currentStep >= step) gold else Color.White.copy(alpha = 0.2f)
                                )
                        )
                    }
                }
            }

            // Animated step content
            AnimatedContent(
                targetState = currentStep,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "legalStep",
                modifier = Modifier.weight(1f)
            ) { step ->
                when (step) {
                    0 -> WelcomeStep(onContinue = { currentStep = 1 })
                    1 -> AgeVerificationStep(
                        selectedYear = selectedYear,
                        selectedMonth = selectedMonth,
                        selectedDay = selectedDay,
                        onYearChanged = { selectedYear = it },
                        onMonthChanged = { selectedMonth = it },
                        onDayChanged = { selectedDay = it },
                        ageError = ageError,
                        onVerify = {
                            val cal = java.util.Calendar.getInstance()
                            cal.set(selectedYear, selectedMonth - 1, selectedDay)
                            val valid = legalGateManager.verifyAge(cal.timeInMillis)
                            if (valid) {
                                ageError = null
                                currentStep = 2
                            } else {
                                ageError = "You must be 18 or older to use Aperture."
                            }
                        }
                    )
                    2 -> TermsStep(
                        agreed = agreedToTerms,
                        onToggle = { agreedToTerms = !agreedToTerms },
                        onContinue = {
                            legalGateManager.acceptTerms()
                            currentStep = 3
                        }
                    )
                    3 -> PrivacyStep(
                        agreed = agreedToPrivacy,
                        onToggle = { agreedToPrivacy = !agreedToPrivacy },
                        onContinue = {
                            legalGateManager.acceptPrivacy()
                            currentStep = 4
                        }
                    )
                    4 -> DisclaimerStep(
                        agreed = agreedToDisclaimer,
                        onToggle = { agreedToDisclaimer = !agreedToDisclaimer },
                        onContinue = {
                            legalGateManager.completeConsent()
                            currentStep = 5
                        }
                    )
                    5 -> CompleteStep(onDone = onComplete)
                }
            }
        }
    }
}

// ── Welcome ──────────────────────────────────────────────

@Composable
private fun WelcomeStep(onContinue: () -> Unit) {
    val gold = ApertureColors.Gold

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))

        // Logo glow + eye
        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(160.dp)) {
            Canvas(modifier = Modifier.size(160.dp)) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(gold.copy(alpha = 0.3f), Color.Transparent),
                        center = center,
                        radius = size.minDimension / 2f
                    )
                )
            }
            Icon(
                imageVector = Icons.Filled.RemoveRedEye,
                contentDescription = null,
                tint = gold,
                modifier = Modifier.size(60.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("APERTURE", fontSize = 32.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 6.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("AWAKENING", fontSize = 18.sp, fontWeight = FontWeight.Medium, color = gold, letterSpacing = 4.sp)

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            "Before we begin, we need to verify a few things to ensure this content is appropriate for you.",
            fontSize = 15.sp, color = Color.White.copy(alpha = 0.7f), textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text("This only takes a moment.", fontSize = 14.sp, color = Color.White.copy(alpha = 0.5f))

        Spacer(modifier = Modifier.weight(1f))

        GoldButton(text = "Continue", enabled = true, onClick = onContinue)

        Spacer(modifier = Modifier.height(40.dp))
    }
}

// ── Age Verification ─────────────────────────────────────

@Composable
private fun AgeVerificationStep(
    selectedYear: Int,
    selectedMonth: Int,
    selectedDay: Int,
    onYearChanged: (Int) -> Unit,
    onMonthChanged: (Int) -> Unit,
    onDayChanged: (Int) -> Unit,
    ageError: String?,
    onVerify: () -> Unit,
) {
    val gold = ApertureColors.Gold

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))

        Icon(Icons.Filled.Shield, null, tint = gold, modifier = Modifier.size(50.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text("Age Verification", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            "Aperture contains mature philosophical and spiritual content intended for adults only.",
            fontSize = 15.sp, color = Color.White.copy(alpha = 0.7f), textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("Please enter your date of birth:", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.White.copy(alpha = 0.6f))
        Spacer(modifier = Modifier.height(16.dp))

        // Simple date input as number pickers (MM/DD/YYYY)
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            NumberPicker(label = "Month", value = selectedMonth, range = 1..12, onValueChange = onMonthChanged)
            Text("/", color = Color.White.copy(alpha = 0.5f), fontSize = 20.sp)
            NumberPicker(label = "Day", value = selectedDay, range = 1..31, onValueChange = onDayChanged)
            Text("/", color = Color.White.copy(alpha = 0.5f), fontSize = 20.sp)
            NumberPicker(label = "Year", value = selectedYear, range = 1940..2010, onValueChange = onYearChanged, wide = true)
        }

        if (ageError != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Warning, null, tint = Color.Red, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(ageError, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.Red)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("\u2473", fontSize = 20.sp, color = Color.White.copy(alpha = 0.5f)) // 18 circled
            Spacer(modifier = Modifier.width(8.dp))
            Text("You must be 18 or older to use this app", fontSize = 13.sp, color = Color.White.copy(alpha = 0.5f))
        }

        Spacer(modifier = Modifier.weight(1f))

        GoldButton(text = "Verify Age", enabled = true, onClick = onVerify)
        Spacer(modifier = Modifier.height(40.dp))
    }
}

// ── Terms of Service ─────────────────────────────────────

@Composable
private fun TermsStep(agreed: Boolean, onToggle: () -> Unit, onContinue: () -> Unit) {
    LegalDocumentStep(
        icon = Icons.Filled.Description,
        title = "Terms of Service",
        content = LegalDocuments.TERMS_OF_SERVICE,
        checkboxLabel = "I have read and agree to the Terms of Service",
        agreed = agreed,
        onToggle = onToggle,
        onContinue = onContinue,
    )
}

// ── Privacy Policy ───────────────────────────────────────

@Composable
private fun PrivacyStep(agreed: Boolean, onToggle: () -> Unit, onContinue: () -> Unit) {
    LegalDocumentStep(
        icon = Icons.Filled.Lock,
        title = "Privacy Policy",
        content = LegalDocuments.PRIVACY_POLICY,
        checkboxLabel = "I have read and agree to the Privacy Policy",
        agreed = agreed,
        onToggle = onToggle,
        onContinue = onContinue,
    )
}

// ── Disclaimer ───────────────────────────────────────────

@Composable
private fun DisclaimerStep(agreed: Boolean, onToggle: () -> Unit, onContinue: () -> Unit) {
    val orange = Color(0xFFFFA500)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Icon(Icons.Filled.Warning, null, tint = orange, modifier = Modifier.size(40.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Text("Content Disclaimer", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(orange.copy(alpha = 0.1f))
                .then(
                    Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.Transparent)
                )
        ) {
            Text(
                text = LegalDocuments.CONTENT_DISCLAIMER,
                fontSize = 13.sp,
                color = Color.White.copy(alpha = 0.85f),
                lineHeight = 18.sp,
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        CheckboxRow(
            label = "I understand and accept these notices",
            checked = agreed,
            accentColor = orange,
            onToggle = onToggle,
        )

        Spacer(modifier = Modifier.height(16.dp))

        GoldButton(text = "I Understand, Let Me In", enabled = agreed, onClick = onContinue)

        Spacer(modifier = Modifier.height(20.dp))
    }
}

// ── Complete ─────────────────────────────────────────────

@Composable
private fun CompleteStep(onDone: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2000)
        onDone()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))

        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(160.dp)) {
            Canvas(modifier = Modifier.size(160.dp)) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color.Green.copy(alpha = 0.3f), Color.Transparent)
                    )
                )
            }
            Icon(Icons.Filled.CheckCircle, null, tint = Color.Green, modifier = Modifier.size(70.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("Welcome, Seeker", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Your journey begins now.", fontSize = 17.sp, color = Color.White.copy(alpha = 0.7f))

        Spacer(modifier = Modifier.height(24.dp))

        val checks = listOf("Age verified", "Terms accepted", "Privacy acknowledged")
        checks.forEach { label ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                Icon(Icons.Filled.CheckCircle, null, tint = Color.Green, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(label, fontSize = 14.sp, color = Color.White.copy(alpha = 0.6f))
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Text("Opening your eyes...", fontSize = 15.sp, fontWeight = FontWeight.Medium, color = ApertureColors.Gold)

        Spacer(modifier = Modifier.weight(1f))
    }
}

// ── Shared Components ────────────────────────────────────

@Composable
private fun LegalDocumentStep(
    icon: ImageVector,
    title: String,
    content: String,
    checkboxLabel: String,
    agreed: Boolean,
    onToggle: () -> Unit,
    onContinue: () -> Unit,
) {
    val gold = ApertureColors.Gold

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Icon(icon, null, tint = gold, modifier = Modifier.size(36.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Text(title, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White.copy(alpha = 0.05f))
        ) {
            Text(
                text = content,
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.8f),
                lineHeight = 17.sp,
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        CheckboxRow(
            label = checkboxLabel,
            checked = agreed,
            accentColor = gold,
            onToggle = onToggle,
        )

        Spacer(modifier = Modifier.height(16.dp))

        GoldButton(text = "Continue", enabled = agreed, onClick = onContinue)

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun CheckboxRow(
    label: String,
    checked: Boolean,
    accentColor: Color,
    onToggle: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onToggle
            )
    ) {
        Icon(
            imageVector = if (checked) Icons.Filled.CheckCircle else Icons.Default.CheckCircle,
            contentDescription = null,
            tint = if (checked) accentColor else Color.White.copy(alpha = 0.4f),
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.White)
    }
}

@Composable
private fun GoldButton(text: String, enabled: Boolean, onClick: () -> Unit) {
    val gold = ApertureColors.Gold
    val bg = if (enabled) gold else Color.Gray.copy(alpha = 0.3f)
    val fg = if (enabled) Color.Black else Color.Gray

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .then(
                if (enabled) Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onClick
                ) else Modifier
            )
    ) {
        Text(text, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = fg)
    }
}

@Composable
private fun NumberPicker(
    label: String,
    value: Int,
    range: IntRange,
    onValueChange: (Int) -> Unit,
    wide: Boolean = false,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 11.sp, color = Color.White.copy(alpha = 0.4f))
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White.copy(alpha = 0.08f))
                .padding(horizontal = 8.dp, vertical = 6.dp)
        ) {
            Text(
                text = "−",
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { if (value > range.first) onValueChange(value - 1) }
            )
            Text(
                text = if (wide) value.toString() else value.toString().padStart(2, '0'),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 12.dp),
                textAlign = TextAlign.Center
            )
            Text(
                text = "+",
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { if (value < range.last) onValueChange(value + 1) }
            )
        }
    }
}
