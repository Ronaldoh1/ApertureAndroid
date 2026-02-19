package com.sunflow.reignited.aperture.features.tutorial.usecase

import com.sunflow.reignited.aperture.features.tutorial.contract.LoadTutorialStateUseCase
import com.sunflow.reignited.aperture.features.tutorial.contract.MarkTutorialSeenUseCase
import com.sunflow.reignited.aperture.session.OnboardingManager
import javax.inject.Inject

class LoadTutorialStateUseCaseImpl @Inject constructor(
    private val onboardingManager: OnboardingManager,
) : LoadTutorialStateUseCase {
    override suspend fun invoke(): Boolean = onboardingManager.hasSeenTutorial.value
}

class MarkTutorialSeenUseCaseImpl @Inject constructor(
    private val onboardingManager: OnboardingManager,
) : MarkTutorialSeenUseCase {
    override fun invoke() = onboardingManager.markSeen()
}
