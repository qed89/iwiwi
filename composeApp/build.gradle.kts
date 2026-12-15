plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKmpLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    android {
        namespace = "com.iwiwi.compose"

        compileSdk {
            version = release(37) {
                minorApiLevel = 1
            }
        }

        minSdk = 21

        withHostTest {}
    }

    jvmToolchain(21)

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core"))

            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
