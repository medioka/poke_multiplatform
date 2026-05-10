package com.medioka.pokemon.core.common

import android.content.Context
import android.os.Build
import com.chuckerteam.chucker.api.Chucker
import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.medioka.pokemon.core.common.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class AndroidPlatform : Platform, KoinComponent {

    private val context: Context by inject()

    override fun getDeviceVersion(): String {
        return Build.VERSION.SDK_INT.toString()
    }

    override fun getHttpClient(): HttpClient {
        return HttpClient(OkHttp) {
            engine {
                config {
                    followRedirects(true)
                }
                if (isDebugMode()) {
                    addInterceptor(ChuckerInterceptor(context))
                }
            }
        }
    }

    override fun isDebugMode(): Boolean {
        return BuildConfig.DEBUG
    }
}

actual fun getPlatform(): Platform = AndroidPlatform()