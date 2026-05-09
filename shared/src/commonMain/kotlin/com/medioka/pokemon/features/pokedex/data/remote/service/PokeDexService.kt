package com.medioka.pokemon.features.pokedex.data.remote.service

import com.medioka.pokemon.core.network.NetworkResult
import com.medioka.pokemon.features.pokedex.data.remote.model.PokemonInfoResponse
import com.medioka.pokemon.features.pokedex.data.remote.model.PokemonResponse

interface PokeDexService {

    suspend fun fetchPokemonList(
        limit: Int,
        offset: Int
    ): NetworkResult<PokemonResponse>

    suspend fun fetchPokemonInfo(name: String): NetworkResult<PokemonInfoResponse>
}
