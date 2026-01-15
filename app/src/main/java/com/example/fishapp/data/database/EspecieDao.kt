package com.example.fishapp.data.database

/*
 * Interfaz creada por Rubén Alvarez Felgueroso
 * Fecha:
 * Descripción:
 *          Defino las operaciones CRUD del Dao de Especies

 */
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface EspecieDao {

    // Las consultas, tanto simples como complejas, deben estar contenidas en clases anotadas con @Query.
    //
    @Query("SELECT * FROM especies")
    fun getAllEspecies(): Flow<List<EspecieEntity>>
    @Query("SELECT * FROM especies WHERE id_especie = :id")
    fun getEspecieById(id: Long): Flow<EspecieEntity?>
    @Query("SELECT * FROM especies WHERE nombre_especie = :nombre")
    suspend fun getEspecieByName(nombre: String): EspecieEntity
    @Query("SELECT * FROM especies WHERE tipo_especie = :tipoEspecie")
    suspend fun getByTipoEspecie(tipoEspecie: TipoEspecie): List<EspecieEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEspecie(especie: EspecieEntity)
    //suspend fun insert(especie: EspecieEntity, especieEntity: EspecieEntity)

    @Query("DELETE FROM especies WHERE id_especie = :id")
    suspend fun deleteEspecie(id: Long)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    fun updateEspecie(especie: EspecieEntity)



}