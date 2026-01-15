package com.example.fishapp.ui.screens


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Water
import androidx.compose.material.icons.filled.WbCloudy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.fishapp.R
import java.time.format.DateTimeFormatter
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuDefaults
import com.example.fishapp.data.database.DiaFallidoEntity
import com.example.fishapp.ui.viewmodel.DiaFallidoListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiasFallidosScreen(
    navController: NavController,
    viewModel: DiaFallidoListViewModel = hiltViewModel()
) {
    val diasFallidos by viewModel.blanksList.collectAsState()
    val sitiosWithDiasFallidos by viewModel.spotsWithBlanks.collectAsState()
    val selectedSitio = viewModel.selectedSpotFilter

    var dropdownExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Días sin capturas") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // Combo FILTRAR POR LUGAR
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    ExposedDropdownMenuBox(
                        expanded = dropdownExpanded,
                        onExpandedChange = { dropdownExpanded = !dropdownExpanded }
                    ) {
                        OutlinedTextField(
                            value = if (selectedSitio != null) {
                                sitiosWithDiasFallidos.find { it.first == selectedSitio }?.second ?: ""
                            } else "Todos los lugares",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Filtrar por lugar:") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(
                                    ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                    enabled = true
                                )
                        )

                        ExposedDropdownMenu(
                            expanded = dropdownExpanded,
                            onDismissRequest = { dropdownExpanded = false }
                        ) {
                            // Opción "Todos"
                            DropdownMenuItem(
                                text = { Text("Todos los lugares") },
                                onClick = {
                                    viewModel.filterBySpot(null)
                                    dropdownExpanded = false
                                }
                            )

                            sitiosWithDiasFallidos.forEach { (sitioId, sitioNombre) ->
                                DropdownMenuItem(
                                    text = { Text(sitioNombre) },
                                    onClick = {
                                        viewModel.filterBySpot(sitioId)
                                        dropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Lista de blanks
            if (diasFallidos.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_pez),
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.outlineVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "No hay días sin capturas",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = "¡Felicidades! 🎣",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.outlineVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(diasFallidos) { diaFallido ->
                        DiaFallidoCard(diaFallido = diaFallido)
                    }
                }
            }
        }
    }
}

@Composable
fun DiaFallidoCard(diaFallido: DiaFallidoEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Fecha y horas
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = diaFallido.fechaHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "${diaFallido.horasPesca} horas de pesca",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.outlineVariant
                    )
                }
                Text(
                    text = "🏭 SIN CAPTURAS",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Meteo si está disponible
            if (diaFallido.infoMeteorologica) {
                MeteorologiaChip(diaFallido)
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Mar si está disponible
            if (diaFallido.infoMar) {
                MarChip(diaFallido)
            }
        }
    }
}

@Composable
private fun MeteorologiaChip(diaFallido: DiaFallidoEntity) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Default.WbCloudy,
            contentDescription = null,
            modifier = Modifier.size(16.dp)
        )

        Column {
            Text(
                text = "Viento: ${diaFallido.vientoKmH} km/h",
                style = MaterialTheme.typography.bodySmall
            )
            if (diaFallido.tipoViento != null) {
                Text(
                    text = "Dir: ${diaFallido.tipoViento!!.name}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.outlineVariant
                )
            }
            if (diaFallido.tipoLluvia != null) {
                Text(
                    text = "Lluvia: ${diaFallido.tipoLluvia!!.name}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.outlineVariant
                )
            }
        }
    }
}

@Composable
private fun MarChip(diaFallido: DiaFallidoEntity) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Default.Water,
            contentDescription = null,
            modifier = Modifier.size(16.dp)
        )

        Column {
            Text(
                text = "Fondo: ${diaFallido.marFondo} m",
                style = MaterialTheme.typography.bodySmall
            )
            if (diaFallido.tipoAgua != null) {
                Text(
                    text = "Agua: ${diaFallido.tipoAgua!!.name}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.outlineVariant
                )
            }
            Text(
                text = if (diaFallido.mareaSubiendo) "Marea ↑" else "Marea ↓",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.outlineVariant
            )
        }
    }
}