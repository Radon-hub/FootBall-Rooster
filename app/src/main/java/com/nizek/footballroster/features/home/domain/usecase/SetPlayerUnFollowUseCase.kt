package com.nizek.footballroster.features.home.domain.usecase

import com.nizek.footballroster.core.network.UseCase

fun interface SetPlayerUnFollowUseCase:suspend (String) -> Unit, UseCase