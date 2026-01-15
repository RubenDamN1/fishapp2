package com.example.fishapp.ui.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fishapp.data.database.CapturaEntity
import com.example.fishapp.data.database.TipoAgua
import com.example.fishapp.data.database.TipoViento
import com.example.fishapp.data.database.TipoLluvia
import com.example.fishapp.data.database.TipoLuna
import com.example.fishapp.data.database.TipoMarea
import com.example.fishapp.data.repository.CapturaRepository
import com.example.fishapp.data.repository.EspecieRepository
import com.example.fishapp.data.repository.SitioRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject
import com.example.fishapp.ui.viewmodel.CapturaUiState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class CapturaViewModel @Inject constructor(
    private val capturaRepository: CapturaRepository,
    private val especieRepository: EspecieRepository,
    private val sitioRepository: SitioRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CapturaUiState>(CapturaUiState())
    val uiState: StateFlow<CapturaUiState> = _uiState.asStateFlow()

    private val _capturas = MutableStateFlow<List<CapturaEntity>>(emptyList())
    val capturas: StateFlow<List<CapturaEntity>> = _capturas.asStateFlow()

    val especies = especieRepository.getAllEspecies().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val sitios = sitioRepository.getAllSitios().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
    init {
        loadCapturas()
    }

    fun loadCapturasByEspecie(especieId: Long) {
        viewModelScope.launch {
            capturaRepository.getByEspecie(especieId).collect {
                _capturas.value = it
            }
        }
    }

    fun loadCapturasBySpot(spotId: Long) {
        viewModelScope.launch {
            capturaRepository.getBySpot(spotId).collect {
                _capturas.value = it
            }
        }
    }

    fun createCaptura(
        especieId: Long,
        sitioId: Long,
        cebo: String,
        pesoCantidad: String,
        condicionesHabilitadas: Boolean = false,
        marFondo: Float? = null,
        tipoAgua: TipoAgua? = null,
        vientoKmH: Int? = null,
        tipoViento: TipoViento? = null,
        tipoLluvia: TipoLluvia? = null,
        tipoLuna: TipoLuna? = null,
        tipoMarea: TipoMarea? = null
    ) {
        viewModelScope.launch {
            val captura = CapturaEntity(
                especieId = especieId,
                sitioId = sitioId,
                fechaHoraCaptura = LocalDateTime.now(),
                cebo = cebo.trim(),
                infoMeteorologica = condicionesHabilitadas,
                marFondo = marFondo,
                tipoAgua = tipoAgua,
                pesoCantidad = pesoCantidad.trim(),
                vientoKmH = vientoKmH,
                tipoViento = tipoViento,
                tipoLluvia = tipoLluvia,
                tipoLuna = tipoLuna,
                tipoMarea = tipoMarea
            )
            capturaRepository.insert(captura)
        }
    }

    fun updateFechaHora(capturaId: Long, nuevaFecha: LocalDateTime) {
        viewModelScope.launch {
            val captura = capturaRepository.getById(capturaId) ?: return@launch
            val updated = captura.copy(fechaHoraCaptura = nuevaFecha)
            capturaRepository.update(updated)
        }
    }

    fun deleteCaptura(capturaId: Long) {
        viewModelScope.launch {
            capturaRepository.deleteById(capturaId)
        }
    }

    private fun loadCapturas() {
        viewModelScope.launch {
            capturaRepository.getAll().collect {
                _capturas.value = it
            }
        }
    }
}

