package com.medioka.pokemon.core.network

sealed interface NetworkResult<out T> {
    data class Success<T>(val data: T, val code: Int) : NetworkResult<T>

    sealed interface Failure<T> {

        data class ApiError(val code: Int, val message: String) : NetworkResult<Nothing>

        data class ClientError(val exception: Throwable) : NetworkResult<Nothing>
    }
}
