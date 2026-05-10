plugins {
    alias(libs.plugins.convention.feature.api.module)
}

android {
    namespace = "com.medioka.pokemon.features.detail.api"
}

kotlin {
    sourceSets {
        androidMain.dependencies {
            implementation(project.dependencies.platform(libs.androidx.compose.bom))
            implementation(libs.androidx.compose.runtime)
        }
    }
}