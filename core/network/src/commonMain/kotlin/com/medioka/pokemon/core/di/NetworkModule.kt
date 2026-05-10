package com.medioka.pokemon.core.di

import com.medioka.pokemon.core.common.getPlatform
import com.medioka.pokemon.core.network.setupHttpClient
import io.ktor.client.HttpClient
import org.koin.dsl.module

val clientModule = module {
    single<HttpClient> {
        setupHttpClient(
            httpClient = getPlatform().getHttpClient(),
            isDebugMode = getPlatform().isDebugMode()
        )
    }
}