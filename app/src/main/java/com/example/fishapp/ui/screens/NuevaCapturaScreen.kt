package com.example.fishapp.ui.screens

// Image picker
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import android.net.Uri

// Dropdowns
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController

// Imágenes
import coil.compose.AsyncImage

// Repositories (ajusta nombres)
import com.example.fishapp.data.repository.EspecieRepository
import com.example.fishapp.data.repository.SitioRepository

// ViewModels
import com.example.fishapp.ui.viewmodel.CapturaViewModel
import com.example.fishapp.ui.viewmodel.EspecieViewModel
import com.example.fishapp.ui.viewmodel.SitioViewModel
import kotlin.collections.emptyList
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NuevaCapturaScreen(
    navController: NavHostController,
    viewModel: CapturaViewModel = hiltViewModel(),
    especieViewModel: EspecieViewModel = hiltViewModel(),  // ✅ Nuevo
    sitioViewModel: SitioViewModel = hiltViewModel()
) {
    val especies by especieViewModel.especies.collectAsState(emptyList())
    val sitios by sitioViewModel.sitios.collectAsState(emptyList())
    var fotoUri by remember { mutableStateOf<Uri?>(null) }


    // Estados para campos (simplificado)
    var sitioId by remember { mutableStateOf(0L) }
    var especieId by remember { mutableStateOf<Long?>(null) }
    var cebo by remember { mutableStateOf("") }
    var pesoCantidad by remember { mutableStateOf("0") }
    var pesoUnidad by remember { mutableStateOf(0f) }

    val scrollState = rememberScrollState()
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> fotoUri = uri }

    Scaffold(

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Foto
            Button(
                onClick = { imagePickerLauncher.launch("image/*") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Seleccionar foto")
            }
            fotoUri?.let {
                AsyncImage(
                    model = it,
                    contentDescription = "Preview",
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(12.dp))
                )
            }

            // Dropdown Sitio
            var expandedSitio by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = expandedSitio,
                onExpandedChange = { expandedSitio = !expandedSitio }
            ) {
                TextField(
                    value = sitios.find { it.id == sitioId }?.nombreSitio ?: "Seleccionar sitio",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Sitio") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedSitio) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expandedSitio,
                    onDismissRequest = { expandedSitio = false }
                ) {
                    sitios.forEach { sitio ->
                        DropdownMenuItem(
                            text = { Text(sitio.nombreSitio) },
                            onClick = {
                                sitioId = sitio.id
                                expandedSitio = false
                            }
                        )
                    }
                }
            }

            // Dropdown Especie
            var expandedEspecie by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = expandedEspecie,
                onExpandedChange = { expandedEspecie = !expandedEspecie }
            ) {
                TextField(
                    value = especies.find { it.idEspecie == especieId }?.nombreEspecie ?: "Seleccionar especie",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Especie") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedEspecie) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expandedEspecie,
                    onDismissRequest = { expandedEspecie = false }
                ) {
                    especies.forEach { especie ->
                        DropdownMenuItem(
                            text = { Text(especie.nombreEspecie) },
                            onClick = {
                                especieId = especie.idEspecie
                                expandedEspecie = false
                            }
                        )
                    }
                }
            }

            // Cebo
            OutlinedTextField(
                value = cebo,
                onValueChange = { cebo = it },
                label = { Text("Cebo") },
                modifier = Modifier.fillMaxWidth()
            )

            // Peso
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = pesoCantidad,
                    onValueChange = { pesoCantidad = it },
                    label = { Text("Cantidad") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = pesoUnidad.toString(),
                    onValueChange = { pesoUnidad = it.toFloatOrNull() ?: 0f },
                    label = { Text("kg") },
                    modifier = Modifier.width(80.dp)
                )
            }

            // Botón guardar
            Button(
                onClick = {
                    if (especieId != null && sitioId > 0 && cebo.isNotBlank()) {
                        viewModel.createCaptura(
                            especieId = especieId!!,
                            sitioId = sitioId,
                            cebo = cebo,
                            pesoCantidad = pesoCantidad
                            // otros campos...
                        )
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = especieId != null && sitioId > 0 && cebo.isNotBlank()
            ) {
                Text("Guardar Captura")
            }
        }
    }
}