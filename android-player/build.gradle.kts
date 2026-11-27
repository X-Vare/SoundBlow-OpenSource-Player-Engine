plugins { id("com.android.library") version "8.4.0"; id("org.jetbrains.kotlin.android") version "1.9.24" }
android { namespace = "com.xvare.soundblow.player"; compileSdk = 34
    defaultConfig { minSdk = 24 }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
dependencies { api("androidx.media3:media3-common:1.3.1"); implementation("androidx.media3:media3-exoplayer:1.3.1"); implementation("androidx.media3:media3-exoplayer-hls:1.3.1") }
