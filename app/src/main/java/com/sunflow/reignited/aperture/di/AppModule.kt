package com.sunflow.reignited.aperture.di

import android.content.Context
import com.sunflow.reignited.aperture.core.auth.AuthService
import com.sunflow.reignited.aperture.core.auth.CurrentUser
import com.sunflow.reignited.aperture.core.auth.CurrentUserImpl
import com.sunflow.reignited.aperture.core.auth.MockAuthService
import com.sunflow.reignited.aperture.core.data.StorageService
import com.sunflow.reignited.aperture.core.data.StorageServiceImpl
import com.sunflow.reignited.aperture.core.legal.LegalGateManager
import com.sunflow.reignited.aperture.session.OnboardingManager
import com.sunflow.reignited.aperture.session.SessionManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * App-level DI — mirrors iOS AppAssembly.
 * MockAuthService now has DataStore persistence (survives app kill).
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideMockAuthService(
        @ApplicationContext context: Context,
    ): MockAuthService = MockAuthService(context)

    @Provides
    @Singleton
    fun provideAuthService(mock: MockAuthService): AuthService = mock

    @Provides
    @Singleton
    fun provideStorageService(
        @ApplicationContext context: Context,
    ): StorageService = StorageServiceImpl(context)

    @Provides
    @Singleton
    fun provideCurrentUser(
        storageService: StorageService,
    ): CurrentUser = CurrentUserImpl(storageService)

    @Provides
    @Singleton
    fun provideSessionManager(
        mockAuthService: MockAuthService,
    ): SessionManager = SessionManager(mockAuthService)

    @Provides
    @Singleton
    fun provideOnboardingManager(
        @ApplicationContext context: Context,
    ): OnboardingManager = OnboardingManager(context)

    @Provides
    @Singleton
    fun provideLegalGateManager(
        @ApplicationContext context: Context,
    ): LegalGateManager = LegalGateManager(context)
}
