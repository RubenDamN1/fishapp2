package com.example.fishapp.data.repository

import com.example.fishapp.data.database.EspecieDao
import com.example.fishapp.data.database.EspecieEntity
import com.example.fishapp.data.database.TipoEspecie
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class EspecieRepository @Inject constructor(
    private val especieDao: EspecieDao
) {
    fun getAllEspecies(): Flow<List<EspecieEntity>> = especieDao.getAllEspecies()

    fun getEspecieById(id: Long): Flow<EspecieEntity?> = especieDao.getEspecieById(id)

    suspend fun getEspecieByName(nombre: String): EspecieEntity = especieDao.getEspecieByName(nombre)

    suspend fun getByTipoEspecie(tipoEspecie: TipoEspecie): List<EspecieEntity> =
        especieDao.getByTipoEspecie(tipoEspecie)

    suspend fun insertEspecie(especie: EspecieEntity) = especieDao.insertEspecie(especie)

    fun updateEspecie(especie: EspecieEntity) = especieDao.updateEspecie(especie)

    suspend fun deleteEspecie(id: Long) = especieDao.deleteEspecie(id)
}
