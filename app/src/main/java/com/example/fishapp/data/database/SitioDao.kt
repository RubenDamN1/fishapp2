package com.example.fishapp.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SitioDao {
    @Query("SELECT * FROM sitios")
    fun getAllSitios(): Flow<List<SitioEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSitio(sitio: SitioEntity)

    @Query("SELECT * FROM sitios WHERE id_sitio = :id")
    fun getSitioById(id: Long): SitioEntity?

    @Query("SELECT * FROM sitios WHERE nombre_sitio = :name")
    suspend fun getSitioByName(name: String): SitioEntity

    @Query("DELETE FROM sitios WHERE id_sitio = :id")
    suspend fun deleteSitio(id: Long)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    fun update(sitio: SitioEntity)
}