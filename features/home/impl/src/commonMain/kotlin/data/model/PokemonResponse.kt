package data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class PokemonResponse(
    @SerialName("count") val count: Int?,
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: Int?,
    @SerialName("results") val pokemons: List<Pokemon>?
) {
    @Serializable
    internal data class Pokemon(
        @SerialName("name") val name: String?,
        @SerialName("url") val url: String?
    ) {
        fun toDomain(): model.Pokemon {
            return model.Pokemon(
                name = this.name.orEmpty(),
                url = this.url.orEmpty()
            )
        }
    }

}