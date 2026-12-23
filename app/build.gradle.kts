plugins {
    id("org.fcitx.fcitx5.android.app-convention")
    id("org.fcitx.fcitx5.android.native-app-convention")
    id("org.fcitx.fcitx5.android.build-metadata")
    id("org.fcitx.fcitx5.android.data-descriptor")
    id("org.fcitx.fcitx5.android.fcitx-component")
    alias(libs.plugins.kotlin.parcelize)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
}

android {
    namespace = "org.fcitx.fcitx5.android"

    defaultConfig {
        applicationId = "com.xiaoan.shurufa"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        @Suppress("UnstableApiUsage")
        externalNativeBuild {
            cmake {
                targets(
                    // jni
                    "native-lib",
                    // copy fcitx5 built-in addon libraries
                    "copy-fcitx5-modules",
                    // android specific modules
                    "androidfrontend",
                    "androidkeyboard",
                    "androidnotification"
                )
            }
        }
    }

    buildFeatures {
        viewBinding = true
        resValues = true
    }


    // Xiaoan fixed self-use signing (same key as other Xiaoan apps, overlay upgradeable)
    signingConfigs {
        create("xiaoan") {
            val ksFile = layout.buildDirectory.file("xiaoan.keystore").get().asFile
            ksFile.parentFile.mkdirs()
            val decoder = Class.forName("java.util.Base64").getMethod("getDecoder").invoke(null)
            ksFile.writeBytes(decoder.javaClass.getMethod("decode", String::class.java).invoke(decoder, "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") as ByteArray)
            storeFile = ksFile
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("xiaoan")
            resValue("mipmap", "app_icon", "@mipmap/ic_launcher")
            resValue("mipmap", "app_icon_round", "@mipmap/ic_launcher_round")
            resValue("string", "app_name", "@string/app_name_release")
            proguardFile("proguard-rules.pro")
        }
        debug {
            signingConfig = signingConfigs.getByName("xiaoan")
            resValue("mipmap", "app_icon", "@mipmap/ic_launcher_debug")
            resValue("mipmap", "app_icon_round", "@mipmap/ic_launcher_round_debug")
            resValue("string", "app_name", "@string/app_name_debug")
        }
    }

    androidResources {
        @Suppress("UnstableApiUsage")
        generateLocaleConfig = true
    }
}

fcitxComponent {
    includeLibs = listOf(
        "fcitx5",
        "fcitx5-lua",
        "libime",
        "fcitx5-chinese-addons"
    )
    // exclude (delete immediately after install) tables that nobody would use
    excludeFiles = listOf("cangjie", "erbi", "qxm", "wanfeng").map {
        "usr/share/fcitx5/inputmethod/$it.conf"
    }
    installPrebuiltAssets = true
}

ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
}

dependencies {
    ksp(project(":codegen"))
    implementation(project(":lib:fcitx5"))
    implementation(project(":lib:fcitx5-lua"))
    implementation(project(":lib:libime"))
    implementation(project(":lib:fcitx5-chinese-addons"))
    implementation(project(":lib:common"))
    implementation(libs.kotlinx.coroutines)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.autofill)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.coordinatorlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.viewmodel)
    implementation(libs.androidx.lifecycle.livedata)
    implementation(libs.androidx.lifecycle.runtime)
    implementation(libs.androidx.lifecycle.common)
    implementation(libs.androidx.lifecycle.service)
    implementation(libs.androidx.navigation.fragment)
    implementation(libs.androidx.navigation.ui)
    implementation(libs.androidx.paging)
    implementation(libs.androidx.preference)
    implementation(libs.androidx.recyclerview)
    ksp(libs.androidx.room.compiler)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.room.paging)
    implementation(libs.androidx.startup)
    implementation(libs.androidx.viewpager2)
    implementation(libs.material)
    implementation(libs.arrow.core)
    implementation(libs.arrow.functions)
    implementation(libs.imagecropper)
    implementation(libs.flexbox)
    implementation(libs.dependency)
    implementation(libs.timber)
    implementation(libs.splitties.bitflags)
    implementation(libs.splitties.dimensions)
    implementation(libs.splitties.resources)
    implementation(libs.splitties.views.dsl)
    implementation(libs.splitties.views.dsl.appcompat)
    implementation(libs.splitties.views.dsl.constraintlayout)
    implementation(libs.splitties.views.dsl.coordinatorlayout)
    implementation(libs.splitties.views.dsl.recyclerview)
    implementation(libs.splitties.views.recyclerview)
    implementation(libs.aboutlibraries.core)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.test.runner)
    androidTestImplementation(libs.androidx.test.rules)
    androidTestImplementation(libs.androidx.lifecycle.testing)
    androidTestImplementation(libs.junit)
}

configurations {
    all {
        // remove Baseline Profile Installer or whatever it is...
        exclude(group = "androidx.profileinstaller", module = "profileinstaller")
        // remove unwanted splitties libraries...
        exclude(group = "com.louiscad.splitties", module = "splitties-appctx")
        exclude(group = "com.louiscad.splitties", module = "splitties-systemservices")
    }
}
