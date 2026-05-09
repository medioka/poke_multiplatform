package com.medioka.pokemon.di

import com.medioka.pokemon.core.di.clientModule
import com.medioka.pokemon.features.pokedex.data.di.pokeDexDataModule
import com.medioka.pokemon.features.pokedex.domain.di.pokeDexDomainModule
import org.koin.core.Koin
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

private var koinRef: Koin? = null


fun initKoin(appDeclaration: KoinAppDeclaration = {}) =
    startKoin {
        appDeclaration()
        modules(commonModules)
    }

val commonModules = listOf(
    clientModule,
    pokeDexDataModule,
    pokeDexDomainModule
)