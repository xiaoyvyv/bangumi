plugins {
    id("bgm.library")
}

kotlin {
    android {
        namespace = "androidx.compose.material3"
    }

    sourceSets {
        commonMain.dependencies {
            api(projects.shared.uiComponents)
        }
    }
}
