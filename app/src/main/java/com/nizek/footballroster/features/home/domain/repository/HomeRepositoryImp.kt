package com.nizek.footballroster.features.home.domain.repository

import android.content.Context
import com.nizek.footballroster.R
import com.nizek.footballroster.core.network.DataHolder
import com.nizek.footballroster.core.network.KtorService
import com.nizek.footballroster.core.network.MetaEntity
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
    private val context: Context
) : HomeRepository {


    private var cachedList: List<FakeDataEntity> = emptyList()
    private var cachedPlayers: List<PlayerEntity>? = null

    override suspend fun getPlayersList(): DataHolder<List<FakeDataEntity>> {
        //       TODO: We replace this for mock data entries\

//        return safeApiCall<FakeDataEntity> {
//            ktorService.client {
//                get("v1/get-players")
//            }
//        }

        // TODO : Mock data list to json
        val json = context.resources.openRawResource(R.raw.data)
            .bufferedReader().use { it.readText() }

        delay(3000)

        return safeApiCall<List<FakeDataResponse>>(json).mapIfSuccess {
            cachedList = it.map { data ->
                data.map()
            }
            cachedPlayers = cachedList.flatMap { it.players }
            cachedList
        }
    }

    override suspend fun getPlayersPage(
        sortType: SortType,
        page: Int,
        pageSize: Int
    ): DataHolder<List<PlayerEntity>> {


        if (cachedList.isEmpty()) {
            getPlayersList() // load JSON once
        }

        val sorted = when (sortType) {
            SortType.GOALS -> cachedPlayers?.sortedByDescending { it.totalGoal }
            SortType.RANK -> cachedPlayers?.sortedBy { it.team.rank }
            SortType.NONE -> cachedPlayers
        }


        delay(1500) // optional, removes instant full load
        sorted?.let {
            val fromIndex = (page - 1) * pageSize
            val toIndex = minOf(fromIndex + pageSize, sorted.size)

            return if (fromIndex < sorted.size) {
                DataHolder.Success(sorted.subList(fromIndex, toIndex),null)
            } else {
                DataHolder.Success(emptyList<PlayerEntity>(),null)
            }
        } ?: run {
            return DataHolder.Error(0, MetaEntity("There is no data to show !",null))
        }


    }





}