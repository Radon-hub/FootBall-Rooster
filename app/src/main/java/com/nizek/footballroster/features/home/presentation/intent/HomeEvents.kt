package com.nizek.footballroster.features.home.presentation.intent

import com.nizek.footballroster.features.home.data.remote.model.SortType
import com.nizek.footballroster.features.home.domain.model.PlayerEntity

sealed class HomeEvents {
    data class OnItemClick(val item: PlayerEntity): HomeEvents()
    data class OnSortClick(val sort: SortType): HomeEvents()
    data class OnCategoryClick(val cat: String): HomeEvents()
    data class OnFollowToggle(val player: PlayerEntity): HomeEvents()
    data object OnLoadMore: HomeEvents()
    data object OnDismiss: HomeEvents()
    data object OnShow: HomeEvents()
}