package com.example.fishapp.data.repository

import com.example.fishapp.data.database.EspecieDao
import com.example.fishapp.data.database.EspecieEntity
import com.example.fishapp.data.database.SitioDao
import com.example.fishapp.data.database.SitioEntity
import com.example.fishapp.data.database.TipoEspecie
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SitioRepository @Inject constructor(
    private val sitioDao: SitioDao
) {
    fun getAllSitios(): Flow<List<SitioEntity>> = sitioDao.getAllSitios()

    fun getSitioById(id: Long): SitioEntity? = sitioDao.getSitioById(id)

    suspend fun getSitioByName(nombre: String): SitioEntity = sitioDao.getSitioByName(nombre)

    suspend fun insertSitio(sitio: SitioEntity) = sitioDao.insertSitio(sitio)

    fun updateSitio(sitio: SitioEntity) = sitioDao.update(sitio)

    suspend fun deleteSitio(id: Long) = sitioDao.deleteSitio(id)
}