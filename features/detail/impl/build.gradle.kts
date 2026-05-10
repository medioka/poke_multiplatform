plugins {
    alias(libs.plugins.convention.feature.impl.module)
}

android {
    namespace = "com.medioka.pokemon.features.detail"
}

kotlin {
    sourceSets{
        commonMain.dependencies {
            implementation(projects.features.detail.api)
        }
    }
}