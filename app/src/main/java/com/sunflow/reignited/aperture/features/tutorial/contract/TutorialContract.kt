package com.sunflow.reignited.aperture.features.tutorial.contract

import com.sunflow.reignited.aperture.features.tutorial.entity.TutorialPage

// ── Routes ──────────────────────────────────────────────────
sealed class TutorialRoute {
    data object AuthStartSignUp : TutorialRoute()
    data object AuthStartSignIn : TutorialRoute()
    data object Landing : TutorialRoute()
}

// ── UI State ────────────────────────────────────────────────
data class TutorialUiState(
    val pages: List<TutorialPage> = emptyList(),
    val currentIndex: Int = 0,
    val isLast: Boolean = false,
    val primaryButtonTitle: String = "Next",
    val secondaryButtonTitle: String = "Skip",
)

// ── Presenter contract ──────────────────────────────────────
interface TutorialPresenterType {
    val uiState: kotlinx.coroutines.flow.StateFlow<TutorialUiState>
    val routes: kotlinx.coroutines.flow.SharedFlow<TutorialRoute>

    fun onViewDidLoad()
    fun onSwipe(toIndex: Int)
    fun onTapNext()
    fun onTapSkip()
    fun onTapFinish()
}

// ── Router contract ─────────────────────────────────────────
interface TutorialRouterType {
    fun navigate(to: TutorialRoute)
}

// ── UseCase contracts ───────────────────────────────────────
interface LoadTutorialStateUseCase {
    suspend operator fun invoke(): Boolean
}

interface MarkTutorialSeenUseCase {
    operator fun invoke()
}
