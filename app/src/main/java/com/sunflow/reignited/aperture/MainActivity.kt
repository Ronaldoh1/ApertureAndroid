package com.sunflow.reignited.aperture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTheme
import com.sunflow.reignited.aperture.core.legal.LegalGateManager
import com.sunflow.reignited.aperture.navigation.AppNavGraph
import com.sunflow.reignited.aperture.navigation.TabNavigator
import com.sunflow.reignited.aperture.session.OnboardingManager
import com.sunflow.reignited.aperture.session.SessionManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var sessionManager: SessionManager
    @Inject lateinit var onboardingManager: OnboardingManager
    @Inject lateinit var tabNavigator: TabNavigator
    @Inject lateinit var legalGateManager: LegalGateManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ApertureTheme {
                AppNavGraph(
                    sessionManager = sessionManager,
                    onboardingManager = onboardingManager,
                    tabNavigator = tabNavigator,
                    legalGateManager = legalGateManager,
                )
            }
        }
    }
}
