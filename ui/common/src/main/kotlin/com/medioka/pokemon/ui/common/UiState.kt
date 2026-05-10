package com.medioka.pokemon.ui.common

import com.medioka.pokemon.core.model.Resource

sealed interface UiState<out T> {
    data object Idle : UiState<Nothing>
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String, val throwable: Throwable? = null) : UiState<Nothing>
}

fun <T> Resource<T>.toUiState(
    isEmpty: (T) -> Boolean = { false }
): UiState<T> {
    return when (this) {
        is Resource.Success -> {
            UiState.Success(data)
        }
        is Resource.Error -> {
            UiState.Error(message)
        }
    }
}
