package com.example.fishapp.data.database

import android.content.Context
import androidx.room.Room

object DbProvider {

    @Volatile
    private var INSTANCE: FishAppDb? = null

    fun getDb(context: Context): FishAppDb {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                FishAppDb::class.java,
                "fish_app_db"
            ).build()
            INSTANCE = instance
            instance
        }
    }

}