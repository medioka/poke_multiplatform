package com.medioka.pokemon.features.detail

import androidx.compose.runtime.Composable

class DetailFeatureProviderImpl : DetailFeatureProvider {
    @Composable
    override fun DetailScreen(pokemonName: String, onBackClick: () -> Unit) {
        DetailScreenContent(pokemonName = pokemonName, onBackClick = onBackClick)
    }
}