package com.medioka.pokemon.features.home

import androidx.compose.runtime.Composable
import model.Pokemon

interface HomeFeatureProvider {
    @Composable
    fun HomeScreen(onPokemonClick: (Pokemon) -> Unit)
}