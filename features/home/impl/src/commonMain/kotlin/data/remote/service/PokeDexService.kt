package data.remote.service

import com.medioka.pokemon.core.network.NetworkResult
import com.medioka.pokemon.core.network.safeApiCall
import data.model.PokemonResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class PokeDexService(private val httpClient: HttpClient) {
    internal suspend fun fetchPokemonList(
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
}