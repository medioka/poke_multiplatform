plugins {
    id("com.medioka.pokemon.android.feature")
}

android {
    namespace = "com.medioka.pokemon.features.detail"
}

dependencies {
    implementation(projects.ui.common)
}
