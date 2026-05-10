package data.service

import com.medioka.pokemon.core.network.NetworkResult
import com.medioka.pokemon.core.network.safeApiCall
import data.model.PokemonInfoResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.get

internal class PokedexInfoService(private val httpClient: HttpClient) {
    internal suspend fun fetchPokemonInfo(name: String): NetworkResult<PokemonInfoResponse> {
        return safeApiCall {
            httpClient.get("pokemon/$name")
        }
    }
}