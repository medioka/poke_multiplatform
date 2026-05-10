package com.medioka.pokemon.features.home.di

import api.PokedexRepository
import com.medioka.pokemon.features.home.HomeFeatureProvider
import com.medioka.pokemon.features.home.HomeFeatureProviderImpl
import com.medioka.pokemon.features.home.HomeViewModel
import data.remote.service.PokeDexService
import domain.repository.PokedexRepositoryImpl
import domain.usecase.GetPokemonsUseCase
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val homeModule = module {
    viewModelOf(::HomeViewModel)
    singleOf(::PokeDexService)
    singleOf(::PokedexRepositoryImpl) { bind<PokedexRepository>() }
    singleOf(::GetPokemonsUseCase)
    singleOf(::HomeFeatureProviderImpl) { bind<HomeFeatureProvider>() }
}