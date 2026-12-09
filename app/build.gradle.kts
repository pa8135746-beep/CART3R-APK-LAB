
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.cart3r.apklab"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.cart3r.apklab"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
