package com.medioka.pokemon.core.common

import io.ktor.client.HttpClient

class IOSPlatform: Platform {
    override fun getDeviceVersion(): String {
        TODO("Not yet implemented")
    }

    override fun getHttpClient(): HttpClient {
        TODO("Not yet implemented")
    }

    override fun isDebugMode(): Boolean {
        TODO("Not yet implemented")
    }
}

actual fun getPlatform(): Platform = IOSPlatform()