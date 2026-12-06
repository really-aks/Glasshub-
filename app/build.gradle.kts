import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.myhub.glass"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.myhub.glass"
        minSdk = 29
        targetSdk = 35
        versionCode = 7
        versionName = "5.0-LiquidGlassPro"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1,DEPENDENCIES,LICENSE*,NOTICE*}"
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2025.05.00"))
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.fragment:fragment-ktx:1.8.5")
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-text")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")
    implementation("androidx.compose.material:material-icons-extended")

    // Offline PDF Engine (Lossless Merge, Split, Pages, Watermark, Page Numbers, Text)
    implementation("com.tom-roush:pdfbox-android:2.0.27.0")

    // LiteRT-LM 0.18.1: Official fix for Qwen3-0.6B.litertlm (Oct 2026+) & Gemma 4 E2B (.litertlm)
    implementation("com.google.ai.edge.litertlm:litertlm-android:0.18.1")

    // Hardware Media3 Transformer (Compress, Trim, Audio Extract, Rotate, FX)
    implementation("androidx.media3:media3-transformer:1.6.1")
    implementation("androidx.media3:media3-effect:1.6.1")
    implementation("androidx.media3:media3-common:1.6.1")

    // Side Fingerprint Biometric Vault
    implementation("androidx.biometric:biometric:1.1.0")

    // Shizuku Non-Root ADB Automation Bridge
    implementation("dev.rikka.shizuku:api:13.1.5")
    implementation("dev.rikka.shizuku:provider:13.1.5")
}
