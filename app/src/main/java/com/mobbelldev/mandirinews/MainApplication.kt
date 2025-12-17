package com.mobbelldev.mandirinews

import android.app.Application
import com.mobbelldev.mandirinews.di.domainModule
import com.mobbelldev.mandirinews.di.networkModule
import com.mobbelldev.mandirinews.di.presentationModule
import com.mobbelldev.mandirinews.di.repositoryModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            // Reference Android context
            androidContext(this@MainApplication)
            // Load modules
            modules(
                networkModule,
                repositoryModule,
                domainModule,
                presentationModule
            )
        }
    }
}