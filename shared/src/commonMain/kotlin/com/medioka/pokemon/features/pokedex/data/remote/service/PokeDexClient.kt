package com.medioka.pokemon.features.pokedex.data.remote.service

import com.medioka.pokemon.core.network.NetworkResult
import com.medioka.pokemon.core.network.safeApiCall
import com.medioka.pokemon.features.pokedex.data.remote.model.PokemonInfoResponse
import com.medioka.pokemon.features.pokedex.data.remote.model.PokemonResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class PokeDexClient(private val httpClient: HttpClient) : PokeDexService {
    override suspend fun fetchPokemonList(
        limit: Int,
        offset: Int
    ): NetworkResult<PokemonResponse> {
        return safeApiCall {
            httpClient.get("pokemon") {
                parameter("limit", limit)
                parameter("offset", offset)
            }
        }
    }

    override suspend fun fetchPokemonInfo(name: String): NetworkResult<PokemonInfoResponse> {
        return safeApiCall {
            httpClient.get("pokemon/$name")
        }
    }
}