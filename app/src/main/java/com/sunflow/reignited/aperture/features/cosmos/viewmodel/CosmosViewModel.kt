package com.sunflow.reignited.aperture.features.cosmos.viewmodel

import androidx.lifecycle.ViewModel
import com.sunflow.reignited.aperture.core.logging.AppLogger
import com.sunflow.reignited.aperture.features.cosmos.contract.CosmosEvent
import com.sunflow.reignited.aperture.features.cosmos.contract.CosmosUiState
import com.sunflow.reignited.aperture.features.cosmos.datasource.CosmosDataSource
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicEntity
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicRealm
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmosSegment
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CosmosViewModel @Inject constructor(
    private val dataSource: CosmosDataSource,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CosmosUiState())
    val uiState: StateFlow<CosmosUiState> = _uiState.asStateFlow()

    /** Realm ID to scroll to — consumed by the UI's ScrollViewReader. */
    private val _scrollToRealm = MutableSharedFlow<String>(extraBufferCapacity = 1)
    val scrollToRealm: SharedFlow<String> = _scrollToRealm.asSharedFlow()

    fun onEvent(event: CosmosEvent) {
        when (event) {
            is CosmosEvent.ViewDidLoad -> loadContent()
            is CosmosEvent.SegmentChanged -> onSegmentChanged(event.segment)
            is CosmosEvent.RealmTapped -> onRealmTapped(event.realm)
            is CosmosEvent.EntityTapped -> onEntityTapped(event.entity, event.realm)
            is CosmosEvent.DismissEntityDetail -> _uiState.update { it.copy(selectedEntity = null, selectedEntityRealm = null) }
            is CosmosEvent.ScrolledToRealm -> _uiState.update { it.copy(currentRealmIndex = event.index) }
            is CosmosEvent.MinimapRealmTapped -> onMinimapTapped(event.realmId)
        }
    }

    private fun loadContent() {
        val realms = dataSource.getRealms().sortedByDescending { it.order } // Monad at top
        val traditions = dataSource.getTraditions()
        val entities = dataSource.getStandaloneEntities()
        _uiState.update {
            it.copy(realms = realms, traditions = traditions, standaloneEntities = entities)
        }
        AppLogger.info("Cosmos: Loaded ${realms.size} realms, ${traditions.size} traditions, ${entities.size} entities", category = "Cosmos")
    }

    private fun onSegmentChanged(segment: CosmosSegment) {
        _uiState.update { it.copy(selectedSegment = segment, expandedRealmId = null) }
    }

    private fun onRealmTapped(realm: CosmicRealm) {
        _uiState.update {
            it.copy(expandedRealmId = if (it.expandedRealmId == realm.id) null else realm.id)
        }
    }

    private fun onEntityTapped(entity: CosmicEntity, realm: CosmicRealm?) {
        _uiState.update { it.copy(selectedEntity = entity, selectedEntityRealm = realm) }
    }

    private fun onMinimapTapped(realmId: String) {
        _scrollToRealm.tryEmit(realmId)
    }
}
