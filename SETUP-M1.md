# Aperture Android — Milestone 1 Setup Guide

## 1. Add Dependencies to `build.gradle.kts` (app module)

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.serialization")
    id("com.google.dagger.hilt.android")
    id("com.google.gms.google-services")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.sunflow.reignited.aperture"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.sunflow.reignited.aperture"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    // Compose BOM
    val composeBom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.activity:activity-compose:1.9.3")
    debugImplementation("androidx.compose.ui:ui-tooling")

    // Navigation
    implementation("androidx.navigation:navigation-compose:2.8.5")
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")

    // Hilt (DI)
    implementation("com.google.dagger:hilt-android:2.53.1")
    ksp("com.google.dagger:hilt-compiler:2.53.1")

    // Firebase
    implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
    implementation("com.google.firebase:firebase-auth-ktx")
    implementation("com.google.firebase:firebase-analytics-ktx")

    // DataStore
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    // Kotlinx Serialization
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.9.0")

    // Logging
    implementation("com.jakewharton.timber:timber:5.0.1")

    // Image Loading
    implementation("io.coil-kt:coil-compose:2.7.0")

    // Testing
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.9.0")
    testImplementation("io.mockk:mockk:1.13.13")
    androidTestImplementation(composeBom)
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
}
```

## 2. Add to `build.gradle.kts` (project root)

```kotlin
plugins {
    id("com.android.application") version "8.7.3" apply false
    id("org.jetbrains.kotlin.android") version "1.9.24" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "1.9.24" apply false
    id("com.google.dagger.hilt.android") version "2.53.1" apply false
    id("com.google.gms.google-services") version "4.4.2" apply false
    id("com.google.devtools.ksp") version "1.9.24-1.0.20" apply false
}
```

## 3. Font Setup (Inter)

Download Inter font from https://fonts.google.com/specimen/Inter

Place these files in `app/src/main/res/font/`:
- `inter_regular.ttf`
- `inter_medium.ttf`
- `inter_semibold.ttf`
- `inter_bold.ttf`

## 4. Firebase Setup

1. Add your `google-services.json` to `app/`
2. Ensure Firebase Auth is enabled in Firebase Console

## 5. File Placement

Copy the contents of `com/sunflow/reignited/aperture/` into:
```
app/src/main/kotlin/com/sunflow/reignited/aperture/
```

Your final structure should match:
```
app/src/main/kotlin/com/sunflow/reignited/aperture/
├── ApertureApp.kt
├── MainActivity.kt
├── navigation/
│   ├── AppRoute.kt
│   └── AppNavGraph.kt
├── session/
│   ├── SessionManager.kt
│   └── OnboardingManager.kt
├── core/
│   ├── designsystem/
│   │   ├── theme/ (5 files)
│   │   ├── components/ (7 files)
│   │   └── geometry/ (3 files)
│   ├── error/ (2 files)
│   ├── auth/ (2 files)
│   ├── data/ (1 file)
│   ├── entity/ (1 file)
│   └── logging/ (1 file)
├── features/
│   ├── tutorial/
│   │   ├── contract/ entity/ usecase/ presenter/ viewmodel/ ui/ di/
│   └── auth/
│       ├── contract/ entity/ usecase/ presenter/ viewmodel/ ui/ di/
└── di/
    └── AppModule.kt
```

## 6. AndroidManifest.xml

Ensure your manifest has:
```xml
<application
    android:name=".ApertureApp"
    ...>
    <activity
        android:name=".MainActivity"
        android:exported="true"
        android:theme="@style/Theme.Aperture">
        <intent-filter>
            <action android:name="android.intent.action.MAIN" />
            <category android:name="android.intent.category.LAUNCHER" />
        </intent-filter>
    </activity>
</application>
```

## 7. Build & Run

```bash
./gradlew assembleDebug
```

## Architecture Quick Reference

```
iOS VIPER-X Role    → Android Equivalent
─────────────────────────────────────────
Contract.swift      → Contract.kt (interfaces)
EntryView           → Screen @Composable + hiltViewModel()
View (SwiftUI)      → Screen @Composable
PresenterBox        → ViewModel (lifecycle wrapper)
Presenter           → Presenter (business logic, NOT lifecycle-aware)
Interactor          → UseCase (interface + impl)
Router              → Router interface + lambda (via SharedFlow)
Assembly            → Hilt @Module
Entity              → data class / sealed class
SessionStore        → SessionManager (StateFlow)
TutorialStateStore  → OnboardingManager (DataStore)
```
