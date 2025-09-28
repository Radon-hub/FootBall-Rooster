package com.nizek.footballroster.core.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.nizek.footballroster.features.home.data.local.data.entity.PlayerFollow
import com.nizek.footballroster.features.home.data.local.data.dao.PlayerFollowDao

@Database(entities = [PlayerFollow::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun playerFollowDao(): PlayerFollowDao
}
