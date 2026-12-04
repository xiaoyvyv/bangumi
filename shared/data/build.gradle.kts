plugins {
    id("bgm.library")
    alias(libs.plugins.googleKsp)
    alias(libs.plugins.kotlinKtorfit)
}

kotlin {
    android {
        namespace = "com.xiaoyv.bangumi.shared.data"
    }

    sourceSets {
        commonTest.dependencies {
            implementation(libs.ktor.client.mock)
        }
        commonMain.dependencies {
            implementation(projects.shared.core)
            implementation(projects.shared.coreNative)
            implementation(projects.shared.dataWorkflow)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation(libs.ktor.client.mock)
        }
    }
}
