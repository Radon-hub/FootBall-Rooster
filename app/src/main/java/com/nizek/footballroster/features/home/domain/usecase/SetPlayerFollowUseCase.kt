package com.nizek.footballroster.features.home.domain.usecase

import com.nizek.footballroster.core.network.UseCase

fun interface SetPlayerFollowUseCase:suspend (String) -> Unit, UseCase