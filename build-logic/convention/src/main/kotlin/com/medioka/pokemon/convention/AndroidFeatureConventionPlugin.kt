package com.medioka.pokemon.convention

import com.android.build.gradle.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class AndroidFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply {
                apply("com.medioka.pokemon.android.library")
                apply("org.jetbrains.kotlin.plugin.compose")
            }

            extensions.configure<LibraryExtension> {
                configureAndroidCompose(this)
            }

            dependencies {
                add("implementation", project(":shared"))
                
                add("implementation", libs().findLibrary("androidx-lifecycle-runtime-compose").get())
                add("implementation", libs().findLibrary("androidx-lifecycle-viewmodel-compose").get())
                add("implementation", libs().findLibrary("androidx-navigation-compose").get())
                add("implementation", libs().findLibrary("koin-androidx-compose").get())
                add("implementation", libs().findLibrary("coil-compose").get())
            }
        }
    }
}
