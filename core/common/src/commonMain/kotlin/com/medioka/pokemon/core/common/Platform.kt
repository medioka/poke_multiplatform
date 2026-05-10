package com.medioka.pokemon.core.common

import io.ktor.client.HttpClient

interface Platform {
    fun getDeviceVersion(): String
    fun getHttpClient(): HttpClient
    fun isDebugMode(): Boolean
}

expect fun getPlatform(): Platform