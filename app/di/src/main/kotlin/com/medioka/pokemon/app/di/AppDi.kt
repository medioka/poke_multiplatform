package com.medioka.pokemon.app.di

import com.medioka.pokemon.core.di.clientModule
import com.medioka.pokemon.features.detail.di.detailModule
import com.medioka.pokemon.features.home.di.homeModule
import org.koin.core.module.Module

val appModules: List<Module> = listOf(clientModule, homeModule, detailModule)