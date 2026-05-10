package com.medioka.pokemon.core.common

sealed interface DomainResult<out T> {
    data class Success<T>(val data: T) : DomainResult<T>
    sealed interface Failure : DomainResult<Nothing> {
        data class Api(val message: String, val code: Int) : Failure
        data class Client(val message: String) : Failure
    }
}