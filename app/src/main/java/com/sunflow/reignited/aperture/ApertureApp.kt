package com.sunflow.reignited.aperture

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

/**
 * Application class — mirrors iOS ApertureApp.
 * Initializes Hilt DI and Timber logging.
 *
 * Firebase init removed — currently using MockAuthService.
 * When google-services.json is added, restore:
 *   FirebaseApp.initializeApp(this)
 */
@HiltAndroidApp
class ApertureApp : Application() {

    override fun onCreate() {
        super.onCreate()

        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }

        Timber.i("🟣 ApertureApp: Initialized (mock auth mode)")
    }
}
