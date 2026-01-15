package com.example.fishapp.ui.screens


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.fishapp.data.database.*
import com.example.fishapp.ui.viewmodel.DiaFallidoDetailViewModel
import com.example.fishapp.ui.viewmodel.SitioViewModel
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiaFallidoDetailScreen(
    navController: NavController,
    spotId: Long
) {
    val scrollState = rememberScrollState()
    val viewModel: DiaFallidoDetailViewModel = hiltViewModel()
    val uiState by viewModel::uiState
    val sitiosViewModel: SitioViewModel = hiltViewModel()  // ← AÑADIR
    val sitios by sitiosViewModel.sitios.collectAsState()

    // Estados del formulario
    var horasPescaText by remember { mutableStateOf("1") }
    var fechaText by remember {
        mutableStateOf(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")))
    }

    // Meteo
    var infoMeteorologica by remember { mutableStateOf(false) }
    var vientoKmHText by rememberSaveable { mutableStateOf("") }
    var tipoViento by rememberSaveable { mutableStateOf<TipoViento?>(null) }
    var tipoLluvia by rememberSaveable { mutableStateOf<TipoLluvia?>(null) }

    // Mar
    var infoMar by rememberSaveable { mutableStateOf(false) }
    var marFondoText by rememberSaveable { mutableStateOf("") }
    var tipoAgua by rememberSaveable { mutableStateOf<TipoAgua?>(null) }
    var mareaSubiendo by rememberSaveable { mutableStateOf(true) }

    // Menus
    var direccionMenuExpanded by rememberSaveable { mutableStateOf(false) }
    var lluviaMenuExpanded by rememberSaveable { mutableStateOf(false) }
    var tipoAguaMenuExpanded by rememberSaveable { mutableStateOf(false) }

    var sitioExpanded by rememberSaveable { mutableStateOf(false) }
    var sitioSeleccionado by rememberSaveable { mutableStateOf("") }
    var sitioIdLocal by rememberSaveable { mutableStateOf(0L) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Nuevo día sin capturas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(24.dp))

        ExposedDropdownMenuBox(
            expanded = sitioExpanded,
            onExpandedChange = { sitioExpanded = !sitioExpanded }
        ) {
            OutlinedTextField(
                value = sitioSeleccionado,
                onValueChange = {},
                readOnly = true,
                label = { Text("Sitio de pesca") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = sitioExpanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )
            ExposedDropdownMenu(
                expanded = sitioExpanded,
                onDismissRequest = { sitioExpanded = false }
            ) {
                sitios.forEach { sitio ->
                    DropdownMenuItem(
                        text = { Text(sitio.nombreSitio ?: "Sin nombre") },
                        onClick = {
                            sitioSeleccionado = sitio.nombreSitio ?: ""
                            sitioIdLocal = sitio.id  // Para pasar al saveBlank
                            sitioExpanded = false
                        }
                    )
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        // Horas de pesca
        OutlinedTextField(
            value = horasPescaText,
            onValueChange = { horasPescaText = it },
            label = { Text("Horas de pesca") },
            supportingText = { Text("Cuánto tiempo estuviste pescando") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(Modifier.height(16.dp))

        // Fecha/Hora
        OutlinedTextField(
            value = fechaText,
            onValueChange = { fechaText = it },
            label = { Text("Fecha y hora") },
            supportingText = { Text("dd/MM/yyyy HH:mm") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(Modifier.height(24.dp))

        // SECCIÓN METEOROLÓGICA
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Checkbox(
                        checked = infoMeteorologica,
                        onCheckedChange = { infoMeteorologica = it }
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Condiciones meteorológicas", style = MaterialTheme.typography.titleMedium)
                }

                if (infoMeteorologica) {
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = vientoKmHText,
                        onValueChange = { vientoKmHText = it },
                        label = { Text("Viento (km/h)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(8.dp))

                    // Dropdown Dirección viento
                    ExposedDropdownMenuBox(
                        expanded = direccionMenuExpanded,
                        onExpandedChange = { direccionMenuExpanded = !direccionMenuExpanded }
                    ) {
                        OutlinedTextField(
                            value = tipoViento?.name ?: "",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Dirección viento") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = direccionMenuExpanded) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(
                                    ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                    enabled = true
                                )
                        )
                        ExposedDropdownMenu(
                            expanded = direccionMenuExpanded,
                            onDismissRequest = { direccionMenuExpanded = false }
                        ) {
                            TipoViento.entries.forEach { dir ->
                                DropdownMenuItem(
                                    text = { Text(dir.name) },
                                    onClick = {
                                        tipoViento = dir
                                        direccionMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    // Dropdown Lluvia
                    ExposedDropdownMenuBox(
                        expanded = lluviaMenuExpanded,
                        onExpandedChange = { lluviaMenuExpanded = !lluviaMenuExpanded }
                    ) {
                        OutlinedTextField(
                            value = tipoLluvia?.name ?: "",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Lluvia") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = lluviaMenuExpanded) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(
                                    ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                    enabled = true
                                )
                        )
                        ExposedDropdownMenu(
                            expanded = lluviaMenuExpanded,
                            onDismissRequest = { lluviaMenuExpanded = false }
                        ) {
                            TipoLluvia.entries.forEach { l ->
                                DropdownMenuItem(
                                    text = { Text(l.name) },
                                    onClick = {
                                        tipoLluvia = l
                                        lluviaMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // SECCIÓN MAR
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Checkbox(
                        checked = infoMar,
                        onCheckedChange = { infoMar = it }
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Condiciones del mar", style = MaterialTheme.typography.titleMedium)
                }

                if (infoMar) {
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = marFondoText,
                        onValueChange = { marFondoText = it },
                        label = { Text("Mar de fondo (m)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(8.dp))

                    // Dropdown Color agua
                    ExposedDropdownMenuBox(
                        expanded = tipoAguaMenuExpanded,
                        onExpandedChange = { tipoAguaMenuExpanded = !tipoAguaMenuExpanded }
                    ) {
                        OutlinedTextField(
                            value = tipoAgua?.name ?: "",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Color del agua") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = tipoAguaMenuExpanded) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(
                                    ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                    enabled = true
                                )
                        )
                        ExposedDropdownMenu(
                            expanded = tipoAguaMenuExpanded,
                            onDismissRequest = { tipoAguaMenuExpanded = false }
                        ) {
                            TipoAgua.entries.forEach { c ->
                                DropdownMenuItem(
                                    text = { Text(c.name) },
                                    onClick = {
                                        tipoAgua = c
                                        tipoAguaMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Switch(
                            checked = mareaSubiendo,
                            onCheckedChange = { mareaSubiendo = it }
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(if (mareaSubiendo) "Marea subiendo" else "Marea bajando")
                    }
                }
            }
        }

        Spacer(Modifier.height(32.dp))

        // Botones
        Button(
            onClick = {
                val horasPesca = horasPescaText.toIntOrNull() ?: 1
                val vientoKmH = vientoKmHText.toIntOrNull()
                val marFondo = marFondoText.toFloatOrNull()

                val fechaHora = try {
                    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                    LocalDateTime.parse(fechaText, formatter)
                } catch (e: Exception) {
                    LocalDateTime.now()
                }

                viewModel.saveBlank(
                    spotId = spotId,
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

                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Save, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Guardar día sin capturas")
        }

        Spacer(Modifier.height(12.dp))

        TextButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancelar")
        }
    }
}
