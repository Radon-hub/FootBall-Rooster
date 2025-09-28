package com.nizek.footballroster.features.home.presentation.intent

import com.nizek.footballroster.features.home.domain.model.PaginationEntity
import com.nizek.footballroster.features.home.domain.model.PlayerEntity
import com.nizek.footballroster.features.ui.share.UIState

data class HomeScreenState(
    val playersData: List<PlayerEntity>? = null,
    val selectedPlayer: PlayerEntity? = null,
    val paginationEntity: PaginationEntity = PaginationEntity(),
    val isFollowed: Boolean = false,
    val showSheet: Boolean = false,
    val listUiState: UIState = UIState.Fetching(false),
    val category: String = ""
)