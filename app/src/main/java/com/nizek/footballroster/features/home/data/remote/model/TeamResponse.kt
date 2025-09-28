package com.nizek.footballroster.features.home.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TeamResponse(
    @SerialName("name") val name: String,
    @SerialName("rank") val rank: Int
)
