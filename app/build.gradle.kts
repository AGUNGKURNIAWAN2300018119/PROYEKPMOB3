// Tentukan alias plugins di file libs.versions.toml atau ganti dengan string biasa
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // Jika tidak pakai version catalog, gunakan:
    // id("com.android.application")
    // id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.PROYEK.proyekpmob"
    compileSdk = 36 // Sebaiknya gunakan versi stabil terbaru, misal 34

    defaultConfig {
        applicationId = "com.PROYEK.proyekpmob"
        minSdk = 24
        targetSdk = 36 // Sebaiknya samakan dengan compileSdk
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        viewBinding = true // Anda mengaktifkan ini, meski kode masih pakai findViewById
    }
}

dependencies {
    // Pastikan alias ini terdefinisi di libs.versions.toml
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // Jika tidak pakai version catalog, gunakan:
    // implementation("androidx.core:core-ktx:1.13.1") // Ganti versi
    // implementation("androidx.appcompat:appcompat:1.7.0")
    // implementation("com.google.android.material:material:1.12.0")
    // implementation("androidx.activity:activity-ktx:1.9.0")
    // implementation("androidx.constraintlayout:constraintlayout:2.1.4")
}