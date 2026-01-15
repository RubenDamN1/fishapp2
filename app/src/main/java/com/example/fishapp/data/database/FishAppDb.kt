package com.example.fishapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [EspecieEntity::class, SitioEntity::class, CapturaEntity::class, DiaFallidoEntity::class],
    version = 5,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FishAppDb : RoomDatabase(){
    abstract fun especieDao(): EspecieDao
    abstract fun sitioDao(): SitioDao
    abstract fun capturaDao(): CapturaDao
    abstract fun diaFallidoDao(): DiaFallidoDao

    companion object
    {
        @Volatile
        private var INSTANCE: FishAppDb? = null

        fun getDatabase(context: Context): FishAppDb {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FishAppDb::class.java,
                    "fish_app_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}