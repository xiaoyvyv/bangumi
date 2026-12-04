plugins {
    id("bgm.library")
}

kotlin {
    android {
        namespace = "com.xiaoyv.bangumi.shared.ui"
    }

    sourceSets {
        commonMain.dependencies {
            implementation(projects.shared.core)
            implementation(projects.shared.data)
            implementation(projects.shared.dataWorkflow)

            api(projects.shared.uiPlatform)
            api(projects.shared.uiLiquid)
            api(projects.shared.uiMaterial3)
            api(projects.shared.uiVideo)
            api(libs.miuix.ui)
            api(libs.miuix.preference)
            api(libs.miuix.icons)
            api(libs.miuix.blur)
            api(libs.miuix.material)
            api(libs.miuix.glass)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
