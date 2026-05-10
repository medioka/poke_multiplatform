plugins {
    id("com.medioka.pokemon.android.feature")
}

android {
    namespace = "com.medioka.pokemon.features.home"
}

dependencies {
    implementation(projects.ui.common)
}
