package com.maged_nan.devshelf

import android.app.Application
import com.maged_nan.devshelf.di.dataBaseModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class BaseApp: Application() {

    override fun onCreate() {
        startKoin {
            androidContext(this@BaseApp)
            modules(dataBaseModule)
        }
        super.onCreate()
    }
}