package com.example.fishapp.ui.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fishapp.data.database.DiaFallidoEntity
import com.example.fishapp.data.repository.DiaFallidoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlinx.coroutines.withContext

@HiltViewModel
class DiaFallidoListViewModel @Inject constructor(
    private val repository: DiaFallidoRepository
) : ViewModel() {

    private val _blanksList = MutableStateFlow<List<DiaFallidoEntity>>(emptyList())
    val blanksList: StateFlow<List<DiaFallidoEntity>> = _blanksList.asStateFlow()

    private val _spotsWithBlanks = MutableStateFlow<List<Pair<Long, String>>>(emptyList())
    val spotsWithBlanks: StateFlow<List<Pair<Long, String>>> = _spotsWithBlanks.asStateFlow()

    var selectedSpotFilter: Long? by mutableStateOf(null)
        private set

    init {
        loadBlanksAndSpots()
    }

    private fun loadBlanksAndSpots() {
        viewModelScope.launch {
            _blanksList.value = withContext(Dispatchers.IO) {
                repository.getAllDiasFallidos()
            }

            val spotsConBlanks = withContext(Dispatchers.IO) {
                repository.getSitiosWithDiasFallidos().map { Pair(it.id, it.nombreSitio) }
            }
            _spotsWithBlanks.value = spotsConBlanks
        }
    }

    fun filterBySpot(spotId: Long?) {
        selectedSpotFilter = spotId
        viewModelScope.launch {
            _blanksList.value = if (spotId == null) {
                withContext(Dispatchers.IO) { repository.getAllDiasFallidos() }
            } else {
                withContext(Dispatchers.IO) { repository.getDiasFallidosBySitioId(spotId) }
            }
        }
    }
}
