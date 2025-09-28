package com.nizek.footballroster.core.di

import com.nizek.footballroster.core.network.KtorService
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.dsl.module

val NetworkModules = module {
    // Provide HttpClient
    single<HttpClientEngine> { OkHttp.create() }
    single { KtorService(get()) }
}