package com.medioka.pokemon.features.pokedex.domain.usecase

import com.medioka.pokemon.core.model.Resource
import com.medioka.pokemon.core.network.mapToResource
import com.medioka.pokemon.features.pokedex.domain.model.Pokemon
import com.medioka.pokemon.features.pokedex.domain.repository.PokedexRepository

class GetPokemonsUseCase(private val pokeDexRepository: PokedexRepository) {
    suspend operator fun invoke(limit: Int, offset: Int): Resource<List<Pokemon>> {
        val result = pokeDexRepository.getPokemons(limit, offset)
        return result.mapToResource()
    }
}