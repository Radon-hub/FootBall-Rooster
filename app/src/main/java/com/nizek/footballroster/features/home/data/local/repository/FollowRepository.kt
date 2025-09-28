package com.nizek.footballroster.features.home.data.local.repository

import com.nizek.footballroster.features.home.data.local.data.entity.PlayerFollow
import com.nizek.footballroster.features.home.data.local.data.dao.PlayerFollowDao

class FollowRepository(private val dao: PlayerFollowDao) {

    suspend fun isFollowed(playerName: String): Boolean {
        return dao.getFollow(playerName)?.isFollowed ?: false
    }

    suspend fun follow(playerName: String) {
        dao.insert(PlayerFollow(playerName, true))
    }

    suspend fun unfollow(playerName: String) {
        dao.insert(PlayerFollow(playerName, false))
    }
}