plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.countries"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.countries"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.kotlinCompose.get()
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    implementation(libs.androidx-core-ktx)
    implementation(libs.androidx-appcompat)
    implementation(libs.androidx-lifecycle-runtime-ktx)
    implementation(libs.androidx-activity-compose)
    implementation(libs.coil-compose)

    // Compose BOM
    implementation(platform(libs.androidx-compose-bom))
    implementation(libs.androidx-compose-ui)
    implementation(libs.androidx-compose-ui-tooling)
    implementation(libs.androidx-compose-ui-tooling-preview)
    implementation(libs.androidx-compose-material3)

    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.converter-gson)

    // Dagger
    implementation(libs.dagger)
    kapt(libs.dagger-compiler)
}

kapt {
    correctErrorTypes = true
}
