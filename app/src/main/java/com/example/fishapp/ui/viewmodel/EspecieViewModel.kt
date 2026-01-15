package com.example.fishapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fishapp.data.database.EspecieEntity
import com.example.fishapp.data.repository.EspecieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EspecieViewModel @Inject constructor(
    private val repository: EspecieRepository
) : ViewModel() {

    val especies = repository.getAllEspecies().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )
    val uiState: StateFlow<List<EspecieEntity>> =
        repository.getAllEspecies()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

    // 🆕 NUEVO: Estado para crear/editar UNA especie
    private val _detailState = MutableStateFlow(EspecieEntity(
        idEspecie = -1L,
        nombreEspecie = "",
        tallaMinimaEspecie = 0,
        tipoEspecie = null,
        imagenEspecie = ""
    ))
    val detailState: StateFlow<EspecieEntity> = _detailState.asStateFlow()

    // 🆕 Reset para nueva especie
    fun resetNewEspecie() {
        _detailState.value = EspecieEntity(
            idEspecie = -1L,
            nombreEspecie = "",
            tallaMinimaEspecie = 0,
            tipoEspecie = null,
            imagenEspecie = ""
        )
    }
    // 🆕 Carga especie para editar
    fun loadEspecie(id: Long) {
        viewModelScope.launch {
            val especie = repository.getEspecieById(id)
            _detailState.value = especie as EspecieEntity
        }
    }

    // 🆕 Actualiza campo específico (llamar desde Screen)
    fun updateNombre(nombre: String) {
        _detailState.value = _detailState.value.copy(nombreEspecie = nombre)
    }

    fun saveEspecie(updated: EspecieEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            val finalEspecie = updated.copy(
                nombreEspecie = updated.nombreEspecie,  // ✅ Usa lo que viene del Screen
                tallaMinimaEspecie = updated.tallaMinimaEspecie,
                imagenEspecie = updated.imagenEspecie //PUESTO POR MI
            )

            if (finalEspecie.idEspecie == 0L) {
                repository.insertEspecie(finalEspecie)
            } else {
                repository.updateEspecie(finalEspecie)
            }
        }
    }

    fun deleteEspecie(id: Long){
        viewModelScope.launch(Dispatchers.IO){
            repository.deleteEspecie(id)
        }
    }

}