package com.medioka.pokemon.features.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medioka.pokemon.ui.common.UiState
import com.medioka.pokemon.ui.common.toUiState
import com.medioka.pokemon.features.pokedex.domain.model.Pokemon
import com.medioka.pokemon.features.pokedex.domain.usecase.GetPokemonsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getPokemonsUseCase: GetPokemonsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Pokemon>>>(UiState.Idle)
    val uiState = _uiState.asStateFlow()

    fun getPokemons() {
        if (uiState.value is UiState.Success) return

        viewModelScope.launch {
            _uiState.update { UiState.Loading }
            val result = getPokemonsUseCase(limit = 100, offset = 0)
            _uiState.update { result.toUiState { it.isEmpty() } }
        }
    }
}
