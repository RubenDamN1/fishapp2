package com.example.fishapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fishapp.data.database.SitioDao
import com.example.fishapp.data.database.SitioEntity
import com.example.fishapp.data.repository.SitioRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SitioViewModel @Inject constructor(
    private val sitioDao: SitioDao,
    private val repository: SitioRepository
) : ViewModel() {

    val sitios = repository.getAllSitios().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )
    val allSitios: StateFlow<List<SitioEntity>> =
        sitioDao.getAllSitios().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            emptyList()
        )
    fun saveSitio(sitio: SitioEntity) {
        viewModelScope.launch {
            sitioDao.insertSitio(sitio)
        }
    }

    fun deleteSitio(id: Long){
        viewModelScope.launch(Dispatchers.IO){
            repository.deleteSitio(id)
        }
    }

}