package com.sunflow.reignited.aperture.features.cosmos.di

import com.sunflow.reignited.aperture.features.cosmos.datasource.CosmosDataSource
import com.sunflow.reignited.aperture.features.cosmos.datasource.LocalCosmosDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CosmosModule {
    @Binds
    @Singleton
    abstract fun bindCosmosDataSource(impl: LocalCosmosDataSource): CosmosDataSource
}
