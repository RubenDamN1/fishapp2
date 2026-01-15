package com.example.fishapp.ui.screens


import android.content.Context
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.fishapp.R
import com.example.fishapp.data.database.EspecieEntity
import com.example.fishapp.data.database.TipoEspecie
import com.example.fishapp.ui.viewmodel.EspecieDetailViewModel
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EspecieDetailScreen(
    navController: NavController,
    especieId: Long?
) {
    val context = LocalContext.current
    val viewModel: EspecieDetailViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()
    val tipoSeleccionado by viewModel.tipoEspecie.collectAsState()
    val scrollState = rememberScrollState()

    // ✅ Estados locales CORREGIDOS (String para imagenUri)
    var nombre by rememberSaveable { mutableStateOf("") }
    var tallaMinimaText by rememberSaveable { mutableStateOf("") }
    var imagenUri by rememberSaveable { mutableStateOf<String?>(null) }
    var dropdownExpandido by rememberSaveable { mutableStateOf(false) }

    var cameraImageUri by rememberSaveable { mutableStateOf<String?>(null) }
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            cameraImageUri?.let { uriStr ->
                imagenUri = uriStr  // ← URI REAL que funciona en AsyncImage
                // Opcional: pasa al ViewModel para preview
                viewModel.updateImageUri(Uri.parse(uriStr), context)
            }
        }
    }
    // ✅ Launcher (usa imagenUri String)
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        uri?.toString()?.let { path ->
            imagenUri = path
            viewModel.updateImageUri(Uri.parse(path), context)
        }
    }

    // ✅ Carga inicial
    LaunchedEffect(especieId) {
        viewModel.loadEspecie(especieId)
    }

    // ✅ Inicializa SOLO si campos vacíos (evita loops)
    LaunchedEffect(uiState?.idEspecie) {
        uiState?.let { especie ->
            if (nombre.isEmpty()) nombre = especie.nombreEspecie.orEmpty()
            if (tallaMinimaText.isEmpty()) {
                tallaMinimaText = especie.tallaMinimaEspecie?.toString() ?: ""
            }
            if (imagenUri.isNullOrEmpty()) {
                imagenUri = especie.imagenEspecie  // ← String directo, NO Uri.parse
            }
        }
    }

    val isNew = especieId == -1L || uiState?.idEspecie == null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (isNew) "Nueva especie" else "Editar especie",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            supportingText = { Text("Campo auxiliar fijo") }, // ← Label fijo
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Gray
            )
        )


        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Blue,
                unfocusedBorderColor = Color.Gray
            ),
            value = tallaMinimaText,
            onValueChange = { tallaMinimaText = it },
            label = { Text("Talla mínima (cm)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number),  // ← Teclado numérico
            modifier = Modifier.fillMaxWidth(),

            )

        Spacer(Modifier.height(8.dp))

        // Dropdown TipoEspecie
        ExposedDropdownMenuBox(
            expanded = dropdownExpandido,
            onExpandedChange = { dropdownExpandido = !dropdownExpandido }
        ) {
            OutlinedTextField(
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Blue,
                    unfocusedBorderColor = Color.Gray
                ),
                value = tipoSeleccionado?.value ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Tipo especie") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpandido) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )
            ExposedDropdownMenu(
                expanded = dropdownExpandido,
                onDismissRequest = { dropdownExpandido = false }
            ) {
                TipoEspecie.entries.forEach { tipo ->
                    DropdownMenuItem(
                        text = { Text(tipo.value) },
                        onClick = {
                            viewModel.updateTipoEspecie(tipo)
                            dropdownExpandido = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Selector imagen
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(8.dp))

                /*Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    if (!imagenUri.isNullOrEmpty()) {
                        AsyncImage(
                            model = imagenUri,
                            contentDescription = "Imagen especie",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.PhotoCamera,
                            contentDescription = "Sin imagen",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }*/
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .clickable {
                            val uri = createCameraUri(context)
                            uri?.let {
                                cameraImageUri = it.toString()  // ← GUARDA URI ANTES de lanzar
                                cameraLauncher.launch(it)
                            }
                        }
                ) {
                    val imageToShow = imagenUri ?: cameraImageUri  // ← Prioriza cámara si nueva
                    if (!imageToShow.isNullOrEmpty()) {
                        AsyncImage(
                            model = imageToShow,  // ← URI REAL funciona
                            contentDescription = "Imagen especie",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.PhotoCamera,
                            contentDescription = "Hacer foto",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))

                Button(
                    onClick = { imagePickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }
                )
                {
                    Icon(Icons.Default.PhotoCamera, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text("Seleccionar imagen")
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                if (nombre.trim().isEmpty()) return@Button

                val talla = tallaMinimaText.toIntOrNull()
                val entity = EspecieEntity(
                    idEspecie = uiState?.idEspecie ?: 0L,
                    nombreEspecie = nombre.trim(),
                    tallaMinimaEspecie = talla,
                    tipoEspecie = tipoSeleccionado,
                    imagenEspecie = imagenUri ?: uiState?.imagenEspecie
                )

                viewModel.saveEspecie(entity)
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isNew) "Crear especie" else "Guardar cambios")
        }

        Spacer(Modifier.height(16.dp))

        TextButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancelar")
        }

        Spacer(Modifier.height(16.dp))
    }

}
    fun createCameraUri(context: Context): Uri? {
        return try {
            val dir = File(context.filesDir, "fish_images").apply { mkdirs() }
            val file = File.createTempFile("especie_${System.currentTimeMillis()}", ".jpg", dir)
            FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        } catch (e: Exception) {
            null
        }
    }
