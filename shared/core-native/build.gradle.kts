import org.gradle.jvm.tasks.Jar
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

val appVersionCode = providers.gradleProperty("appVersionCode").get()
val appVersionName = providers.gradleProperty("appVersionName").get()

plugins {
    id("bgm.library")
    id("bgm.native") apply false
    id("app.cash.sqldelight") version "2.4.1"
    alias(libs.plugins.googleKsp)
}

if (providers.gradleProperty("enableIos").map { it.toBoolean() }.orElse(false).get()) {
    pluginManager.apply("bgm.native")
}

kotlin {
    val enableIos = providers.gradleProperty("enableIos")
        .map { it.toBoolean() }
        .orElse(false)

    android {
        namespace = "com.xiaoyv.bangumi.shared.libnative"
    }

    jvm {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    if (enableIos.get()) {
        listOf(
            iosArm64(),
            iosSimulatorArm64()
        ).forEach { iosTarget ->
            iosTarget.compilations.getByName("main") {
                val myInterop = cinterops.create("myInterop") {
                    defFile(project.file("src/iosMain/cinterop/BridgeSwift.def"))
                    includeDirs(project.file("headers"))
                }
                val live2dInterop = cinterops.create("live2d") {
                    defFile(project.file("src/iosMain/cinterop/live2d.def"))
                    includeDirs(project.file("src/cpp"))
                    val targetDir = if (iosTarget.name.contains("Simulator")) "iphonesimulator" else "iphoneos"
                    extraOpts("-libraryPath", project.file("src/iosMain/libs/$targetDir").absolutePath)
                }
            }
        }
    }

    sourceSets {
        androidMain.dependencies {
            implementation(libs.avif.coder)
            implementation(libs.androidx.webkit)
            implementation(libs.conscrypt.android)
        }

        if (enableIos.get()) {
            iosMain.dependencies {
                implementation(libs.sqldelight.native.driver)
                implementation(libs.ktor.client.darwin)
            }
        }

        jvmMain.dependencies {
            implementation(libs.conscrypt.openjdk)
            implementation("com.github.ustc-zzzz:avif-imageio-native-reader:master-SNAPSHOT")
        }
    }
}

tasks.named<Jar>("jvmJar") {
    manifest.attributes(
        "Implementation-Version" to appVersionName,
        "Implementation-Version-Code" to appVersionCode,
    )
}

sqldelight {
    databases {
        create("AppDatabase") {
            packageName.set("com.xiaoyv.bangumi.shared.native")
        }
    }
}
