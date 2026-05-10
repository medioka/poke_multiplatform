package com.medioka.pokemon.core.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.URLProtocol
import io.ktor.http.appendPathSegments
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun setupHttpClient(
    httpClient: HttpClient,
    isDebugMode: Boolean,
): HttpClient {
    return httpClient.config {
        expectSuccess = true

        install(ContentNegotiation) { json(setupJson()) }
        if (isDebugMode) {
            install(Logging) {
                level = LogLevel.ALL
                logger = Logger.DEFAULT
            }
        }

        defaultRequest {
            host = NetworkConstant.POKE_HOST
            url {
                protocol = URLProtocol.HTTPS
                appendPathSegments(NetworkConstant.SEGMENT)
            }
        }

        install(HttpTimeout) {
            requestTimeoutMillis = 5_000
            connectTimeoutMillis = 10_000
            socketTimeoutMillis = 5_000
        }
    }
}

private fun setupJson(): Json {
    return Json {
        isLenient = true
        ignoreUnknownKeys = true
        prettyPrint = true
        useAlternativeNames = false
    }
}