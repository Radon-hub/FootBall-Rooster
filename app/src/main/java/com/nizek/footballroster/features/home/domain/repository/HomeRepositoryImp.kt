package com.nizek.footballroster.features.home.domain.repository

import android.content.Context
import com.nizek.footballroster.R
import com.nizek.footballroster.core.network.ApiProviderDataSource
import com.nizek.footballroster.core.network.DataHolder
import com.nizek.footballroster.core.network.KtorService
import com.nizek.footballroster.core.network.MetaEntity
import com.nizek.footballroster.core.network.doOnSuccess
import com.nizek.footballroster.core.network.mapIfSuccess
import com.nizek.footballroster.core.network.safeApiCall
import com.nizek.footballroster.features.home.data.remote.mapper.map
import com.nizek.footballroster.features.home.data.remote.model.FakeDataResponse
import com.nizek.footballroster.features.home.data.remote.model.SortType
import com.nizek.footballroster.features.home.data.remote.repository.HomeRepository
import com.nizek.footballroster.features.home.domain.model.FakeDataEntity
import com.nizek.footballroster.features.home.domain.model.PlayerEntity
import kotlinx.coroutines.delay
import kotlin.collections.map

class HomeRepositoryImp(
    private val ktorService: KtorService,
    private val apiProviderDataSource: ApiProviderDataSource,
) : HomeRepository {


    override suspend fun getPlayersPage(
        sortType: SortType,
        page: Int,
        pageSize: Int
    ): DataHolder<List<PlayerEntity>> {


        val response = safeApiCall<List<FakeDataResponse>>(apiProviderDataSource.callGetPlayers()).mapIfSuccess {
            it.map { data ->
                data.map()
            }
        }

        return when(response) {
            is DataHolder.Success -> {
                val responseList = response.data.flatMap { it.players }

                val sorted = when (sortType) {
                    SortType.GOALS -> responseList.sortedByDescending { it.totalGoal }
                    SortType.RANK -> responseList.sortedBy { it.team.rank }
                    SortType.NONE -> responseList
                }


                delay(1500) // optional, removes instant full load

                sorted.let {
                    val fromIndex = (page - 1) * pageSize
                    val toIndex = minOf(fromIndex + pageSize, sorted.size)

                    return if (fromIndex < sorted.size) {
                        DataHolder.Success(sorted.subList(fromIndex, toIndex),null)
                    } else {
                        DataHolder.Success(emptyList<PlayerEntity>(),null)
                    }
                }
            }
            is DataHolder.Error -> {
                response
            }
        }


    }





}