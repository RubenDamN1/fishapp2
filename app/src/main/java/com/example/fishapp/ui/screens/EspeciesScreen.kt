package com.example.fishapp.ui.screens


import android.content.Context
import android.graphics.Paint.Align
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.fishapp.data.database.EspecieEntity
import com.example.fishapp.ui.viewmodel.EspecieViewModel
import com.example.fishapp.R
import com.example.fishapp.data.database.FishAppDb
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.IconButton
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun EspeciesScreen(navController: NavController,onRequestPermission: () -> Unit) {
    val viewModel: EspecieViewModel = hiltViewModel()
    val especies by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    // ✅ FIX: Usa count() suspend del DAO
    LaunchedEffect(Unit) {
        onRequestPermission()
        try {
            val db = FishAppDb.getDatabase(context)
            Log.d("EspeciesScreen", "DB Cargada")
        } catch (e: Exception) {
            Log.e("EspeciesScreen", "Error DB: ${e.message}")
        }
    }




    Box(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.primary)
    ) {
        if (especies.isEmpty()) {
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("No hay especies", style = MaterialTheme.typography.headlineSmall)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(especies) { especie ->
                    EspecieCard(
                        especie = especie,
                        context = context,
                        onClick = { navController.navigate("especieDetail/${especie.idEspecie}")},
                        onDelete = {
                            viewModel.deleteEspecie(especie.idEspecie)  // ← nueva función del ViewModel
                        }
                    )
                }
            }
        }
        /*
                // ✅ FAB SIEMPRE VISIBLE (encima de todo)
                FloatingActionButton(
                    onClick = {
                        viewModel.resetNewEspecie()
                        navController.navigate("especieDetail/-1") },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = null)

                }*/
    }

}
@Composable
fun EspecieCard(
    especie: EspecieEntity,
    context : Context,
    onClick: () -> Unit,
    onDelete: () -> Unit// ✅ AÑADE este parámetro
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },  // ✅ Click funciona
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(especie.imagenEspecie)          // String con el Uri
                    .crossfade(true)
                    .build(),                 // <- tu campo*/
                contentDescription = especie.nombreEspecie,
                modifier = Modifier.size(64.dp),            // <- tamaño fijo
                contentScale = ContentScale.Crop,           // <- recorta para rellenar
                placeholder = painterResource(R.drawable.ic_pez),
                error = painterResource(R.drawable.ic_pez)
            )

            Spacer(modifier = Modifier.width(16.dp))
            Column (modifier= Modifier.weight(1f)) {
                Text(text = especie.nombreEspecie, style = MaterialTheme.typography.titleMedium)
                Text(text = "Talla: ${especie.tallaMinimaEspecie ?: 0} cm", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Tipo: ${especie.tipoEspecie?.name ?: "N/A"}", style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.width(16.dp))
            IconButton(
                onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Borrar especie",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
/*
fun hasReadImagesPermission(context: Context): Boolean {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.READ_MEDIA_IMAGES
        ) == PackageManager.PERMISSION_GRANTED
    } else {
        ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.READ_EXTERNAL_STORAGE
        ) == PackageManager.PERMISSION_GRANTED
    }
}*/

