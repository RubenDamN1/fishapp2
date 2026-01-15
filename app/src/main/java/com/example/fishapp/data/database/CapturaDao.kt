package com.example.fishapp.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CapturaDao {
    @Query("SELECT * FROM capturas ORDER BY fecha_hora_captura DESC")
    fun getAll(): Flow<List<CapturaEntity>>

    @Query("SELECT COUNT(*) FROM capturas")
    suspend fun count(): Int

    @Query("SELECT * FROM capturas WHERE especie_id = :especieId ORDER BY fecha_hora_captura DESC")
    fun getByEspecie(especieId: Long): Flow<List<CapturaEntity>>

    @Query("SELECT * FROM capturas WHERE sitio_id = :sitio_id ORDER BY fecha_hora_captura DESC")
    fun getBySpot(sitio_id: Long): Flow<List<CapturaEntity>>

    @Query("SELECT * FROM capturas WHERE id_captura = :id")
    suspend fun getById(id: Long): CapturaEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(captura: CapturaEntity): Long

    @Update
    suspend fun update(captura: CapturaEntity)

    @Query("DELETE FROM capturas WHERE id_captura = :id")
    suspend fun deleteById(id: Long)
}