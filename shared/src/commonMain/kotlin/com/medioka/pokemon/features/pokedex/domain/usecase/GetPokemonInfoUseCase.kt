package com.medioka.pokemon.features.pokedex.domain.usecase

import com.medioka.pokemon.core.model.Resource
import com.medioka.pokemon.core.network.mapToResource
import com.medioka.pokemon.features.pokedex.domain.model.PokemonInfo
import com.medioka.pokemon.features.pokedex.domain.repository.PokedexRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetPokemonInfoUseCase(private val pokeDexRepository: PokedexRepository) {
    operator fun invoke(name: String): Flow<Resource<PokemonInfo>> {
        return flow {
            val result = pokeDexRepository.getPokemonInfo(name)
            emit(result.mapToResource())
        }
    }
}