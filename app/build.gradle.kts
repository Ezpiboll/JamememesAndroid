plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms.google.services)
    // Deja también Kotlin si en tu proyecto hay archivos .kt:
    // alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.jamesfinish"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.jamesfinish"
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

    // útil si usas findViewById menos
    // buildFeatures { viewBinding = true }
}

dependencies {
    implementation("com.google.android.material:material:1.12.0")
    implementation("com.leinardi.android:speed-dial:3.3.0")
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    implementation(libs.firebase.auth)
    implementation(libs.firebase.database)
    implementation(libs.firebase.storage)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // ---- Librerías con sintaxis Kotlin DSL (sin ; y con paréntesis) ----
    // Glide (para imágenes; si ya no subes imágenes, puedes quitarlo)
    implementation("com.github.bumptech.glide:glide:4.14.2")
    annotationProcessor("com.github.bumptech.glide:compiler:4.14.2")

    // RecyclerView / CardView (útiles para tu adapter)
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.cardview:cardview:1.0.0")

    // FloatingActionButton de com.github.clans (requiere JitPack)
    // Si no quieres añadir JitPack, elimina esta línea y usa el FAB de Material:
    // com.google.android.material.floatingactionbutton.FloatingActionButton
    implementation("com.github.clans:fab:1.6.4")

    implementation("com.github.clans:fab:1.6.4")
}
