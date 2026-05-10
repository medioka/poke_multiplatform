package com.medioka.pokemon.features.detail.di

import com.medioka.pokemon.features.detail.DetailViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val detailModule = module {
    viewModelOf(::DetailViewModel)
}
