package com.sunflow.reignited.aperture.core.onboarding

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import kotlinx.coroutines.launch
import kotlin.math.cos
import kotlin.math.sin

/**
 * Introduction view — pixel-matched to iOS ApertureIntroductionView.swift.
 * 5-page pager with sacred geometry background, animated icons, page indicators.
 */

private data class IntroPage(
    val icon: ImageVector,
    val title: String,
    val subtitle: String,
    val bodyText: String,
    val accentColor: Color,
)

private val introPages = listOf(
    IntroPage(
        icon = Icons.Filled.RemoveRedEye,
        title = "Welcome to Aperture",
        subtitle = "A Space for Curious Minds",
        bodyText = "Aperture is built for those who ask deeper questions. We believe critical thinking is a skill worth cultivating, and that exploring diverse perspectives makes us wiser.",
        accentColor = ApertureColors.Gold
    ),
    IntroPage(
        icon = Icons.Filled.Book,
        title = "Explore Hidden Knowledge",
        subtitle = "Ancient Wisdom Meets Modern Discovery",
        bodyText = "Access historical texts, philosophical traditions, and perspectives that don\u2019t always make it into mainstream conversation. From Gnostic manuscripts to consciousness research\u2014we curate what\u2019s worth exploring.",
        accentColor = ApertureColors.Cyan
    ),
    IntroPage(
        icon = Icons.Filled.Psychology,
        title = "Think For Yourself",
        subtitle = "Your Mind, Your Conclusions",
        bodyText = "We don\u2019t tell you what to think. We present information, multiple viewpoints, and let you draw your own conclusions. Healthy skepticism\u2014even of us\u2014is encouraged.",
        accentColor = ApertureColors.Violet
    ),
    IntroPage(
        icon = Icons.Filled.AutoAwesome,
        title = "Your Awakening Journey",
        subtitle = "Practical Tools for Growth",
        bodyText = "Beyond information, we offer meditation practices, consciousness exercises, and daily tools to help you develop clarity, presence, and inner peace. Growth happens one insight at a time.",
        accentColor = Color(0xFF4CAF50)
    ),
    IntroPage(
        icon = Icons.Filled.Shield,
        title = "Our Commitment to You",
        subtitle = "Transparency & Respect",
        bodyText = "We present alternative perspectives alongside mainstream views. We cite our sources. We respect your intelligence. This is a judgment-free space for genuine seekers ready to question, explore, and grow.",
        accentColor = ApertureColors.Gold
    ),
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ApertureIntroductionView(
    onComplete: () -> Unit,
) {
    val pagerState = rememberPagerState(pageCount = { introPages.size })
    val coroutineScope = rememberCoroutineScope()
    val currentPage = pagerState.currentPage
    val currentAccent = introPages[currentPage].accentColor

    // Sacred geometry rotation
    val infiniteTransition = rememberInfiniteTransition(label = "introGeo")
    val geoRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(60_000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "geoRotation"
    )

    // Appear animation
    val appeared = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        appeared.animateTo(1f, tween(800))
    }

    val bgDark = Color(0xFF0A0A1A)
    val bgMid = Color(0xFF0D1025)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(bgDark, bgMid, bgDark),
                    start = Offset.Zero,
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
    ) {
        // Sacred geometry background layer
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .alpha(appeared.value)
        ) {
            val cx = size.width / 2f
            val cy = size.height / 2f

            // Outer ring
            drawCircle(
                color = currentAccent.copy(alpha = 0.08f),
                radius = 250f,
                center = Offset(cx, cy),
                style = Stroke(1f)
            )

            // Flower of Life pattern
            val fRadius = 100f
            drawCircle(currentAccent.copy(alpha = 0.06f), fRadius, Offset(cx, cy), style = Stroke(0.5f))
            for (i in 0 until 6) {
                val angle = (i * 60.0 - geoRotation.toDouble() * 0.5) * (Math.PI / 180.0)
                drawCircle(
                    currentAccent.copy(alpha = 0.06f),
                    fRadius,
                    Offset(cx + fRadius * cos(angle).toFloat(), cy + fRadius * sin(angle).toFloat()),
                    style = Stroke(0.5f)
                )
            }

            // Inner sacred circle
            drawCircle(currentAccent.copy(alpha = 0.12f), 100f, Offset(cx, cy), style = Stroke(1f))

            // Center glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        currentAccent.copy(alpha = 0.15f),
                        currentAccent.copy(alpha = 0.05f),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = 250f
                ),
                radius = 250f,
                center = Offset(cx, cy)
            )
        }

        Column(modifier = Modifier.fillMaxSize()) {
            // Skip button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
                    .height(50.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (currentPage < introPages.size - 1) {
                    Text(
                        text = "Skip",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.6f),
                        modifier = Modifier
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(introPages.size - 1)
                                }
                            }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }

            // Page content
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { pageIndex ->
                IntroPageContent(
                    page = introPages[pageIndex],
                    isActive = pageIndex == currentPage
                )
            }

            // Bottom controls
            Column(
                modifier = Modifier.padding(bottom = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Page indicators
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 24.dp)
                ) {
                    introPages.indices.forEach { index ->
                        Box(
                            modifier = Modifier
                                .height(8.dp)
                                .width(if (index == currentPage) 24.dp else 8.dp)
                                .clip(CircleShape)
                                .background(
                                    if (index == currentPage) currentAccent
                                    else Color.White.copy(alpha = 0.3f)
                                )
                        )
                    }
                }

                // Shake feedback tip (last page only)
                AnimatedVisibility(
                    visible = currentPage == introPages.size - 1,
                    enter = fadeIn() + slideInVertically { it },
                    exit = fadeOut()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        Text("\uD83D\uDCF1", fontSize = 11.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            "Shake your phone anytime to send feedback",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(alpha = 0.25f)
                        )
                    }
                }

                // Action button
                val isLastPage = currentPage == introPages.size - 1
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .height(56.dp)
                        .shadow(
                            elevation = 12.dp,
                            shape = RoundedCornerShape(16.dp),
                            ambientColor = currentAccent.copy(alpha = 0.3f)
                        )
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(currentAccent, currentAccent.copy(alpha = 0.8f))
                            )
                        )
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            if (isLastPage) {
                                onComplete()
                            } else {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(currentPage + 1)
                                }
                            }
                        }
                        .alpha(appeared.value)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = if (isLastPage) "Begin Your Journey" else "Continue",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isLastPage) "\u2728" else "\u2192",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun IntroPageContent(
    page: IntroPage,
    isActive: Boolean,
) {
    val iconScale = remember { Animatable(0.5f) }
    val iconAlpha = remember { Animatable(0f) }
    val textAlpha = remember { Animatable(0f) }
    val textOffset = remember { Animatable(30f) }

    LaunchedEffect(isActive) {
        if (isActive) {
            iconScale.snapTo(0.5f)
            iconAlpha.snapTo(0f)
            textAlpha.snapTo(0f)
            textOffset.snapTo(30f)
            launch { iconScale.animateTo(1f, spring(dampingRatio = 0.7f)) }
            launch { iconAlpha.animateTo(1f, tween(600, delayMillis = 100)) }
            launch { textAlpha.animateTo(1f, tween(500, delayMillis = 300)) }
            launch { textOffset.animateTo(0f, tween(500, delayMillis = 300)) }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))

        // Icon with glow
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(120.dp)
                .alpha(iconAlpha.value)
        ) {
            Canvas(modifier = Modifier.size(120.dp).scale(iconScale.value * 1.2f)) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            page.accentColor.copy(alpha = 0.3f),
                            page.accentColor.copy(alpha = 0.1f),
                            Color.Transparent
                        )
                    )
                )
            }
            Canvas(modifier = Modifier.size(100.dp).scale(iconScale.value)) {
                drawCircle(color = page.accentColor.copy(alpha = 0.15f))
                drawCircle(color = page.accentColor.copy(alpha = 0.3f), style = Stroke(1.dp.toPx()))
            }
            Icon(
                imageVector = page.icon,
                contentDescription = null,
                tint = page.accentColor,
                modifier = Modifier.size(40.dp).scale(iconScale.value)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(horizontal = 32.dp)
                .alpha(textAlpha.value)
        ) {
            Text(
                text = page.title,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = page.subtitle,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = page.accentColor,
                letterSpacing = 1.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Canvas(modifier = Modifier.size(60.dp, 2.dp)) {
                drawRect(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color.Transparent,
                            page.accentColor.copy(alpha = 0.5f),
                            Color.Transparent
                        )
                    )
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = page.bodyText,
                fontSize = 15.sp,
                color = Color.White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )
        }

        Spacer(modifier = Modifier.weight(2f))
    }
}
