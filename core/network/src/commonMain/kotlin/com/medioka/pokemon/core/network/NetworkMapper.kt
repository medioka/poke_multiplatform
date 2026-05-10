package com.medioka.pokemon.core.network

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

fun <T, R> NetworkResult<T>.mapData(transform: (T) -> R): R {
    return when (this) {
        is NetworkResult.Success -> transform(data)
        is NetworkResult.Failure.ApiError -> throw NetworkException.ApiFailure(
            code = code,
            message = message
        )
        is NetworkResult.Failure.ClientError -> throw NetworkException.ClientFailure(
            message = exception.message,
            cause = exception
        )
    }
}


/**
 * Base domain exception for network/data operations.
 */
sealed class NetworkException(
    override val message: String?,
    override val cause: Throwable? = null
) : Exception(message, cause) {

    class ApiFailure(
        val code: Int? = null,
        override val message: String?,
        override val cause: Throwable? = null
    ) : NetworkException(message, cause)

    class ClientFailure(
        override val message: String?,
        override val cause: Throwable? = null
    ) : NetworkException(message, cause)
}