package com.medioka.pokemon.features.pokedex.domain.di

import com.medioka.pokemon.features.pokedex.domain.usecase.GetPokemonInfoUseCase
import com.medioka.pokemon.features.pokedex.domain.usecase.GetPokemonsUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val pokeDexDomainModule = module {
    singleOf(::GetPokemonsUseCase)
    singleOf(::GetPokemonInfoUseCase)
}