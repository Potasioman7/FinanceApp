plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.financeapp"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.financeapp"
        minSdk = 24
        targetSdk = 36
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
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.material3)
    implementation("androidx.compose.material:material-icons-core:1.6.0")
    implementation("androidx.compose.material:material-icons-extended:1.6.0")
    implementation(libs.ads.mobile.sdk)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

}

dependencies {
    // Busca tus implementaciones de Google/Firebase y añade esto al final de cada una:
    implementation("com.google.android.gms:play-services-cronet:18.0.1") {
        exclude(group = "org.chromium.net", module = "cronet-common")
    }

    // Si tienes firebase o algo similar que use Cronet, haz lo mismo.
    // O mejor aún, añade esta regla global al final del archivo:
}

configurations.all {
    resolutionStrategy {
        // Esto obliga a Gradle a elegir la versión más nueva para TODOS,
        // eliminando el duplicado de la 119 vs 141.
        force("org.chromium.net:cronet-common:141.7340.3")
        force("org.chromium.net:cronet-api:141.7340.3")
        force("org.chromium.net:cronet-embedded:141.7340.3")
        force("org.chromium.net:cronet-fallback:141.7340.3")
    }
}