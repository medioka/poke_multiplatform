package com.medioka.pokemon.features.detail.di

import api.PokedexInfoRepository
import com.medioka.pokemon.features.detail.DetailFeatureProvider
import com.medioka.pokemon.features.detail.DetailFeatureProviderImpl
import com.medioka.pokemon.features.detail.DetailViewModel
import data.service.PokedexInfoService
import domain.repository.PokedexInfoRepositoryImpl
import domain.usecase.GetPokemonInfoUseCase
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val detailModule = module {
    viewModelOf(::DetailViewModel)
    singleOf(::PokedexInfoService)
    singleOf(::PokedexInfoRepositoryImpl) { bind<PokedexInfoRepository>() }
    singleOf(::GetPokemonInfoUseCase)
    singleOf(::DetailFeatureProviderImpl) { bind<DetailFeatureProvider>() }
}