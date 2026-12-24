plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "kr.co.myworkcalendar"
    compileSdk = 35

    defaultConfig {
        applicationId = "kr.co.myworkcalendar"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
