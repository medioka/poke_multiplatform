package com.medioka.pokemon.features.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medioka.pokemon.core.ui.common.UiState
import domain.usecase.GetPokemonsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import model.Pokemon

class HomeViewModel(
    private val getPokemonsUseCase: GetPokemonsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Pokemon>>>(UiState.Idle)
    val uiState = _uiState.asStateFlow()

    fun getPokemons() {
        if (uiState.value is UiState.Success) return

        viewModelScope.launch {
            runCatching {
                _uiState.update { UiState.Loading }
                getPokemonsUseCase(limit = 100, offset = 0)
            }.onFailure { e ->
                _uiState.update { UiState.Error(e.message.orEmpty()) }
            }.onSuccess { res ->
                _uiState.update { UiState.Success(res) }
            }
        }
    }
}
