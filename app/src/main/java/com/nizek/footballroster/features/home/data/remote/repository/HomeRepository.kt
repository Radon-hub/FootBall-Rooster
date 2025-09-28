package com.nizek.footballroster.features.home.data.remote.repository

import com.nizek.footballroster.core.network.DataHolder
import com.nizek.footballroster.features.home.data.remote.model.SortType
import com.nizek.footballroster.features.home.domain.model.FakeDataEntity
import com.nizek.footballroster.features.home.domain.model.PlayerEntity

interface HomeRepository {
    suspend fun getPlayersList(): DataHolder<List<FakeDataEntity>>
    suspend fun getPlayersPage(sortType: SortType, page: Int, pageSize: Int): DataHolder<List<PlayerEntity>>
}