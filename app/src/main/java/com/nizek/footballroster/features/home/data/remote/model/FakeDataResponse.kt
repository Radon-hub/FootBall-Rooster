package com.nizek.footballroster.features.home.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FakeDataResponse(
    @SerialName("league") var league: LeagueResponse,
    @SerialName("players") var players: List<PlayerResponse>
)
