plugins {
    `kotlin-dsl`
}

group = "com.medioka.pokemon.buildlogic"

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.compose.compiler.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidLibrary") {
            id = libs.plugins.convention.library.module.get().pluginId
            implementationClass = "com.medioka.pokemon.convention.AndroidLibraryConventionPlugin"
        }
        register("multiplatformFeatureApi") {
            id = libs.plugins.convention.feature.api.module.get().pluginId
            implementationClass =
                "com.medioka.pokemon.convention.MultiPlatformFeatureApiConventionPlugin"
        }
        register("multiplatformFeatureImpl") {
            id = libs.plugins.convention.feature.impl.module.get().pluginId
            implementationClass =
                "com.medioka.pokemon.convention.MultiPlatformFeatureConventionPlugin"
        }
        register("androidUi") {
            id = libs.plugins.convention.ui.module.get().pluginId
            implementationClass = "com.medioka.pokemon.convention.AndroidUiConventionPlugin"
        }
    }
}
