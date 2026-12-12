/*
 * Licensed to End Users from Google Play Store and Apple App Store under the following terms:
 *
 * This app is provided "as is" without any warranties or guarantees of any kind, either express or implied. The developers and contributors of this app are not responsible for any damages, losses, or issues that may arise from the use of this app.
 * By downloading, installing, or using this app, you agree to the following terms:
 * 1. You may use this app for personal, or non-commercial purposes only or commercial purposes.
 * 2. You may not modify, distribute, or create derivative works of this app without
 *     prior written permission from the developers.
 * 3. You may not reverse engineer, decompile, or disassemble this app.
 *
 * Copyright 2026-2027 Empty3 Benelux Trademark.
 */

import java.util.Properties

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
    `maven-publish`
    signing
}

val privateProperties = Properties().apply {
    val propFile = File(rootDir, "../private.properties/gradle.properties").let {
        if (it.exists()) it else File("D:/current/apps/private.properties/gradle.properties")
    }
    if (propFile.exists()) {
        propFile.inputStream().use { load(it) }
    }
}

val propertiesReleaseConfig = Properties().apply {
    val propFile = File("C:\\Users\\manue\\.jreleaser\\config.properties")
    if (propFile.exists()) {
        propFile.inputStream().use { load(it) }
    }
}

val defaultVersion = "0.0.22"
val buildVersion = findProperty("version")?.toString().let {
    if (it.isNullOrEmpty() || it == "unspecified") defaultVersion else it
}

group = "one.empty3.libs"
version = buildVersion

android {
    namespace = "one.empty3.libs"
    compileSdk = 37
    compileSdkMinor = 2

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_25
        targetCompatibility = JavaVersion.VERSION_25
    }

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
            withJavadocJar()
        }
    }

    packaging {
        jniLibs {
            useLegacyPackaging = false
            excludes += listOf(
                "**/libtensorflowlite_jni.so"
            )
        }
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "META-INF/LICENSE.md"
            excludes += "mozilla/public-suffix-list.txt"
            excludes += "META-INF/LICENSE-notice.md"
            excludes += "META-INF/DEPENDENCIES"
            excludes += "META-INF/LICENSE"
            excludes += "META-INF/LICENSE.txt"
            excludes += "META-INF/license.txt"
            excludes += "META-INF/NOTICE"
            excludes += "META-INF/NOTICE.txt"
            excludes += "META-INF/notice.txt"
            excludes += "META-INF/ASL2.0"
            excludes += "META-INF/*.kotlin_module"
            excludes += "META-INF/INDEX.LIST"
            excludes += "META-INF/spring.factories"
            excludes += "META-INF/spring/aot.factories"
            excludes += "META-INF/spring.schemas"
            excludes += "META-INF/spring.tooling"
            excludes += "META-INF/spring.handlers"
            excludes += "META-INF/spring-configuration-metadata.json"
            excludes += "META-INF/additional-spring-configuration-metadata.json"
        }
    }

    lint {
        targetSdk = 37
        abortOnError = false
        checkReleaseBuilds = false
        disable += listOf("AccidentalOctal", "AndroidGradlePluginVersion", "AnnotationProcessorOnCompilePath", "BomWithoutPlatform", "UseOfBundledGooglePlayServices", "ChromeOsAbiSupport", "GradleCompatible", "CoreLibDesugaringV1", "DataBindingWithoutKapt", "GradleDependency", "GradleDeprecated", "GradleDeprecatedConfiguration", "OutdatedLibrary", "DevModeObsolete", "DuplicatePlatformClasses", "EditedTargetSdkVersion", "ExpiredTargetSdkVersion", "ExpiringTargetSdkVersion", "GradleGetter", "GradlePluginVersion", "HighAppVersionCode", "GradleIdeError", "InstantAppDeprecation", "JavaPluginLanguageLevel", "JcenterRepositoryObsolete", "KaptUsageInsteadOfKsp", "KtxExtensionAvailable", "LifecycleAnnotationProcessorWithJava8", "MinSdkTooLow", "SimilarGradleDependency", "NotInterpolated", "GradlePath", "PlaySdkIndexDeprecated", "PlaySdkIndexGenericIssues", "PlaySdkIndexNonCompliant", "PlaySdkIndexVulnerability", "GradleDynamicVersion", "NewerVersionAvailable", "R8GradualApi", "RiskyLibrary", "StringShouldBeInt", "UseTomlInstead", "OldTargetApi", "WrongThread", "WrongThreadInterprocedural")
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.isFork = true
    options.forkOptions.executable = "C:/Users/manue/.jdks/openjdk-25.0.2/bin/javac.exe"
}

