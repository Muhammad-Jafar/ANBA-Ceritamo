plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.jetbrains.compose)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.kotlin.ksp)
}

android {
    namespace = "id.arizona.ceritamo"
    compileSdk = libs.versions.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "id.arizona.ceritamo"
        minSdk = libs.versions.minSdk.get().toInt()
        targetSdk = libs.versions.compileSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildConfigField(
            type = "String",
            name = "CLIENT_API",
            value = "\"https://story-api.dicoding.dev/v1\""
        )
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName("debug")
        }

        getByName("debug") {
            isDebuggable = true
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlin {
        compilerOptions {
            optIn.add("androidx.paging.ExperimentalPagingApi")
            optIn.add("kotlinx.coroutines.ExperimentalCoroutinesApi")
            optIn.add("androidx.compose.material3.ExperimentalMaterial3Api")

            freeCompilerArgs =
                listOf(
                    "-Xcontext-parameters",
                    "-Xcontext-sensitive-resolution"
                )
        }
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.bundles.commoncore)
    implementation(libs.bundles.composecore)
    implementation(libs.bundles.composeui)
    implementation(libs.splashscreen)
    implementation(libs.bundles.orbit)
    implementation(libs.bundles.koin)
    implementation(libs.bundles.ktor)
    implementation(libs.bundles.datastore)
    implementation(libs.bundles.coil)
    implementation(libs.bundles.maps)
    implementation(libs.bundles.paging)
    implementation(libs.paging.compose)
    implementation(libs.bundles.room)
    ksp(libs.room.compiler)
    implementation(platform(libs.androidx.compose.boom))
    implementation(libs.androidx.ui.test.junit4.android)
    implementation(libs.androidx.espresso.idling.resource)

    testImplementation(libs.bundles.test.implementation)
    androidTestImplementation(libs.bundles.android.test.implementation)
    androidTestImplementation(platform(libs.androidx.compose.boom))
    debugImplementation(libs.bundles.debug.implementation)

}
