package com.nizek.footballroster.core.di

import com.nizek.footballroster.core.network.ApiProviderDataSource
import org.koin.dsl.module

val KoinModules = module {
    factory<ApiProviderDataSource> { ApiProviderDataSource(get()) }
}

