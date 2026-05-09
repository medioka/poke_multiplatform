package com.medioka.pokemon.features.pokedex.data.di

import com.medioka.pokemon.features.pokedex.data.remote.service.PokeDexClient
import com.medioka.pokemon.features.pokedex.data.remote.service.PokeDexService
import com.medioka.pokemon.features.pokedex.data.repository.PokedexRepositoryImpl
import com.medioka.pokemon.features.pokedex.domain.repository.PokedexRepository
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val pokeDexDataModule = module {
    singleOf(::PokeDexClient) { bind<PokeDexService>() }
    singleOf(::PokedexRepositoryImpl) { bind<PokedexRepository>() }
}