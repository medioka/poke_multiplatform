plugins {
    alias(libs.plugins.convention.feature.impl.module)
}

android {
    namespace = "com.medioka.pokemon.features.home"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.features.home.api)
        }
    }
}