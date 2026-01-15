package com.example.fishapp.ui.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fishapp.data.database.EspecieEntity
import com.example.fishapp.data.database.TipoEspecie
import com.example.fishapp.data.repository.EspecieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.asStateFlow
import com.example.fishapp.utils.copyImageToPrivateDir
@HiltViewModel
class EspecieDetailViewModel @Inject constructor(
    private val repository: EspecieRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<EspecieEntity?>(null)
    var uiState: StateFlow<EspecieEntity?> = _uiState

    private var _nombre = MutableStateFlow("")
    var nombre: StateFlow<String> = _nombre.asStateFlow()

    private var _tallaMinima = MutableStateFlow("")
    var tallaMinima: StateFlow<String> = _tallaMinima.asStateFlow()

    private var _tipoEspecie = MutableStateFlow<TipoEspecie?>(null)
    var tipoEspecie: StateFlow<TipoEspecie?> = _tipoEspecie.asStateFlow()

    fun loadEspecie(id: Long?) {
        if (id == -1L || id == null) {
            // Modo NUEVA especie
            _uiState.value = EspecieEntity(
                idEspecie = 0L,
                nombreEspecie = "",
                tallaMinimaEspecie = null,
                tipoEspecie = null,
                imagenEspecie = null
            )
        } else {
            // Modo EDITAR especie existente
            viewModelScope.launch {
                repository.getEspecieById(id).collect { especie ->
                    _uiState.value = especie
                    _tipoEspecie.value = especie?.tipoEspecie
                }
            }
        }
    }
    fun resetNewEspecie(){
        _uiState.value = EspecieEntity(
            idEspecie = 0L,
            nombreEspecie = "",
            tallaMinimaEspecie = null,
            tipoEspecie = null,
            imagenEspecie = null
        )
    }
    // 🆕 Nueva función para preview inmediato
    fun updateImageUriIfNeeded(imagePath: String?) {
        _uiState.value = _uiState.value?.copy(imagenEspecie = imagePath)
    }
    fun updateNombre(newValue: String) {
        _nombre.value = newValue
    }
    fun updateTallaMinima(newValue: String) {
        _tallaMinima.value = newValue
    }

    fun updateTipoEspecie(nuevoTipo: TipoEspecie?) {
        _tipoEspecie.value = nuevoTipo
        _uiState.value = _uiState.value?.copy(tipoEspecie = nuevoTipo)
    }

    fun updateImageUri(uri: Uri, context: Context) {  // ← ahora recibe Uri y Context
        val imagePath = copyImageToPrivateDir(context, uri)  // ← copia la imagen
        _uiState.value = _uiState.value?.copy(imagenEspecie = imagePath)
    }

    fun saveEspecie(entity: EspecieEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            if (entity.idEspecie == 0L) {
                repository.insertEspecie(entity)
            } else {
                repository.updateEspecie(entity)
            }
        }
    }
}