configurations.configureEach {
    exclude(group = "org.jdom", module = "jdom2")
    exclude(group = "com.formdev", module = "flatlaf")
    exclude(group = "xpp3", module = "xpp3")
    exclude(group = "one.empty3.libs", module = "partial-desktop")
    exclude(group = "one.empty3.libs", module = "partial-android")
    exclude(group = "com.google.api.grpc", module = "proto-google-common-protos")
    exclude(module = "protobuf-java")
    exclude(group = "org.springframework", module = "spring-jcl")
    exclude(group = "commons-logging", module = "commons-logging")
    exclude(group = "org.apache.servicemix.bundles", module = "org.apache.servicemix.bundles.jdom")
    exclude(group = "org.bytedeco", module = "javacv-platform")
    exclude(group = "org.bytedeco", module = "javacpp")
    exclude(group = "org.bytedeco", module = "leptonica")
    exclude(group = "org.bytedeco", module = "opencv")
    exclude(group = "org.bytedeco", module = "tesseract")
    exclude(group = "org.bytedeco", module = "openblas")
    exclude(group = "org.bytedeco", module = "librealsense2")
    exclude(group = "org.bytedeco", module = "ffmpeg")
    exclude(group = "org.bytedeco", module = "videoinput")
    exclude(group = "com.fasterxml.jackson.core", module = "jackson-core")
    exclude(group = "com.google.cloud.functions.invoker", module = "java-function-invoker")
    exclude(group = "com.google.firebase", module = "protolite-well-known-types")
    exclude(group = "com.google.firebase", module = "firebase-admin")
}

dependencies {
/*    constraints {
        implementation("io.netty:netty-codec-http:4.2.17.Final")
        implementation("com.fasterxml.jackson.core:jackson-core:2.21.4")
        implementation("io.grpc:grpc-netty-shaded:1.75.0")
        implementation("com.google.protobuf:protobuf-java:4.28.2")
        implementation("com.google.android.gms:play-services-basement:18.12.0")
    }
*/

    implementation(libs.androidx.multidex)
/*
    implementation("one.empty3:empty3-library-mp:2026.11.5") {
        exclude(group = "one.empty3.libs", module = "partial-desktop")
        exclude(group = "com.fasterxml.jackson.core", module = "jackson-core")
        exclude(group = "com.google.cloud.functions.invoker", module = "java-function-invoker")
        exclude(group = "org.bytedeco", module = "javacv-platform")
        exclude(group = "com.google.protobuf", module = "protobuf-java")
        exclude(group = "com.google.api.grpc", module = "proto-google-common-protos")
        exclude(group = "io.grpc")
        exclude(group = "com.squareup.okhttp3")
        // --- Media and UI Libraries (Not for Android) ---
        exclude(group = "org.jcodec", module = "jcodec-javase")
        exclude(group = "com.miglayout", module = "miglayout")
        exclude(group = "xom", module = "xom")
        exclude(group = "com.jgoodies", module = "jgoodies-common")
        exclude(group = "com.jgoodies", module = "jgoodies-forms")
        exclude(group = "xerces", module = "xercesImpl")
        exclude(group = "org.jdesktop", module = "beansbinding")
        exclude(group = "com.github.sarxos", module = "webcam-capture")
        exclude(group = "commons-net", module = "commons-net")

        // --- XML Processing (Not for Android) ---
        exclude(group = "org.jdom", module = "jdom2")
        exclude(
            group = "org.apache.servicemix.bundles",
            module = "org.apache.servicemix.bundles.jdom"
        )
        exclude(group = "org.apache.santuario", module = "xmlsec")

        // --- Full Google Cloud/Server-side Libraries (Not for Android) ---
        exclude(group = "com.google.cloud", module = "libraries-bom")
        exclude(group = "com.google.cloud", module = "google-cloud-vision")
        exclude(group = "com.google.cloud", module = "google-cloud-storage")
        exclude(group = "com.google.apis", module = "google-api-services-vision")
        exclude(group = "com.google.auth", module = "google-auth-library-oauth2-http")
        exclude(group = "com.google.auth", module = "google-auth-library-credentials")
        exclude(group = "com.google.http-client", module = "google-http-client-jackson2")
        exclude(group = "com.google.cloud.functions", module = "functions-framework-api")
        exclude(group = "dev.openfunction.functions", module = "functions-framework-invoker")
        exclude(group = "com.google.firebase", module = "firebase-admin")

        // --- Other Conflicting/Unused Libraries ---
        exclude(group = "com.google.guava", module = "guava")
        // Prefer Android-specific guava if needed
        exclude(group = "com.google.android.gms", module = "play-services-vision")
        // Deprecated, use ML Kit
        exclude(group = "com.google.code.gson", module = "gson")
        exclude(group = "org.danilopianini", module = "gson-extras")
        exclude(group = "com.google.code.gson", module = "gson-parent")
        exclude(group = "org.bytedeco", module = "javacpp")
        exclude(group = "org.bytedeco", module = "videoinput")
        exclude(group = "org.bytedeco", module = "opencv")
        exclude(group = "org.bytedeco", module = "tesseract")
        exclude(group = "org.bytedeco", module = "openblas")
        exclude(group = "org.bytedeco", module = "librealsense2")
        exclude(group = "org.bytedeco", module = "ffmpeg")
        exclude(group = "org.bytedeco", module = "javacpp-platform")
        exclude(group = "org.bytedeco", module = "opencv-platform")
        exclude(group = "org.bytedeco", module = "ffmpeg-platform")
        exclude(group = "org.bytedeco", module = "tesseract-platform")
        exclude(group = "org.bytedeco", module = "openblas-platform")
        exclude(group = "org.bytedeco", module = "librealsense2-platform")
        exclude(group = "org.bytedeco", module = "leptonica")
    }
*/
    implementation(libs.commons.mp) {
    //    exclude(group = "io.grpc")
    }
    implementation(libs.empty3.library.mp)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.test.rules)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

