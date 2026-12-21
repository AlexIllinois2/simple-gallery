plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.ksp)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.kotlinCompose)
}

android {
    namespace = "com.simplemobiletools.commons"
    compileSdk = 36

    defaultConfig {
        minSdk = 23
        vectorDrawables.useSupportLibrary = true
        ksp {
            arg("room.schemaLocation", "$projectDir/schemas")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            consumerProguardFiles("proguard-rules.pro")
        }
    }

    buildFeatures {
        viewBinding = true
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
            freeCompilerArgs.addAll(
                "-opt-in=kotlin.RequiresOptIn",
                "-opt-in=androidx.compose.material3.ExperimentalMaterial3Api",
                "-opt-in=androidx.compose.material.ExperimentalMaterialApi",
                "-opt-in=androidx.compose.foundation.ExperimentalFoundationApi",
                "-opt-in=com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi",
                "-Xcontext-receivers"
            )
        }
    }

    sourceSets {
        getByName("main").java.srcDirs("src/main/kotlin")
    }
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.5.1")
    api("org.jetbrains.kotlinx:kotlinx-collections-immutable:0.3.6")
    implementation(libs.androidx.constraintlayout)
    implementation("androidx.documentfile:documentfile:1.0.1")
    implementation(libs.androidx.swiperefreshlayout)
    implementation("androidx.exifinterface:exifinterface:1.3.6")
    implementation("androidx.biometric:biometric-ktx:1.2.0-alpha05")
    implementation("com.googlecode.ez-vcard:ez-vcard:0.11.3")

    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0-alpha02")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0-alpha02")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0-alpha02")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0-alpha02")

    implementation("androidx.activity:activity-compose:1.8.0")
    implementation("androidx.compose.animation:animation:1.6.0-alpha07")
    implementation("androidx.compose.foundation:foundation:1.6.0-alpha07")
    implementation("androidx.compose.material:material-icons-extended:1.6.0-alpha07")
    implementation("androidx.compose.material3:material3:1.2.0-alpha09")
    implementation("androidx.compose.runtime:runtime:1.6.0-alpha07")
    implementation("androidx.compose.ui:ui:1.6.0-alpha07")
    implementation("androidx.compose.ui:ui-tooling-preview:1.6.0-alpha07")
    implementation("androidx.compose.ui:ui-viewbinding:1.6.0-alpha07")

    implementation("com.github.bumptech.glide:compose:1.0.0-beta01")
    api("com.github.bumptech.glide:glide:4.16.0")
    ksp(libs.glide.compiler)

    api("joda-time:joda-time:2.12.5")
    api("com.github.tibbi:RecyclerView-FastScroller:5a95285b1f")
    api("com.github.tibbi:reprint:2cb206415d")
    api("com.github.duolingo:rtl-viewpager:v1.0.3")
    api("com.github.aritraroy:patternLockView:a90b0d4bf0")
    api("androidx.core:core-ktx:1.12.0")
    api("androidx.appcompat:appcompat:1.6.1")
    api("com.google.android.material:material:1.10.0")
    api("com.google.code.gson:gson:2.10.1")

    api(libs.bundles.room)
    ksp(libs.androidx.room.compiler)
}
