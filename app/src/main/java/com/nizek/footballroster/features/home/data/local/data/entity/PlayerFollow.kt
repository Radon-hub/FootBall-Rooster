package com.nizek.footballroster.features.home.data.local.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "player_follows")
data class PlayerFollow(
    @PrimaryKey val playerName: String, // unique id for player
    val isFollowed: Boolean
)