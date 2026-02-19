package com.sunflow.reignited.aperture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTheme
import com.sunflow.reignited.aperture.navigation.AppNavGraph
import com.sunflow.reignited.aperture.session.OnboardingManager
import com.sunflow.reignited.aperture.session.SessionManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * Single activity — mirrors iOS WindowGroup / AppRootView.
 * All navigation is handled by Compose Navigation.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var sessionManager: SessionManager
    @Inject lateinit var onboardingManager: OnboardingManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ApertureTheme {
                AppNavGraph(
                    sessionManager = sessionManager,
                    onboardingManager = onboardingManager,
                )
            }
        }
    }
}
