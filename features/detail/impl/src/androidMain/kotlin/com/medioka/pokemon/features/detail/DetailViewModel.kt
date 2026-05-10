package com.medioka.pokemon.features.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medioka.pokemon.core.ui.common.UiState
import domain.usecase.GetPokemonInfoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import model.PokemonInfo

class DetailViewModel(
    private val getPokemonInfoUseCase: GetPokemonInfoUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<PokemonInfo>>(UiState.Idle)
    val uiState = _uiState.asStateFlow()

    fun getPokemonInfo(name: String) {
        viewModelScope.launch {
            runCatching {
                _uiState.update { UiState.Loading }
                getPokemonInfoUseCase.invoke(name)
            }.onFailure { e ->
                _uiState.update { UiState.Error(e.message.orEmpty()) }
            }.onSuccess { res ->
                _uiState.update { UiState.Success(res) }
            }
        }
    }
}
