package api

import model.Pokemon

interface PokedexRepository {
    suspend fun getListOfPokemon(limit: Int, offset: Int): List<Pokemon>
}