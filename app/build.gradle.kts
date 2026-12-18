plugins {
    id("com.android.application")
}

android {
    namespace = "com.exup.wayfinder"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.exup.wayfinder"
        // Wear OS 5 (Galaxy Watch Ultra) = API 34.
        // WFF format version 2 (GOAL_PROGRESS type, WEATHER.* sources) requires Wear OS 5+.
        minSdk = 34
        targetSdk = 34
        versionCode = 2
        versionName = "2.0"
    }

    buildTypes {
        debug {
            isMinifyEnabled = false
        }
        release {
            // Resource-only WFF watch face: keep resources untouched.
            isMinifyEnabled = false
            isShrinkResources = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

// No Java/Kotlin dependencies: the AndroidManifest sets android:hasCode="false"
// and all behaviour lives in app/src/main/res/raw/watchface.xml (Watch Face Format).
dependencies {
}
