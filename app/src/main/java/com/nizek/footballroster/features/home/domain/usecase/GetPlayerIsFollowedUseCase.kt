package com.nizek.footballroster.features.home.domain.usecase

import com.nizek.footballroster.core.network.DataHolder
import com.nizek.footballroster.core.network.UseCase
import com.nizek.footballroster.features.home.data.remote.model.SortType
import com.nizek.footballroster.features.home.domain.model.PlayerEntity

fun interface GetPlayerIsFollowedUseCase:suspend (String) -> Boolean, UseCase