package com.sunflow.reignited.aperture.features.tutorial.presenter

import com.sunflow.reignited.aperture.core.logging.AppLogger
import com.sunflow.reignited.aperture.features.tutorial.contract.*
import com.sunflow.reignited.aperture.features.tutorial.entity.DefaultTutorialPages
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Tutorial presenter — mirrors iOS TutorialPresenter.
 * NOT lifecycle-aware; receives scope from ViewModel.
 */
class TutorialPresenter @Inject constructor(
    private val loadStateUseCase: LoadTutorialStateUseCase,
    private val markSeenUseCase: MarkTutorialSeenUseCase,
) : TutorialPresenterType {

    var scope: CoroutineScope? = null
    var router: TutorialRouterType? = null

    private val pages = DefaultTutorialPages

    private val _uiState = MutableStateFlow(TutorialUiState())
    override val uiState: StateFlow<TutorialUiState> = _uiState.asStateFlow()

    private val _routes = MutableSharedFlow<TutorialRoute>(extraBufferCapacity = 1)
    override val routes: SharedFlow<TutorialRoute> = _routes.asSharedFlow()

    override fun onViewDidLoad() {
        scope?.launch {
            val hasSeen = loadStateUseCase()
            if (hasSeen) {
                router?.navigate(TutorialRoute.AuthStartSignIn)
                return@launch
            }
            publish()
        }
    }

    override fun onSwipe(toIndex: Int) {
        val clamped = toIndex.coerceIn(0, pages.lastIndex)
        publish(clamped)
    }

    override fun onTapNext() {
        val next = (_uiState.value.currentIndex + 1).coerceAtMost(pages.lastIndex)
        publish(next)
    }

    override fun onTapSkip() {
        markSeenUseCase()
        router?.navigate(TutorialRoute.AuthStartSignUp)
    }

    override fun onTapFinish() {
        markSeenUseCase()
        router?.navigate(TutorialRoute.AuthStartSignUp)
    }

    private fun publish(index: Int = 0) {
        val isLast = index == pages.lastIndex
        _uiState.update {
            TutorialUiState(
                pages = pages,
                currentIndex = index,
                isLast = isLast,
                primaryButtonTitle = if (isLast) "Continue" else "Next",
                secondaryButtonTitle = "Skip"
            )
        }
    }
}
