plugins { id("com.android.application") }
android {
    namespace = "app.pane"
    compileSdk = 34
    defaultConfig { applicationId = "app.pane"; minSdk = 26; targetSdk = 34; versionCode = 1; versionName = "0.1" }
    buildTypes { release { isMinifyEnabled = true } }
}
dependencies { implementation("androidx.appcompat:appcompat:1.7.0") }
