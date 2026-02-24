package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * Bookmark item data — mirrors iOS BookmarkItem.
 */
data class BookmarkItem(
    val id: String,
    val title: String,
    val type: BookmarkType,
    val destinationId: String,
)

enum class BookmarkType(val displayName: String, val icon: String, val color: Color) {
    COURSE("Course", "\uD83C\uDF93", Color(0xFF9B59B6)),
    PRACTICE("Practice", "\uD83E\uDDD8", ApertureColors.Cyan),
    COSMOS("Cosmos", "\uD83C\uDF0C", Color(0xFF3498DB)),
    TIMELINE("Timeline", "\uD83D\uDCDC", Color(0xFFE67E22)),
    ALEXANDRIA("Alexandria", "\uD83D\uDCDA", Color(0xFFFFD700)),
    ENTITY("Entity", "\uD83D\uDD2E", Color(0xFF1ABC9C)),
}

/**
 * LandingSavedSection — mirrors iOS LandingSavedSection.
 * Horizontal scroll of bookmarked items with remove-on-long-press.
 */
@Composable
fun LandingSavedSection(
    bookmarks: List<BookmarkItem>,
    onBookmarkTap: (BookmarkItem) -> Unit,
    onBookmarkRemove: (String) -> Unit,
    onSeeAll: () -> Unit,
) {
    if (bookmarks.isEmpty()) return

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Header
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.Bookmark, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(11.dp))
            Spacer(Modifier.width(6.dp))
            Text("SAVED", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = Color(0xFFFFD700))
            Spacer(Modifier.weight(1f))
            TextButton(onClick = onSeeAll) {
                Text("See All", style = ApertureTypography.labelSmall, color = ApertureColors.Cyan)
                Text(" (${bookmarks.size})", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            }
        }

        // Horizontal scroll
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(horizontal = 2.dp)
        ) {
            items(bookmarks.take(6), key = { it.id }) { bookmark ->
                SavedItemCard(bookmark, onTap = { onBookmarkTap(bookmark) }, onRemove = { onBookmarkRemove(bookmark.id) })
            }
            if (bookmarks.size > 6) {
                item {
                    OverflowCard(remaining = bookmarks.size - 6, onClick = onSeeAll)
                }
            }
        }
    }
}

@Composable
private fun SavedItemCard(
    bookmark: BookmarkItem,
    onTap: () -> Unit,
    onRemove: () -> Unit,
) {
    var showRemove by remember { mutableStateOf(false) }
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = Modifier
            .width(120.dp).height(120.dp)
            .clip(shape)
            .background(Color.White.copy(alpha = 0.04f))
            .border(1.dp, bookmark.type.color.copy(alpha = 0.2f), shape)
            .clickable(onClick = onTap)
            .padding(12.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp))
                    .background(bookmark.type.color.copy(alpha = 0.15f))
            ) {
                Text(bookmark.type.icon, fontSize = 18.sp)
            }
            if (showRemove) {
                IconButton(onClick = onRemove, modifier = Modifier.size(16.dp)) {
                    Icon(Icons.Filled.Close, "Remove", tint = Color.Gray.copy(alpha = 0.7f), modifier = Modifier.size(16.dp))
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(bookmark.title, style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary, maxLines = 2, overflow = TextOverflow.Ellipsis)
        Spacer(Modifier.height(3.dp))
        Text(bookmark.type.displayName, style = ApertureTypography.labelSmall.copy(fontSize = 10.sp), color = bookmark.type.color.copy(alpha = 0.8f))
    }
}

@Composable
private fun OverflowCard(remaining: Int, onClick: () -> Unit) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .width(80.dp).height(120.dp)
            .clip(shape)
            .background(Color.White.copy(alpha = 0.03f))
            .border(1.dp, Color.White.copy(alpha = 0.1f), shape)
            .clickable(onClick = onClick)
            .padding(14.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(44.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.08f))
        ) {
            Text("+$remaining", style = ApertureTypography.labelMedium.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextSecondary)
        }
        Spacer(Modifier.height(8.dp))
        Text("View All", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
    }
}
