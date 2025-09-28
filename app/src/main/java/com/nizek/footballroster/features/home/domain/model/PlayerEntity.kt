package com.nizek.footballroster.features.home.domain.model

data class PlayerEntity(
    val name: String,
    val team: TeamEntity,
    val imageUrl: String,
    val totalGoal: Int
)
