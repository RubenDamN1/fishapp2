package com.example.fishapp.data.repository

import com.example.fishapp.data.database.CapturaDao
import com.example.fishapp.data.database.CapturaEntity
import javax.inject.Inject

class CapturaRepository @Inject constructor(
    private val capturaDao: CapturaDao
) {
    fun getByEspecie(especieId: Long) = capturaDao.getByEspecie(especieId)
    fun getBySpot(spotId: Long) = capturaDao.getBySpot(spotId)
    fun getAll() = capturaDao.getAll()

    suspend fun getById(id: Long) = capturaDao.getById(id)
    suspend fun insert(captura: CapturaEntity) = capturaDao.insert(captura)
    suspend fun update(captura: CapturaEntity) = capturaDao.update(captura)
    suspend fun deleteById(id: Long) = capturaDao.deleteById(id)
}