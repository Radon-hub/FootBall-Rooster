package com.nizek.footballroster.core.di

import android.content.Context
import com.nizek.footballroster.core.network.KtorService
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module
import com.nizek.footballroster.R
import io.ktor.http.ContentType

val NetworkModules = module {
    // Provide HttpClient
    single<HttpClientEngine> { OkHttp.create() }
    single { KtorService(get()) }
}