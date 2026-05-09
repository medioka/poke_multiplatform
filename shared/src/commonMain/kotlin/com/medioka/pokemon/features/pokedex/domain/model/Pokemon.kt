package com.medioka.pokemon.features.pokedex.domain.model

data class Pokemon(
    val name: String = "",
    val url: String = ""
) {
    fun isDefaultValue(): Boolean {
        return this == Pokemon()
    }
}
