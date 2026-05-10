package com.medioka.pokemon.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.medioka.pokemon.common.UiState
import com.medioka.pokemon.features.pokedex.domain.model.Pokemon

@Composable
fun HomeContent(
    modifier: Modifier = Modifier,
    onGetPokemonClick: () -> Unit,
    uiState: UiState<List<Pokemon>>
) {
    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.primaryContainer)
            .safeContentPadding()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Button(onClick = onGetPokemonClick) {
            Text("click me to get pokemon!")
        }

        SelectionContainer {
            Text(
                text = when (uiState) {
                    is UiState.Success -> uiState.data.toString()
                    is UiState.Error -> "Error: ${uiState.message}"
                    is UiState.Idle -> "Idle"
                    is UiState.Loading -> "Loading"
                }
            )
        }
    }
}

@Preview
@Composable
fun HomeContentPreview(modifier: Modifier = Modifier) {
    HomeContent(
        onGetPokemonClick = {},
        uiState = UiState.Idle
    )
}