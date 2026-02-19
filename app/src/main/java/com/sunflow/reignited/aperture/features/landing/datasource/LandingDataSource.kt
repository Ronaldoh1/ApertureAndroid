package com.sunflow.reignited.aperture.features.landing.datasource

import com.sunflow.reignited.aperture.features.landing.entity.LandingCard
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Landing data source — provides configurable card content.
 *
 * Currently uses local defaults matching iOS. When API is ready,
 * swap to remote fetch + local cache fallback. The ViewModel and
 * UI don't need to change — only this data source.
 */
interface LandingDataSource {
    suspend fun getCards(): List<LandingCard>
    suspend fun getHeaderTitle(): String
    suspend fun getHeaderSubtitle(): String
}

@Singleton
class LocalLandingDataSource @Inject constructor() : LandingDataSource {

    override suspend fun getCards(): List<LandingCard> = listOf(
        LandingCard(
            id = "explore",
            icon = "sparkles",
            title = "Explore",
            description = "Discover new dimensions of awareness",
            route = "cosmos",
            sortOrder = 0,
        ),
        LandingCard(
            id = "connect",
            icon = "waveform",
            title = "Connect",
            description = "Align with universal frequencies",
            route = "timeline",
            sortOrder = 1,
        ),
        LandingCard(
            id = "transcend",
            icon = "infinity",
            title = "Transcend",
            description = "Expand beyond the illusion",
            route = "alexandria",
            sortOrder = 2,
        ),
    )

    override suspend fun getHeaderTitle(): String = "Welcome to Aperture"
    override suspend fun getHeaderSubtitle(): String = "Your consciousness journey begins"
}
