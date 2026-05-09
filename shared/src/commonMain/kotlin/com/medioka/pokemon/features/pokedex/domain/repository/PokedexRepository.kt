package com.medioka.pokemon.features.pokedex.domain.repository

import com.medioka.pokemon.core.network.NetworkResult
import com.medioka.pokemon.features.pokedex.domain.model.Pokemon
import com.medioka.pokemon.features.pokedex.domain.model.PokemonInfo

interface PokedexRepository {
    suspend fun getPokemons(limit: Int, offset: Int): NetworkResult<List<Pokemon>>

    suspend fun getPokemonInfo(name: String): NetworkResult<PokemonInfo>
}