package com.medioka.pokemon.core.network

import com.medioka.pokemon.core.model.Resource
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse

suspend inline fun <reified T> safeApiCall(
    call: () -> HttpResponse
): NetworkResult<T> {
    return try {
        val response = call()
        val statusCode = response.status.value

        when (statusCode) {
            in 200..399 -> {
                val data = response.body<T>()
                NetworkResult.Success(data, statusCode)
            }

            else -> {
                NetworkResult.Failure.ApiError(statusCode, response.status.description)
            }
        }
    } catch (e: Exception) {
        NetworkResult.Failure.ClientError(e)
    }
}

fun <T> NetworkResult<T>.mapToResource(): Resource<T> {
    return when (this) {
        is NetworkResult.Success<T> -> Resource.Success(data)

        is NetworkResult.Failure.ApiError -> {
            Resource.Error("code: $code, errMsg: $message")
        }

        is NetworkResult.Failure.ClientError -> {
            Resource.Error("Client Error: ${exception.message}")
        }
    }
}

fun <T, R> NetworkResult<T>.mapData(transform: (T) -> R): NetworkResult<R> {
    return when (this) {
        is NetworkResult.Success -> NetworkResult.Success(transform(data), code)
        is NetworkResult.Failure.ApiError -> NetworkResult.Failure.ApiError(code, message)
        is NetworkResult.Failure.ClientError -> NetworkResult.Failure.ClientError(exception)
    }
}

