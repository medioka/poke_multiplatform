package com.medioka.pokemon.features.pokedex.data.repository

import com.medioka.pokemon.core.network.NetworkResult
import com.medioka.pokemon.core.network.mapData
import com.medioka.pokemon.features.pokedex.data.remote.service.PokeDexService
import com.medioka.pokemon.features.pokedex.domain.model.Pokemon
import com.medioka.pokemon.features.pokedex.domain.model.PokemonInfo
import com.medioka.pokemon.features.pokedex.domain.repository.PokedexRepository
import kotlinx.coroutines.flow.Flow

class PokedexRepositoryImpl(private val pokeDexService: PokeDexService) : PokedexRepository {
    override suspend fun getPokemons(
        limit: Int,
        offset: Int
    ): NetworkResult<List<Pokemon>> {
        val result = pokeDexService.fetchPokemonList(limit, offset)
        return result.mapData { it.pokemons?.map { pokemon -> pokemon.toDomain() }.orEmpty() }
    }

    override suspend fun getPokemonInfo(name: String): NetworkResult<PokemonInfo> {
        val result = pokeDexService.fetchPokemonInfo(name)
        return result.mapData { it.toDomain() }
    }
}