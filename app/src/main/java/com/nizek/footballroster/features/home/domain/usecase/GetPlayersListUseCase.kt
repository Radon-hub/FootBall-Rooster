package com.nizek.footballroster.features.home.domain.usecase

import com.nizek.footballroster.core.network.DataHolder
import com.nizek.footballroster.core.network.UseCase
import com.nizek.footballroster.features.home.domain.model.FakeDataEntity

fun interface GetPlayersListUseCase:suspend () -> DataHolder<List<FakeDataEntity>>, UseCase
