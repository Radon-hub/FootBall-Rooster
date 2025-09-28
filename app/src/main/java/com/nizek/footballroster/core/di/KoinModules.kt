package com.nizek.footballroster.core.di

import com.nizek.footballroster.features.home.data.remote.repository.HomeRepository
import com.nizek.footballroster.features.home.domain.repository.HomeRepositoryImp
import com.nizek.footballroster.features.home.domain.usecase.GetPlayersListSortedUseCase
import com.nizek.footballroster.features.home.domain.usecase.GetPlayersListUseCase
import com.nizek.footballroster.features.home.presentation.viewmodel.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val KoinModules = module {
    viewModelOf (::HomeViewModel)
    factory<HomeRepository> { HomeRepositoryImp(get(),get()) }
    factory { GetPlayersListUseCase(get<HomeRepository>()::getPlayersList) }
    factory { GetPlayersListSortedUseCase(get<HomeRepository>()::getPlayersPage) }
}

