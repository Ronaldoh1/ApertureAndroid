package com.sunflow.reignited.aperture.features.chronokeeper.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.chronokeeper.entity.*
import com.sunflow.reignited.aperture.features.chronokeeper.engine.ChronokeeperEngine
import kotlinx.coroutines.launch

/**
 * ChronokeeperChatScreen — mirrors iOS ChronokeeperChatView.swift.
 * Full chat interface with message bubbles, typing indicator, suggested actions,
 * read-aloud bar, and Chronokeeper persona.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChronokeeperChatScreen(modifier: Modifier = Modifier) {
    val engine = remember { ChronokeeperEngine() }
    val messages by engine.messages.collectAsState()
    val chatState by engine.chatState.collectAsState()
    val isReadingAloud by engine.isReadingAloud.collectAsState()
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val gold = Color(0xFFFFD700)

    // Auto-scroll to bottom on new messages
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.size - 1)
    }

    Scaffold(
        containerColor = Color(0xFF07070D),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(28.dp).drawBehind {
                                drawCircle(Brush.radialGradient(listOf(gold.copy(alpha = 0.3f), Color.Transparent)))
                            }
                        ) { Text("\uD83D\uDC09", fontSize = 16.sp) }
                        Spacer(Modifier.width(8.dp))
                        Text("Chronokeeper", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = gold)
                    }
                },
                actions = {
                    IconButton(onClick = { engine.clearConversation() }) {
                        Icon(Icons.Filled.Delete, "Clear", tint = gold.copy(alpha = 0.6f))
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF07070D)),
            )
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            // Messages
            LazyColumn(
                state = listState,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(messages, key = { it.id }) { message ->
                    MessageBubble(message, onActionTap = { action ->
                        when (action.type) {
                            is ActionType.SendMessage -> {
                                coroutineScope.launch { engine.send((action.type as ActionType.SendMessage).text) }
                            }
                            is ActionType.NavigateToTab -> { /* navigate */ }
                            is ActionType.ContinueJourney -> {
                                coroutineScope.launch { engine.send("Where did I leave off?") }
                            }
                            is ActionType.OpenCourse -> { /* open course */ }
                        }
                    })
                }

                // Thinking indicator
                if (chatState == ChronokeeperChatState.THINKING) {
                    item { ThinkingIndicator() }
                }
            }

            // Reading aloud bar
            AnimatedVisibility(isReadingAloud) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().background(gold.copy(alpha = 0.08f))
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Icon(Icons.Filled.VolumeUp, "Speaking", tint = gold, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(10.dp))
                    Text("Reading aloud...", style = ApertureTypography.labelSmall, color = gold)
                    Spacer(Modifier.weight(1f))
                    TextButton(onClick = { engine.stopReading() }) {
                        Text("Stop", color = gold)
                    }
                }
            }

            // Input bar
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().background(Color(0xFF0A0A14))
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("Ask the Chronokeeper...", color = ApertureColors.TextMuted) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = {
                        if (inputText.isNotBlank()) {
                            val text = inputText; inputText = ""
                            coroutineScope.launch { engine.send(text) }
                        }
                    }),
                    modifier = Modifier.weight(1f),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = gold.copy(alpha = 0.4f),
                        unfocusedBorderColor = Color.White.copy(alpha = 0.08f),
                        focusedTextColor = ApertureColors.TextPrimary,
                        cursorColor = gold,
                    ),
                    shape = RoundedCornerShape(24.dp),
                )
                Spacer(Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        if (inputText.isNotBlank()) {
                            val text = inputText; inputText = ""
                            coroutineScope.launch { engine.send(text) }
                        }
                    },
                    modifier = Modifier.size(44.dp).clip(CircleShape)
                        .background(if (inputText.isNotBlank()) gold else gold.copy(alpha = 0.2f))
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, "Send", tint = Color.Black)
                }
            }
        }
    }
}

@Composable
private fun MessageBubble(
    message: ChronokeeperMessage,
    onActionTap: (ChronokeeperAction) -> Unit,
) {
    val isUser = message.role == MessageRole.USER
    val gold = Color(0xFFFFD700)

    Column(
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start,
        modifier = Modifier.fillMaxWidth()
    ) {
        if (!isUser) {
            Text("\uD83D\uDC09 Chronokeeper", style = ApertureTypography.labelSmall.copy(fontSize = 10.sp), color = gold.copy(alpha = 0.6f))
            Spacer(Modifier.height(4.dp))
        }

        val bubbleColor = if (isUser) ApertureColors.Cyan.copy(alpha = 0.12f) else Color.White.copy(alpha = 0.04f)
        val borderColor = if (isUser) ApertureColors.Cyan.copy(alpha = 0.3f) else gold.copy(alpha = 0.15f)
        val shape = RoundedCornerShape(
            topStart = 16.dp, topEnd = 16.dp,
            bottomStart = if (isUser) 16.dp else 4.dp,
            bottomEnd = if (isUser) 4.dp else 16.dp,
        )

        Box(
            Modifier.widthIn(max = 300.dp)
                .clip(shape).background(bubbleColor)
                .border(1.dp, borderColor, shape)
                .padding(14.dp)
        ) {
            Text(message.content, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary, lineHeight = 22.sp)
        }

        // Course card
        message.courseCard?.let { card ->
            Spacer(Modifier.height(8.dp))
            EmbeddedCourseCard(card)
        }

        // Action buttons
        message.actionButtons?.let { actions ->
            Spacer(Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.horizontalScroll(rememberScrollState())
            ) {
                actions.forEach { action ->
                    OutlinedButton(
                        onClick = { onActionTap(action) },
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, gold.copy(alpha = 0.3f)),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                    ) {
                        Text(action.label, style = ApertureTypography.labelSmall, color = gold)
                    }
                }
            }
        }
    }
}

@Composable
private fun EmbeddedCourseCard(card: ChronokeeperCourseCard) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        Modifier.widthIn(max = 280.dp).clip(shape)
            .background(Color(0xFF9B59B6).copy(alpha = 0.08f))
            .border(1.dp, Color(0xFF9B59B6).copy(alpha = 0.3f), shape)
            .padding(14.dp)
    ) {
        Text(card.icon, fontSize = 28.sp)
        Spacer(Modifier.height(8.dp))
        Text(card.title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
        Text(card.subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, maxLines = 2, overflow = TextOverflow.Ellipsis)
        if (card.progress > 0) {
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { card.progress.toFloat() },
                color = Color(0xFF9B59B6),
                trackColor = Color.White.copy(alpha = 0.05f),
                modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp))
            )
        }
    }
}

@Composable
private fun ThinkingIndicator() {
    val infiniteTransition = rememberInfiniteTransition(label = "thinking")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(600), RepeatMode.Reverse),
        label = "thinkingAlpha"
    )
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("\uD83D\uDC09", fontSize = 20.sp)
        Spacer(Modifier.width(8.dp))
        repeat(3) { i ->
            Box(
                Modifier.size(8.dp).clip(CircleShape)
                    .background(Color(0xFFFFD700).copy(alpha = alpha * (0.5f + i * 0.2f)))
            )
            if (i < 2) Spacer(Modifier.width(4.dp))
        }
    }
}
