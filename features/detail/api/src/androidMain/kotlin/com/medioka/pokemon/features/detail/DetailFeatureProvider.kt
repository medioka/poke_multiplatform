package com.medioka.pokemon.features.detail

import androidx.compose.runtime.Composable

interface DetailFeatureProvider {
    @Composable
    fun DetailScreen(pokemonName: String, onBackClick: () -> Unit)
}