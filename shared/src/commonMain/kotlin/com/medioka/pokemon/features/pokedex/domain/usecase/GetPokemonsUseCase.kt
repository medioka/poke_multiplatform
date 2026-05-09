package com.medioka.pokemon.features.pokedex.domain.usecase

import com.medioka.pokemon.core.model.Resource
import com.medioka.pokemon.core.network.mapToResource
import com.medioka.pokemon.features.pokedex.domain.model.Pokemon
import com.medioka.pokemon.features.pokedex.domain.repository.PokedexRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetPokemonsUseCase(private val pokeDexRepository: PokedexRepository) {
    operator fun invoke(limit: Int, offset: Int): Flow<Resource<List<Pokemon>>> {
        return flow {
            val result = pokeDexRepository.getPokemons(limit, offset)
            emit(result.mapToResource())
        }
    }
}