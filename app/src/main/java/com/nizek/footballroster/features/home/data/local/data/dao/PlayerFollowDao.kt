package com.nizek.footballroster.features.home.data.local.data.dao

import androidx.room.*
import com.nizek.footballroster.features.home.data.local.data.entity.PlayerFollow

@Dao
interface PlayerFollowDao {

    @Query("SELECT * FROM player_follows WHERE playerName = :playerName LIMIT 1")
    suspend fun getFollow(playerName: String): PlayerFollow?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(playerFollow: PlayerFollow)

    @Query("UPDATE player_follows SET isFollowed = :isFollowed WHERE playerName = :playerName")
    suspend fun updateFollow(playerName: String, isFollowed: Boolean)

    @Query("SELECT * FROM player_follows")
    suspend fun getAll(): List<PlayerFollow>
}
