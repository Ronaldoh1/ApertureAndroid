package com.sunflow.reignited.aperture.features.landing.di

import com.sunflow.reignited.aperture.features.landing.datasource.LandingDataSource
import com.sunflow.reignited.aperture.features.landing.datasource.LocalLandingDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Landing Hilt module — binds LandingDataSource.
 * Swap LocalLandingDataSource → RemoteLandingDataSource
 * when API is ready. UI won't change.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class LandingModule {

    @Binds
    @Singleton
    abstract fun bindLandingDataSource(
        impl: LocalLandingDataSource,
    ): LandingDataSource
}
