package com.nizek.footballroster.core.network

import android.content.Context
import com.nizek.footballroster.R
import kotlinx.coroutines.delay

class ApiProviderDataSource(
    private val context: Context
) {


    suspend fun callGetPlayers():String{

        val json = context.resources.openRawResource(R.raw.data)
            .bufferedReader().use { it.readText() }

        delay(3000)

        return json

    }



}