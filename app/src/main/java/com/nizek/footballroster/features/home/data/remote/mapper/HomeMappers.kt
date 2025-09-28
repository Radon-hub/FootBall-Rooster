package com.nizek.footballroster.features.home.data.remote.mapper

import com.nizek.footballroster.features.home.data.remote.model.FakeDataResponse
import com.nizek.footballroster.features.home.data.remote.model.LeagueResponse
import com.nizek.footballroster.features.home.data.remote.model.PlayerResponse
import com.nizek.footballroster.features.home.data.remote.model.TeamResponse
import com.nizek.footballroster.features.home.domain.model.FakeDataEntity
import com.nizek.footballroster.features.home.domain.model.LeagueEntity
import com.nizek.footballroster.features.home.domain.model.PlayerEntity
import com.nizek.footballroster.features.home.domain.model.TeamEntity

fun FakeDataResponse.map() = FakeDataEntity(
    league = league.map(),
    players = players.map { it.map() }
)

fun LeagueResponse.map() = LeagueEntity(
    name = name,
    country = country,
    rank = rank,
    totalMatches = totalMatches
)

fun PlayerResponse.map() = PlayerEntity(
    name = name,
    team = team.map(),
    totalGoal = totalGoal,
    imageUrl = imageUrl
)

fun TeamResponse.map() = TeamEntity(
    name = name,
    rank = rank
)
