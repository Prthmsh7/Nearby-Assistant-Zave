import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)

    // for firebase integration we're using these
    // id("com.google.gms.google-services") // for including google services
    // id("com.google.firebase.crashlytics") // this is optional, but we use it for crash reporting

    // These fail because we are using plugin IDs without specifying versions

    // Addded these in libs.version.toml
    // [plugins]
    // google-services = { id = "com.google.gms.google-services", version = "4.4.2" }
    // crashlytics = { id = "com.google.firebase.crashlytics", version = "3.0.2" }

    //fix
    alias(libs.plugins.google.services)
    alias(libs.plugins.crashlytics)

}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }
    
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }
    
    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.activity.compose)
            
            // These are to add Firebase Auth and related deependency
            // implementation(platform("com.google.firebase:firebase-bom:34.10.0"))
            // implementation("com.google.firebase:firebase-auth")
            // This one is specificallyy for google sign in intergration
            // adding the remote config
            // implementation("com.google.firebase:firebase-config")
            // Add Places API
            // can't use it because of billing issues
            implementation("com.google.android.libraries.places:places:3.4.0")
            // Add Retrofit for API calls

            // implementation("com.google.android.gms:play-services-auth:20.7.0")
            // implementation("com.google.firebase:firebase-auth:23.0.0")
            implementation("com.google.firebase:firebase-config:21.6.0")
            implementation("com.google.android.gms:play-services-auth:20.7.0")
            implementation("com.google.firebase:firebase-auth:23.0.0")
            implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.7.3")

            implementation("com.squareup.retrofit2:retrofit:2.9.0")
            implementation("com.squareup.retrofit2:converter-gson:2.9.0")
            implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")

            // Add Coil for image loading
            implementation("io.coil-kt:coil-compose:2.6.0")



        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

android {
    namespace = "org.prathmesh.nearby_shopping_assistant_v1"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "org.prathmesh.nearby_shopping_assistant_v1"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

