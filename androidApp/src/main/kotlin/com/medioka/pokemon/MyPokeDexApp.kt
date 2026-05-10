package com.medioka.pokemon

import android.app.Application
import com.medioka.pokemon.di.initKoin
import com.medioka.pokemon.home.di.homeModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.logger.Level

class MyPokeDexApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@MyPokeDexApp)
            androidLogger(Level.NONE)
            modules(homeModule)
        }
    }
}