import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeHotReload)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.googleServices)
    alias(libs.plugins.firebase.crashlytics)
    alias(libs.plugins.kotlin.cocoapods)
    alias(libs.plugins.sqldelight)

}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    listOf(
        iosX64(), iosArm64(), iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }

    sourceSets {
        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)
            implementation(libs.bundles.androidx)
            implementation(libs.ktor.client.android)
            implementation(libs.koin.android)
            implementation(libs.kotlinx.coroutines.android)
            implementation(libs.bundles.lifecycle)
            // Firebase con versiones específicas para compatibilidad
            implementation(libs.firebase.auth.ktx)
            implementation(libs.firebase.firestore.ktx)
            implementation(libs.firebase.storage.ktx)
            implementation(libs.firebase.analytics.ktx)
            implementation(libs.firebase.crashlytics.ktx)
            implementation(libs.firebase.messaging.ktx)
            // App Check para seguridad
            implementation(libs.firebase.appcheck.playintegrity)
            // Encrypted storage para Android
            implementation(libs.androidx.security.crypto)
            implementation(libs.sqldelight.android.driver)
        }

        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(compose.materialIconsExtended)

            // Ktor dependencies
            implementation(libs.bundles.ktor)
            implementation(libs.bundles.serialization)

            // Otras dependencias
            implementation(libs.bundles.koin)
            implementation(libs.bundles.voyager)
            implementation(libs.napier)
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.kotlinx.datetime)
            implementation(libs.bundles.icons.extended)
            // Koin Compose para inyección en UI
            implementation("io.insert-koin:koin-compose:1.1.0")

            // Storage local
            implementation(libs.multiplatform.settings)
            implementation(libs.multiplatform.settings.serialization)

            // sql delight
            implementation(libs.bundles.sqldelight)

            // secure storage
            implementation(libs.kvault)

        }

        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
            implementation(libs.sqldelight.native.driver)

        }

        commonTest.dependencies {
            implementation(libs.bundles.testing)
        }

        androidInstrumentedTest.dependencies {
            implementation(libs.bundles.testing.android)
        }
    }
    cocoapods {
        version = "1.0.0"
        summary = "Some description for the Shared Module"
        homepage = "Link to the Shared Module homepage"
        ios.deploymentTarget = "18.2"
        framework {
            baseName = "composeApp"
            isStatic = true
        }
        pod("FirebaseCore") {
            extraOpts += listOf("-compiler-option", "/fmodules")
        }
        pod("FirebaseAuth") {
            extraOpts += listOf("-compiler-option", "/fmodules")
        }
        pod("FirebaseFirestore") {
            extraOpts += listOf("-compiler-option", "/fmodules")
        }
        pod("FirebaseStorage") {
            extraOpts += listOf("-compiler-option", "/fmodules")
        }
        pod("FirebaseAnalytics") {
            extraOpts += listOf("-compiler-option", "/fmodules")
        }
        pod("FirebaseCrashlytics") {
            extraOpts += listOf("-compiler-option", "/fmodules")
        }
        pod("FirebaseMessaging") {
            extraOpts += listOf("-compiler-option", "/fmodules")
        }
    }
}

android {
    namespace = "org.next.level.software.timemoney"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "org.next.level.software.timemoney"
        minSdk = libs.versions.android.minSdk.get().toInt()
        //noinspection OldTargetApi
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

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }
}

dependencies {
    debugImplementation(compose.uiTooling)
}