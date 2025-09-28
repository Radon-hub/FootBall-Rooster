package com.nizek.footballroster.features.home.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nizek.footballroster.core.network.doOnError
import com.nizek.footballroster.core.network.doOnSuccess
import com.nizek.footballroster.features.home.data.local.repository.FollowRepository
import com.nizek.footballroster.features.home.data.remote.model.SortType
import com.nizek.footballroster.features.home.domain.model.PaginationEntity
import com.nizek.footballroster.features.home.domain.model.PlayerEntity
import com.nizek.footballroster.features.home.domain.usecase.GetPlayerIsFollowedUseCase
import com.nizek.footballroster.features.home.domain.usecase.GetPlayersListSortedUseCase
import com.nizek.footballroster.features.home.domain.usecase.GetPlayersListUseCase
import com.nizek.footballroster.features.home.domain.usecase.SetPlayerFollowUseCase
import com.nizek.footballroster.features.home.domain.usecase.SetPlayerUnFollowUseCase
import com.nizek.footballroster.features.home.presentation.intent.HomeEvents
import com.nizek.footballroster.features.home.presentation.intent.HomeScreenState
import com.nizek.footballroster.features.ui.share.UIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getPlayersListUseCase: GetPlayersListUseCase,
    private val getPlayerIsFollowedUseCase: GetPlayerIsFollowedUseCase,
    private val setPlayerFollowUseCase: SetPlayerFollowUseCase,
    private val setPlayerUnFollowUseCase: SetPlayerUnFollowUseCase,
