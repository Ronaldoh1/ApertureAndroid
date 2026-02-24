package com.sunflow.reignited.aperture.features.tutorial.viewmodel

import androidx.lifecycle.ViewModel
import com.sunflow.reignited.aperture.features.tutorial.contract.TutorialRoute
import com.sunflow.reignited.aperture.features.tutorial.contract.TutorialRouterType
import com.sunflow.reignited.aperture.features.tutorial.presenter.TutorialPresenter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Tutorial ViewModel (PresenterBox equivalent).
 * Lifecycle-aware wrapper that provides scope and router to Presenter.
 */
@HiltViewModel
class TutorialViewModel @Inject constructor(
    val presenter: TutorialPresenter,
) : ViewModel() {

    /** Expose presenter state directly — thin wrapper. */
    val uiState = presenter.uiState

    private val _routes = MutableSharedFlow<TutorialRoute>(extraBufferCapacity = 1)
    val routes: SharedFlow<TutorialRoute> = _routes.asSharedFlow()

    init {
        presenter.scope = viewModelScope
        presenter.router = object : TutorialRouterType {
            override fun navigate(to: TutorialRoute) {
                viewModelScope.launch { _routes.emit(to) }
            }
        }
    }

    fun onViewDidLoad() = presenter.onViewDidLoad()
    fun onSwipe(toIndex: Int) = presenter.onSwipe(toIndex)
    fun onTapNext() = presenter.onTapNext()
    fun onTapSkip() = presenter.onTapSkip()
    fun onTapFinish() = presenter.onTapFinish()
}
