package com.sunflow.reignited.aperture.features.cosmos.contract

import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicEntity
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicRealm
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmosItem
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmosSegment

data class CosmosUiState(
    val selectedSegment: CosmosSegment = CosmosSegment.SPHERES,
    val realms: List<CosmicRealm> = emptyList(),
    val traditions: List<CosmosItem> = emptyList(),
    val standaloneEntities: List<CosmosItem> = emptyList(),
    val expandedRealmId: String? = null,
    val selectedEntity: CosmicEntity? = null,
    val selectedEntityRealm: CosmicRealm? = null,
    val currentRealmIndex: Int = 0,
    val isLoading: Boolean = false,
)

sealed interface CosmosEvent {
    data object ViewDidLoad : CosmosEvent
    data class SegmentChanged(val segment: CosmosSegment) : CosmosEvent
    data class RealmTapped(val realm: CosmicRealm) : CosmosEvent
    data class EntityTapped(val entity: CosmicEntity, val realm: CosmicRealm?) : CosmosEvent
    data object DismissEntityDetail : CosmosEvent
    data class ScrolledToRealm(val index: Int) : CosmosEvent
    data class MinimapRealmTapped(val realmId: String) : CosmosEvent
}
