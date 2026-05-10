package com.medioka.pokemon.features.home.di

import com.medioka.pokemon.features.home.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module


val homeModule = module {
    viewModelOf(::HomeViewModel)
}
