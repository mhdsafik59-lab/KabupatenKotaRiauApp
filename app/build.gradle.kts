plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-parcelize")
}

android {
    namespace = "id.ac.polbeng.mhdsafic.kabupatenkotariauapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "id.ac.polbeng.mhdsafic.kabupatenkotariauapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

repositories {
    google()
    mavenCentral()
    maven(url = "https://jitpack.io")
}

dependencies {
    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.11.0")

    // Layout & RecyclerView
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.recyclerview:recyclerview:1.3.1")

    // Image Loading
    implementation("com.github.bumptech.glide:glide:4.14.2")
    // Jika ingin annotation processor, bisa pakai:
    // kapt("com.github.bumptech.glide:compiler:4.14.2")

    // Circle ImageView
    implementation("de.hdodenhof:circleimageview:3.1.0")

    // Vector image loader & zoomable ImageView
    implementation("com.github.corouteam:GlideToVectorYou:v2.0.0")
    implementation("com.github.MikeOrtiz:TouchImageView:1.4.1")
    implementation(libs.androidx.activity)
}
