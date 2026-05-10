package com.medioka.pokemon.features.pokedex.domain.usecase

import com.medioka.pokemon.core.model.Resource
import com.medioka.pokemon.core.network.mapToResource
import com.medioka.pokemon.features.pokedex.domain.model.PokemonInfo
import com.medioka.pokemon.features.pokedex.domain.repository.PokedexRepository

class GetPokemonInfoUseCase(private val pokeDexRepository: PokedexRepository) {
    suspend operator fun invoke(name: String): Resource<PokemonInfo> {
        val result = pokeDexRepository.getPokemonInfo(name)
        return result.mapToResource()
    }
}