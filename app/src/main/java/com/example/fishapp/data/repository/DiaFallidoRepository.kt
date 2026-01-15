package com.example.fishapp.data.repository

import com.example.fishapp.data.database.DiaFallidoDao
import com.example.fishapp.data.database.DiaFallidoEntity
import com.example.fishapp.data.database.CapturaDao
import com.example.fishapp.data.database.CapturaEntity
import com.example.fishapp.data.database.SitioEntity
import javax.inject.Inject

class DiaFallidoRepository @Inject constructor(
    private val diaFallidoDao: DiaFallidoDao
) {
    fun getDiasFallidosBySitio(sitioId: Long) = diaFallidoDao.getDiasFallidosBySitio(sitioId)
    fun getAllDiasFallidos() = diaFallidoDao.getAllDiasFallidos()
    suspend fun getDiasFallidosBySitioId(spotId: Long): List<DiaFallidoEntity> =
        diaFallidoDao.getDiasFallidosBySitioId(spotId)

    suspend fun getSitiosWithDiasFallidos(): List<SitioEntity> =
        diaFallidoDao.getSitiosWithDiasFallidos()
    suspend fun upsertDiaFallido(diaFallido: DiaFallidoEntity) {
        diaFallidoDao.upsertDiaFallido(diaFallido)  // O blankDao.insertBlank(blank)
    }

    suspend fun getDiaFallidoById(id: Long) = diaFallidoDao.getDiaFallidoById(id)
    suspend fun insert(diaFallido: DiaFallidoEntity) = diaFallidoDao.insert(diaFallido)
    suspend fun update(diaFallido: DiaFallidoEntity) = diaFallidoDao.update(diaFallido)
    suspend fun deleteById(id: Long) = diaFallidoDao.deleteById(id)
}