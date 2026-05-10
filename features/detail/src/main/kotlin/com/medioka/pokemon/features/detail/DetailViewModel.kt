package com.medioka.pokemon.features.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medioka.pokemon.ui.common.UiState
import com.medioka.pokemon.ui.common.toUiState
import com.medioka.pokemon.core.model.Resource
import com.medioka.pokemon.features.pokedex.domain.model.PokemonInfo
import com.medioka.pokemon.features.pokedex.domain.usecase.GetPokemonInfoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DetailViewModel(
    private val getPokemonInfoUseCase: GetPokemonInfoUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<PokemonInfo>>(UiState.Idle)
    val uiState = _uiState.asStateFlow()

    fun getPokemonInfo(name: String) {
        viewModelScope.launch {
            _uiState.update { UiState.Loading }
            val result = getPokemonInfoUseCase(name = name)
            _uiState.update { result.toUiState() }
        }
    }
}
