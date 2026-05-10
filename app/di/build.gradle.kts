plugins {
    alias(libs.plugins.convention.library.module)
}

android {
    namespace = "com.medioka.pokemon.app.di"
}

dependencies {
    implementation(projects.features.home.impl)
    implementation(projects.features.detail.impl)
    implementation(projects.core.network)

    implementation(platform(libs.koin.bom))
    implementation(libs.koin.core)
}