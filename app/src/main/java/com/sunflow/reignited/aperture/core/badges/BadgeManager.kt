package com.sunflow.reignited.aperture.core.badges

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.sunflow.reignited.aperture.core.badges.entity.ModuleBadgeMapping
import com.sunflow.reignited.aperture.core.badges.entity.SacredBadge
import com.sunflow.reignited.aperture.core.badges.entity.SacredGeometryShape
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

private val Context.badgeStore by preferencesDataStore(name = "sacred_badges")

@Singleton
class BadgeManager @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val key = stringPreferencesKey("earned_badges")
    private val json = Json { ignoreUnknownKeys = true }

    private val _earnedBadges = MutableStateFlow<List<SacredBadge>>(emptyList())
    val earnedBadges: StateFlow<List<SacredBadge>> = _earnedBadges.asStateFlow()

    private val _recentlyEarned = MutableStateFlow<SacredBadge?>(null)
    val recentlyEarned: StateFlow<SacredBadge?> = _recentlyEarned.asStateFlow()

    val totalCount: Int get() = _earnedBadges.value.size

    fun uniqueShapes(): Set<SacredGeometryShape> =
        _earnedBadges.value.map { it.shape }.toSet()

    suspend fun bootstrap() {
        val raw = context.badgeStore.data.map { it[key] }.first()
        if (raw != null) {
            try {
                val stored = json.decodeFromString<List<StoredBadge>>(raw)
                _earnedBadges.value = stored.map { it.toBadge() }
            } catch (_: Exception) { /* fresh start */ }
        }
    }

    suspend fun awardBadge(moduleId: String, moduleTitle: String) {
        // Don't double-award
        if (_earnedBadges.value.any { it.moduleId == moduleId }) return

        val shape = ModuleBadgeMapping.shapeFor(moduleId)
        val badge = SacredBadge(
            id = java.util.UUID.randomUUID().toString(),
            shape = shape,
            moduleId = moduleId,
            moduleTitle = moduleTitle,
        )
        _earnedBadges.value = _earnedBadges.value + badge
        _recentlyEarned.value = badge
        save()
    }

    fun clearRecent() { _recentlyEarned.value = null }

    fun hasBadge(moduleId: String): Boolean =
        _earnedBadges.value.any { it.moduleId == moduleId }

    private suspend fun save() {
        val stored = _earnedBadges.value.map { StoredBadge.from(it) }
        context.badgeStore.edit { it[key] = json.encodeToString(stored) }
    }

    @Serializable
    private data class StoredBadge(
        val id: String,
        val shapeName: String,
        val moduleId: String,
        val moduleTitle: String,
        val earnedDate: Long,
    ) {
        fun toBadge() = SacredBadge(
            id = id,
            shape = SacredGeometryShape.entries.firstOrNull { it.name == shapeName }
                ?: SacredGeometryShape.SEED_OF_LIFE,
            moduleId = moduleId,
            moduleTitle = moduleTitle,
            earnedDate = earnedDate,
        )

        companion object {
            fun from(b: SacredBadge) = StoredBadge(b.id, b.shape.name, b.moduleId, b.moduleTitle, b.earnedDate)
        }
    }
}
