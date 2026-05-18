
// Archivo: build.gradle.kts (Project: AppInventario)
plugins {
    id("com.android.application") // SIN versión
    id("org.jetbrains.kotlin.android") // SIN versión
    id("com.google.devtools.ksp") // NO lleva version
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.10" // Favor de actualizar

}
android {
    namespace = "com.example.appinventario"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.appinventario"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        compose = true
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    kotlin {
        jvmToolchain(11)
    }
}

dependencies {
    val room_version = "2.7.0"

    implementation("androidx.room:room-runtime:$room_version")
    implementation("androidx.room:room-ktx:$room_version")
    ksp("androidx.room:room-compiler:$room_version")
    implementation("androidx.navigation:navigation-compose:2.8.0")
    // Escaneo
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
// Pantalla login
    implementation("androidx.datastore:datastore-preferences:1.1.1")

//Librerias para la base de datos (NO me acuerdo de su nombre)
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // Librerías base de Android y Compose
    implementation("androidx.compose.material:material-icons-core")
    implementation("androidx.compose.material:material-icons-extended")
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}