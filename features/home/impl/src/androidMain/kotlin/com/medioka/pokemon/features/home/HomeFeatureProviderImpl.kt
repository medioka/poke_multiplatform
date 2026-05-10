package com.medioka.pokemon.features.home

import androidx.compose.runtime.Composable
import model.Pokemon

class HomeFeatureProviderImpl : HomeFeatureProvider {
    @Composable
    override fun HomeScreen(onPokemonClick: (Pokemon) -> Unit) {
        HomeScreenContent(onPokemonClick = onPokemonClick)
    }
}