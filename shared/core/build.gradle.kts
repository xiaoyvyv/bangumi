plugins {
    id("bgm.library")
}

kotlin {

    android {
        namespace = "com.xiaoyv.bangumi.shared.core"
    }
    sourceSets {
        commonMain.dependencies {
            implementation(projects.shared.uiComponents)
            api(projects.shared.coreNative)
            api(projects.shared.coreResource)
        }
    }
}
