package com.medioka.pokemon.features.pokedex.data.remote.model

import com.medioka.pokemon.features.pokedex.domain.model.PokemonInfo
import com.medioka.pokemon.orDefault
import com.medioka.pokemon.orZero
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PokemonInfoResponse(
    @SerialName(value = "id")
    val id: Int,
    @SerialName(value = "name") val name: String?,
    @SerialName(value = "height") val height: Int?,
    @SerialName(value = "weight") val weight: Int?,
    @SerialName(value = "base_experience") val experience: Int?,
    @SerialName(value = "types") val types: List<TypeResponse>?,
    @SerialName(value = "stats") val stats: List<StatsResponse>?,
) {
    @Serializable
    data class TypeResponse(
        @SerialName(value = "slot") val slot: Int?,
        @SerialName(value = "type") val type: Type?,
    ) {
        fun toDomain(): PokemonInfo.Types {
            return PokemonInfo.Types(
                slot = this.slot ?: 0,
                type = this.type?.toDomain().orDefault { PokemonInfo.Type() }
            )
        }
    }

    @Serializable
    data class StatsResponse(
        @SerialName(value = "base_stat") val baseStat: Int?,
        @SerialName(value = "effort") val effort: Int?,
        @SerialName(value = "stat") val stat: Stat?,
    ) {
        fun toDomain(): PokemonInfo.Stats {
            return PokemonInfo.Stats(
                baseStat = this.baseStat.orZero(),
                effort = this.effort.orZero(),
                stat = this.stat?.toDomain().orDefault { PokemonInfo.Stat() }
            )
        }

    }

    @Serializable
    data class Stat(
        @SerialName(value = "name") val name: String?,
    ) {
        fun toDomain(): PokemonInfo.Stat {
            return PokemonInfo.Stat(name = this.name.orEmpty())
        }
    }

    @Serializable
    data class Type(
        @SerialName(value = "name") val name: String?,
    ) {
        fun toDomain(): PokemonInfo.Type {
            return PokemonInfo.Type(name = this.name.orEmpty())
        }
    }

    fun toDomain(): PokemonInfo {
        return PokemonInfo(
            id = this.id,
            name = this.name?.replaceFirstChar { it.uppercase() }.orEmpty(),
            height = this.height ?: 0,
            weight = this.weight ?: 0,
            experience = this.experience ?: 0,
            types = this.types?.map { it.toDomain() }.orEmpty(),
            stats = this.stats?.map { it.toDomain() }.orEmpty()
        )
    }
}
