package com.sunflow.reignited.aperture.features.landing.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sunflow.reignited.aperture.features.landing.ui.BookmarkItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LandingUiState(
    val isGodModeUnlocked: Boolean = false,
    val godModeTapCount: Int = 0,
    val monadLevel: Int = 1,
    val monadLevelName: String = "Initiate",
    val bookmarks: List<BookmarkItem> = emptyList(),
    val isLoading: Boolean = false,
)

/**
 * LandingViewModel — mirrors iOS LandingPresenter + LandingPresenterBox.
 */
@HiltViewModel
class LandingViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(LandingUiState())
    val uiState: StateFlow<LandingUiState> = _uiState.asStateFlow()

    fun onViewDidLoad() {
        // Load bookmarks, check godmode status, etc.
    }

    fun onSecretTap() {
        _uiState.update { state ->
            val newCount = state.godModeTapCount + 1
            if (newCount >= 3) {
                state.copy(isGodModeUnlocked = true, godModeTapCount = 3)
            } else {
                state.copy(godModeTapCount = newCount)
            }
        }
        // Reset tap count after timeout
        viewModelScope.launch {
            kotlinx.coroutines.delay(2000)
            if (_uiState.value.godModeTapCount < 3) {
                _uiState.update { it.copy(godModeTapCount = 0) }
            }
        }
    }

    fun onBookmarkTap(bookmark: BookmarkItem) {
        // Navigate to bookmarked item
    }

    fun onBookmarkRemove(id: String) {
        _uiState.update { state ->
            state.copy(bookmarks = state.bookmarks.filter { it.id != id })
        }
    }
}
