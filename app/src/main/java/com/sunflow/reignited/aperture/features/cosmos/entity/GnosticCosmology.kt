package com.sunflow.reignited.aperture.features.cosmos.entity

/**
 * Bridge object — CosmosScreen references GnosticCosmology.
 * Delegates to CosmosRealmData.
 */
object GnosticCosmology {
    val realmsTopToBottom: List<CosmicRealm>
        get() = CosmosRealmData.realms.sortedByDescending { it.order }

    val demonizedOnes: List<CosmicEntity>
        get() = CosmosRealmData.demonizedOnes
}
