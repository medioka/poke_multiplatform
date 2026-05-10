package com.medioka.pokemon.convention

import com.android.build.gradle.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.invoke
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class MultiPlatformFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply {
                apply("com.android.library")
                apply(project.libs().findPlugin("kotlinMultiplatform").get().get().pluginId)
                apply("org.jetbrains.kotlin.plugin.compose")
                apply(project.libs().findPlugin("kotlinx-serialization").get().get().pluginId)
            }

            extensions.configure<KotlinMultiplatformExtension> {
                androidTarget {
                    compilerOptions {
                        jvmTarget.set(JvmTarget.JVM_17)
                    }
                }

                listOf(iosArm64(), iosSimulatorArm64()).forEach { iosTarget ->
                    iosTarget.binaries.framework {
                        baseName = project.name.replaceFirstChar { it.uppercase() }
                        isStatic = true
                    }
                }

                sourceSets {
                    commonMain.dependencies {
                        implementation(libs().findLibrary("kotlinx-serialization-json").get())
                        implementation(libs().findLibrary("ktor-client-core").get())
                        implementation(project(":core:network"))

                        implementation(project.dependencies.platform(libs().findLibrary("koin-bom").get()))
                        implementation(libs().findLibrary("koin-core").get())
                    }
                    androidMain
                }
            }

            extensions.configure<LibraryExtension> {
                configureKotlinAndroid(this)
                configureAndroidCompose(this)
            }

            dependencies {
                add("implementation", project(":core:ui"))
                add("implementation", project(":core:common"))
            }
        }
    }
}