package com.sunflow.reignited.aperture.features.cosmos.entity

import androidx.compose.ui.graphics.Color
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import java.util.UUID

// Cosmos segment tabs (Spheres / Traditions / Entities)
enum class CosmosSegment(val label: String, val icon: String) {
    SPHERES("Spheres", "circle.hexagonpath"),
    TRADITIONS("Traditions", "text.book.closed"),
    ENTITIES("Entities", "sparkles"),
}

data class CosmicRealm(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val order: Int,
    val greekName: String? = null,
    val subtitle: String,
    val description: String,
    val color: Color,
    val icon: String = "",
    val emoji: String = "",
    val entities: List<CosmicEntity>,
    val significance: String = "",
)

data class CosmicEntity(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val titles: List<String> = emptyList(),
    val description: String,
    val symbolism: String = "",
    val color: Color = Color.Unspecified,
    val icon: String = "",
    val associatedWith: List<String> = emptyList(),
    val gnosticTeaching: String = "",
    val funFact: String? = null,
    val emoji: String = "\u2728",
    val isRevealed: Boolean = false,
    val isDemonized: Boolean = false,
    val trueNature: String? = null,
)

data class CosmosItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val icon: String,
    val segment: CosmosSegment,
    val color: Long,
)

data class BiblicalLie(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val whatTheyTold: String,
    val whatItActuallyMeans: String,
    val evidence: String,
)

data class DecodedCharacter(val name: String, val officialRole: String, val trueOrigin: String)
data class DecodedSymbol(val name: String, val officialMeaning: String, val trueOrigin: String)
data class DecodedHoliday(val name: String, val officialMeaning: String, val trueOrigin: String)
data class ReligionControlMechanism(val title: String, val mechanism: String, val truth: String)
data class EtymologyReveal(val word: String, val origin: String, val meaning: String)
data class PreDatedSavior(val name: String, val tradition: String, val parallels: List<String>)
data class SunWorshipCulture(val name: String, val sunGod: String, val region: String, val description: String)
