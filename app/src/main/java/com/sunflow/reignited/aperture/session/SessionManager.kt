package com.sunflow.reignited.aperture.session

import com.sunflow.reignited.aperture.core.auth.MockAuthService
import com.sunflow.reignited.aperture.core.logging.AppLogger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Session manager — mirrors iOS SessionStore.
 * Bootstraps from persisted auth state on cold start.
 *
 * Flow: App launch → bootstrap() → check DataStore → emit auth state
 * User kills app → comes back → session restored automatically.
 */
@Singleton
class SessionManager @Inject constructor(
    private val mockAuthService: MockAuthService,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private val _isAuthenticated = MutableStateFlow(false)
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

    private val _isBootstrapping = MutableStateFlow(true)
    val isBootstrapping: StateFlow<Boolean> = _isBootstrapping.asStateFlow()

    init {
        AppLogger.info("SessionManager: Initializing", category = "Session")
        scope.launch {
            // Bootstrap — restore session from DataStore
            mockAuthService.bootstrap()

            // Then observe ongoing auth state changes
            mockAuthService.authState.collectLatest { hasUser ->
                AppLogger.info("SessionManager: Auth state → $hasUser", category = "Session")
                _isAuthenticated.value = hasUser
                _isBootstrapping.value = false
            }
        }
    }
}
