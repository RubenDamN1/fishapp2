package com.example.fishapp.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.fishapp.R
import com.example.fishapp.data.database.SitioEntity
import com.example.fishapp.data.database.TipoSitio
import com.example.fishapp.ui.viewmodel.SitioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NuevoSitioScreen(
    navController: NavController,
    viewModel: SitioViewModel = hiltViewModel()
) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var fotoUri by rememberSaveable { mutableStateOf<String?>(null) }
    var descripcion by rememberSaveable { mutableStateOf("") }
    val scrollState = rememberScrollState()

    // Image picker (igual que antes)
    val imagePickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> uri?.toString()?.let { fotoUri = it } }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del spot") },
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Hay que poner combo"
        )

        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción (opcional)") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 3
        )

        // Selector foto (igual que antes)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = fotoUri ?: R.drawable.ic_launcher_foreground,
                    contentDescription = "Foto spot",
                    modifier = Modifier.size(120.dp).clip(RoundedCornerShape(8.dp))
                )
                Button(onClick = {
                    imagePickerLauncher.launch(
                        PickVisualMediaRequest.Builder()
                            .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            .build()
                    )
                }) {
                    Text("Foto (opcional)")
                }
            }
        }

        Button(
            onClick = {
                val sitio = SitioEntity(
                    nombreSitio = nombre.trim(),
                    fotoSitio = fotoUri,
                    tipoSitio = TipoSitio.PLAYA,//HAY QUE PONER EL COMBO
                    descripcionSitio = descripcion.ifBlank { null }
                )
                viewModel.saveSitio(sitio)
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = nombre.isNotBlank()
        ) {
            Text("Guardar Spot")
        }
    }
}
