package com.nizek.footballroster.features.home.domain.model

data class LeagueEntity(
    val name: String,
    val country: String,
    val rank: Int,
    val totalMatches: Int,
)
