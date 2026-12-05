plugins {
    id("bgm.ui-library")
}

kotlin {
    android {
        namespace = "com.xiaoyv.bangumi.shared.ui.components"
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.miuix.ui)
            implementation(libs.miuix.squircle)
            api(libs.compose.adaptive)
            api(libs.compose.adaptive.navigation3)
            api(libs.compose.navigation3.ui)
        }

        androidMain.dependencies {
            implementation(libs.androidx.activity.compose)
        }

        commonTest.dependencies {
            implementation(libs.compose.ui.test)
        }

        jvmTest.dependencies {
            implementation(compose.desktop.currentOs)
        }
    }
}
