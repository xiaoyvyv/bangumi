plugins {
    id("bgm.library")
}

kotlin {
    android {
        namespace = "com.kyant.backdrop"
    }

    sourceSets {
        commonMain.dependencies {
            implementation(projects.shared.uiComponents)
            implementation(libs.compose.ui.graphics)
        }

        val skikoMain = create("skikoMain") {
            dependsOn(commonMain.get())
        }
        iosMain.get().dependsOn(skikoMain)
        jvmMain.get().dependsOn(skikoMain)
    }
}
