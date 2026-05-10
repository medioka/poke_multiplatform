package com.medioka.pokemon.features.pokedex.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PokemonResponse(
    @SerialName("count") val count: Int?,
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: Int?,
    @SerialName("results") val pokemons: List<Pokemon>?
) {
    @Serializable
    data class Pokemon(
        @SerialName("name") val name: String?,
        @SerialName("url") val url: String?
    ) {
        fun toDomain(): com.medioka.pokemon.features.pokedex.domain.model.Pokemon {
            return com.medioka.pokemon.features.pokedex.domain.model.Pokemon(
                name = this.name.orEmpty(),
                url = this.url.orEmpty()
            )
        }
    }

}