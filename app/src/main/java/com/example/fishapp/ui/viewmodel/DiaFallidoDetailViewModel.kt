package com.example.fishapp.ui.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fishapp.data.database.DiaFallidoEntity
import com.example.fishapp.data.database.TipoAgua
import com.example.fishapp.data.database.TipoLluvia
import com.example.fishapp.data.database.TipoViento
import com.example.fishapp.data.repository.DiaFallidoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class DiaFallidoDetailViewModel @Inject constructor(
    private val repository: DiaFallidoRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val sitioId: Long = savedStateHandle["sitio_id"] ?: 0L

    var uiState by mutableStateOf<DiaFallidoEntity?>(null)
        private set

    init {
        uiState = DiaFallidoEntity(
            sitioId = sitioId,
            fechaHora = LocalDateTime.now(),
            horasPesca = 1
        )
    }

    fun saveBlank(
        spotId: Long,
        fechaHora: LocalDateTime,
        horasPesca: Int,
        infoMeteorologica: Boolean,
        vientoKmH: Int?,
        tipoViento: TipoViento?,
        tipoLluvia: TipoLluvia?,
        infoMar: Boolean,
        marFondo: Float?,
        tipoAgua: TipoAgua?,
        mareaSubiendo: Boolean
    ) {
        val entity = DiaFallidoEntity(
            id = 0L, // Auto-generate
            sitioId = sitioId,
            fechaHora = fechaHora,
            horasPesca = horasPesca,
            infoMeteorologica = infoMeteorologica,
            vientoKmH = vientoKmH,
            tipoViento = tipoViento,
            tipoLluvia = tipoLluvia,
            infoMar = infoMar,
            marFondo = marFondo,
            tipoAgua = tipoAgua,
            mareaSubiendo = mareaSubiendo
        )
        viewModelScope.launch {
            repository.upsertDiaFallido(entity)
        }
    }
}
