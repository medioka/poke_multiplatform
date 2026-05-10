plugins {
    alias(libs.plugins.convention.ui.module)
}

android {
    namespace = "com.medioka.pokemon.core.ui"
}

dependencies {
    implementation(projects.core.common)
}
