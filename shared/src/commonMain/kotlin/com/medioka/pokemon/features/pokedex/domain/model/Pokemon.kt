package com.medioka.pokemon.features.pokedex.domain.model

data class Pokemon(
    val name: String = "",
    val url: String = ""
) {
    val id: Int
        get() = try {
            url.split("/").filter { it.isNotEmpty() }.last().toInt()
        } catch (e: Exception) {
            0
        }

    val imageUrl: String
        get() = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"

    fun isDefaultValue(): Boolean {
        return this == Pokemon()
    }
}
