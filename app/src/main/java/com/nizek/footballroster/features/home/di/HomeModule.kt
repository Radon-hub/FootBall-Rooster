package com.nizek.footballroster.features.home.di

import com.nizek.footballroster.features.home.data.remote.repository.HomeRepository
import com.nizek.footballroster.features.home.domain.repository.HomeRepositoryImp
import com.nizek.footballroster.features.home.domain.usecase.GetPlayersListSortedUseCase
import com.nizek.footballroster.features.home.presentation.viewmodel.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val HomeModule = module {
    factory<HomeRepository> { HomeRepositoryImp(get(),get()) }
    factory { GetPlayersListSortedUseCase(get<HomeRepository>()::getPlayersPage) }
    viewModelOf (::HomeViewModel)
}