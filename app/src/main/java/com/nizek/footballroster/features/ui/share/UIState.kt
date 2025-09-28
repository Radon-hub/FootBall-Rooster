package com.nizek.footballroster.features.ui.share

import com.nizek.footballroster.core.network.MetaEntity

sealed class UIState {
    data class Failure(val meta: MetaEntity?): UIState()
    data class Fetching(val isLoading: Boolean): UIState()
    object NoData: UIState()
}