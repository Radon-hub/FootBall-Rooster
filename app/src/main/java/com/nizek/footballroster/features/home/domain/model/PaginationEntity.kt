package com.nizek.footballroster.features.home.domain.model

import com.nizek.footballroster.features.home.data.remote.model.SortType

data class PaginationEntity(
    val currentPage: Int = 1,
    val pageSize: Int = 20,
    val currentSort: SortType = SortType.NONE,
)
