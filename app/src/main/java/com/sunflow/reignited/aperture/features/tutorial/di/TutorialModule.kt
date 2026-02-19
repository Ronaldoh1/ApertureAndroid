package com.sunflow.reignited.aperture.features.tutorial.di

import com.sunflow.reignited.aperture.features.tutorial.contract.LoadTutorialStateUseCase
import com.sunflow.reignited.aperture.features.tutorial.contract.MarkTutorialSeenUseCase
import com.sunflow.reignited.aperture.features.tutorial.usecase.LoadTutorialStateUseCaseImpl
import com.sunflow.reignited.aperture.features.tutorial.usecase.MarkTutorialSeenUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class TutorialModule {

    @Binds
    abstract fun bindLoadTutorialState(
        impl: LoadTutorialStateUseCaseImpl
    ): LoadTutorialStateUseCase

    @Binds
    abstract fun bindMarkTutorialSeen(
        impl: MarkTutorialSeenUseCaseImpl
    ): MarkTutorialSeenUseCase
}
