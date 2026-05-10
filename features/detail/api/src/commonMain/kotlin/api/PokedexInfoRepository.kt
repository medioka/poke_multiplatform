package api

import model.PokemonInfo

interface PokedexInfoRepository {
    suspend fun getPokemonInfo(name: String): PokemonInfo
}