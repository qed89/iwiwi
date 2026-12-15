plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKmpLibrary)
}

kotlin {
    android {
        namespace = "com.iwiwi.core"
        compileSdk = 37
        minSdk = 21
        withHostTest {}
    }

    jvmToolchain(21)

    sourceSets {
        commonMain.dependencies {
            // Пока без дополнительных библиотек.
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
