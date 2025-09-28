package com.nizek.footballroster

import android.app.Application
import com.nizek.footballroster.core.di.*
import com.nizek.footballroster.core.di.NetworkModules
import com.nizek.footballroster.features.home.di.HomeModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level


class FootballRosterApp: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@FootballRosterApp)
            modules(DatabaseModule,HomeModule,KoinModules,NetworkModules)
        }
    }
}