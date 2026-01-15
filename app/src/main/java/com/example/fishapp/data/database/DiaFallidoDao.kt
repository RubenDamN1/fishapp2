package com.example.fishapp.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface DiaFallidoDao {
    @Query("SELECT * FROM diasfallidos WHERE sitio_id = :sitioId ORDER BY fecha_hora DESC")
    fun getDiasFallidosBySitio(sitioId: Long): List<DiaFallidoEntity>

    @Query("SELECT * FROM diasfallidos ORDER BY fecha_hora DESC")
    fun getAllDiasFallidos(): List<DiaFallidoEntity>

    @Query("""
        SELECT DISTINCT s.id_sitio, s.nombre_sitio
        FROM sitios s 
        WHERE EXISTS (
            SELECT 1 FROM diasfallidos b 
            WHERE b.sitio_id = s.id_sitio
        )
        ORDER BY s.nombre_sitio
    """)
    suspend fun getSitiosWithDiasFallidos(): List<SitioEntity>

    @Query("SELECT * FROM diasfallidos WHERE id_dia = :id")
    suspend fun getDiaFallidoById(id: Long): DiaFallidoEntity?
    @Query("SELECT * FROM diasfallidos WHERE sitio_id = :sitio_id ORDER BY fecha_hora DESC")
    suspend fun getDiasFallidosBySitioId(sitio_id: Long): List<DiaFallidoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(diaFallido: DiaFallidoEntity): Long

    @Update
    suspend fun update(diaFallido: DiaFallidoEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDiaFallido(diaFallido: DiaFallidoEntity)

    // ✅ O ALTERNATIVA con @Upsert (Room 2.5.0+)
    @Upsert
    suspend fun upsertDiaFallido(diaFallido: DiaFallidoEntity)

    @Delete
    suspend fun delete(diaFallido: DiaFallidoEntity)

    @Query("DELETE FROM diasfallidos WHERE id_dia = :dia_id")
    suspend fun deleteById(dia_id: Long)
}