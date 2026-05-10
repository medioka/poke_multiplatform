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
            id = "com.medioka.pokemon.android.library"
            implementationClass = "com.medioka.pokemon.convention.AndroidLibraryConventionPlugin"
        }
        register("androidFeature") {
            id = "com.medioka.pokemon.android.feature"
            implementationClass = "com.medioka.pokemon.convention.AndroidFeatureConventionPlugin"
        }
        register("androidUi") {
            id = "com.medioka.pokemon.android.ui"
            implementationClass = "com.medioka.pokemon.convention.AndroidUiConventionPlugin"
        }
    }
}
