package com.medioka.pokemon.home.di

import com.medioka.pokemon.home.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module


internal val homeModule = module {
    viewModelOf(::HomeViewModel)
}