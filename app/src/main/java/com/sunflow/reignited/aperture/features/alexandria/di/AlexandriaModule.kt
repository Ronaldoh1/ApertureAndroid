package com.sunflow.reignited.aperture.features.alexandria.di

import com.sunflow.reignited.aperture.features.alexandria.datasource.AlexandriaDataSource
import com.sunflow.reignited.aperture.features.alexandria.datasource.LocalAlexandriaDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AlexandriaModule {
    @Binds
    @Singleton
    abstract fun bindAlexandriaDataSource(impl: LocalAlexandriaDataSource): AlexandriaDataSource
}
