plugins {
    id("com.medioka.pokemon.android.ui")
}

android {
    namespace = "com.medioka.pokemon.ui.common"
}

dependencies {
    implementation(projects.shared)
}
