package com.nizek.footballroster.core.di

import androidx.room.Room
import com.nizek.footballroster.core.local.AppDatabase
import com.nizek.footballroster.features.home.data.local.repository.FollowRepository
import com.nizek.footballroster.features.home.data.remote.repository.HomeRepository
import com.nizek.footballroster.features.home.domain.usecase.GetPlayerIsFollowedUseCase
import com.nizek.footballroster.features.home.domain.usecase.GetPlayersListUseCase
import com.nizek.footballroster.features.home.domain.usecase.SetPlayerFollowUseCase
import com.nizek.footballroster.features.home.domain.usecase.SetPlayerUnFollowUseCase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val DatabaseModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "football_roster_database"
        ).build()
    }

    single { get<AppDatabase>().playerFollowDao() }
    single { FollowRepository(get()) }

    factory { GetPlayerIsFollowedUseCase(get<FollowRepository>()::isFollowed) }
    factory { SetPlayerFollowUseCase(get<FollowRepository>()::follow) }
    factory { SetPlayerUnFollowUseCase(get<FollowRepository>()::unfollow) }

}