//    private val followRepository: FollowRepository,
    private val getPlayersListSortedUseCase: GetPlayersListSortedUseCase,
): ViewModel() {


//    private val data = MutableStateFlow<List<FakeDataEntity>?>(null)
    private val dataSorted = MutableStateFlow<List<PlayerEntity>?>(null)

    private val state = MutableStateFlow(HomeScreenState())
    val homeState = state.asStateFlow()



    private fun onShow(){
        viewModelScope.launch {
            state.value = state.value.copy(
                showSheet = true,
                playersData = state.value.playersData,
                selectedPlayer = state.value.selectedPlayer,
                isFollowed = state.value.isFollowed,
                category = state.value.category,
                listUiState = state.value.listUiState,
                paginationEntity = state.value.paginationEntity
            )
        }
    }

    private fun onDismiss(){
        viewModelScope.launch {
            state.value = state.value.copy(
                showSheet = false,
                playersData = state.value.playersData,
                isFollowed = state.value.isFollowed,
                selectedPlayer = state.value.selectedPlayer,
                listUiState = state.value.listUiState,
                category = state.value.category,
                paginationEntity = state.value.paginationEntity
            )
        }
    }

    private fun setSelectedPlayer(player: PlayerEntity){
        viewModelScope.launch {

            val isFollowed = isFollowed(player)

            state.value = state.value.copy(
                showSheet = state.value.showSheet,
                playersData = state.value.playersData,
                selectedPlayer = player,
                isFollowed = isFollowed,
                listUiState = state.value.listUiState,
                category = state.value.category,
                paginationEntity = state.value.paginationEntity
            )
        }
    }

    private fun setSelectedCategory(cat: String){
        viewModelScope.launch {
            state.value = state.value.copy(
                showSheet = state.value.showSheet,
                playersData = state.value.playersData,
                selectedPlayer = state.value.selectedPlayer,
                isFollowed = state.value.isFollowed,
                listUiState = state.value.listUiState,
                category = cat,
                paginationEntity = state.value.paginationEntity
            )
        }
    }

    private fun setSelectedSort(sort: SortType){
        viewModelScope.launch {
            state.value = state.value.copy(
                showSheet = false,
                playersData = null,
                selectedPlayer = null,
                isFollowed = state.value.isFollowed,
                listUiState = state.value.listUiState,
                category = state.value.category,
                paginationEntity = PaginationEntity(
                    currentPage = 1,
                    pageSize = 20,
                    currentSort = sort
                )
            )
            fetchDataWithPaginationAndSort(state.value.paginationEntity.currentSort,1,20)

        }
    }

    private suspend fun isFollowed(player: PlayerEntity): Boolean {
        return getPlayerIsFollowedUseCase.invoke(player.name)
    }

    private fun toggleFollow(player: PlayerEntity) {
        viewModelScope.launch {
            val currentlyFollowed = getPlayerIsFollowedUseCase(player.name)
            if (currentlyFollowed) {
                setPlayerUnFollowUseCase(player.name)
                setIsFollowed(false)
            }
            else {
                setPlayerFollowUseCase(player.name)
                setIsFollowed(true)
            }
        }
    }

    private fun setIsFollowed(value: Boolean){
        state.value = state.value.copy(
            isFollowed = value
        )
    }

    fun onEvent(event: HomeEvents) {
        when (event) {
            is HomeEvents.OnItemClick -> {
                setSelectedPlayer(event.item)
            }
            is HomeEvents.OnDismiss -> {
                onDismiss()
            }
            is HomeEvents.OnShow -> {
                onShow()
            }
            is HomeEvents.OnCategoryClick -> {
                setSelectedCategory(event.cat)
            }
            is HomeEvents.OnSortClick -> {
                setSelectedSort(event.sort)
            }
            is HomeEvents.OnLoadMore -> {
                loadNextPage()
            }
            is HomeEvents.OnFollowToggle -> {
                toggleFollow(event.player)
            }
        }
    }

    init {
//        fetchData()
        fetchDataWithPaginationAndSort(state.value.paginationEntity.currentSort,1,20)
    }


    private fun loadNextPage() {
        if (state.value.listUiState == UIState.Fetching(true)) return

        viewModelScope.launch {
            setIsLoading(true)
            val pagination = state.value.paginationEntity

            getPlayersListSortedUseCase.invoke(
                pagination.currentSort,
                pagination.currentPage + 1,
                pagination.pageSize
            ).doOnSuccess {

                val newData = it

                dataSorted.update { (it ?: emptyList()) + newData }

                state.value = state.value.copy(
                    showSheet = state.value.showSheet,
                    playersData = dataSorted.value,
                    listUiState = state.value.listUiState,
                    isFollowed = state.value.isFollowed,
                    selectedPlayer = state.value.selectedPlayer,
                    category = state.value.category,
                    paginationEntity = PaginationEntity(
                        currentPage = pagination.currentPage + 1,
                        pageSize = pagination.pageSize,
                        currentSort = pagination.currentSort
                    )
                )

                setIsLoading(false)
            }.doOnError {
                setIsLoading(false)

            }


        }
    }

    private fun setIsLoading(value:Boolean){
        state.value = state.value.copy(
            listUiState = UIState.Fetching(value),
        )

    }

    private fun fetchDataWithPaginationAndSort(
        sortType: SortType,
        page: Int,
        pageSize: Int
    ){
        if (state.value.listUiState == UIState.Fetching(true)) return

        viewModelScope.launch {

            setIsLoading(true)

            getPlayersListSortedUseCase.invoke(
                sortType,
                page,
                pageSize
            )
                .doOnSuccess {

                    dataSorted.value = it

                    state.value = state.value.copy(
                        showSheet = false,
                        playersData = it,
                        listUiState = state.value.listUiState,
                        isFollowed = state.value.isFollowed,
                        selectedPlayer = null,
                        category = "",
                        paginationEntity = PaginationEntity(
                            currentPage = page,
                            pageSize = pageSize,
                            currentSort = sortType
                        )
                    )

                    Log.e("Thisismydata",it.toString())

                    setIsLoading(false)

                }
                .doOnError {
                    setIsLoading(false)
                    // TODO : Here we can create the error reaction
                }
        }
    }


}