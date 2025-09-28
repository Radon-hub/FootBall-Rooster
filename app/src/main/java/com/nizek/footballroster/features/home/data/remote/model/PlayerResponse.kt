package com.nizek.footballroster.features.home.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PlayerResponse(
    @SerialName("name") val name: String,
    @SerialName("team") val team: TeamResponse,
    @SerialName("image") val imageUrl: String,
    @SerialName("total_goal") val totalGoal: Int
)