publishing {
    publications {
        create<MavenPublication>("release") {
            groupId = project.group.toString()
            artifactId = "partial-android"
            version = buildVersion

            afterEvaluate {
                from(components["release"])
            }

            pom {
                name.set("partial-android")
                description.set("Android library for Empty3 feature processing and Android utilities")
                url.set("https://github.com/manuelddahmen/partial-android")
                licenses {
                    license {
                        name.set("The Apache Software License, Version 2.0")
                        url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                        distribution.set("repo")
                    }
                }
                developers {
                    developer {
                        id.set("manuelddahmen")
                        name.set("Manuel Daniel Dahmen")
                        email.set("manuel.dahmen@gmx.com")
                        url.set("https://empty3.one")
                    }
                }
                scm {
                    connection.set("scm:git:https://github.com/manuelddahmen/partial-android.git")
                    developerConnection.set("scm:git:https://github.com/manuelddahmen/partial-android.git")
                    url.set("https://github.com/manuelddahmen/partial-android")
                }
            }
        }
    }

    repositories {
        mavenLocal()
        maven {
            name = "staging"
            url = uri(layout.buildDirectory.dir("staging-deploy"))
        }
        maven {
            name = "OSSRH"
            url = uri("https://s01.oss.sonatype.org/service/local/staging/deploy/maven2/")
            credentials {
                username = privateProperties.getProperty("ossrhUsername") ?: privateProperties.getProperty("mavenCentralUsername")
                password = privateProperties.getProperty("ossrhPassword") ?: privateProperties.getProperty("mavenCentralPassword")
            }
        }
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/manuelddahmen/partial-android")
            credentials {
                username = privateProperties.getProperty("GITHUB_ACTOR") ?: "manuelddahmen"
                password = privateProperties.getProperty("release.github.token") ?: privateProperties.getProperty("GITHUB_TOKEN")
            }
        }
        maven {
            name = "JetBrainsSpace"
            url = uri("https://maven.pkg.jetbrains.space/empty3/p/empty3/maven/maven")
            credentials {
                username = privateProperties.getProperty("spaceUsername")
                password = privateProperties.getProperty("spacePassword")
            }
        }
    }
}

signing {
    val keyId = privateProperties.getProperty("signing.keyId")
    val password = privateProperties.getProperty("signing.password") ?: privateProperties.getProperty("signing.passphrase")
    val secretKeyFile = privateProperties.getProperty("signing.secretKey")

    if (!secretKeyFile.isNullOrEmpty() && File(secretKeyFile).exists() && !password.isNullOrEmpty()) {
        val secretKeyText = File(secretKeyFile).readText()
        useInMemoryPgpKeys(keyId, secretKeyText, password)
        sign(publishing.publications)
    } else if (!keyId.isNullOrEmpty()) {
        useGpgCmd()
        sign(publishing.publications)
    }
}
