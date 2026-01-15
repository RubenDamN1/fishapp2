package com.example.fishapp

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.fishapp.data.database.DbProvider
import com.example.fishapp.data.database.FishAppDb
import com.example.fishapp.ui.theme.FishAppTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)

    // Launcher para pedir el permiso
    private val requestPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted: Boolean ->
            if (isGranted) {
                // Ya puedes acceder a la galería si lo necesitas
            } else {
                // El usuario lo ha denegado
            }
        }

    private fun hasReadImagesPermission(): Boolean {
        val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.READ_MEDIA_IMAGES
        } else {
            Manifest.permission.READ_EXTERNAL_STORAGE
        }

        return ContextCompat.checkSelfPermission(
            this,
            permission
        ) == PackageManager.PERMISSION_GRANTED
    }

    fun requestReadImagesPermission() {
        val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.READ_MEDIA_IMAGES
        } else {
            Manifest.permission.READ_EXTERNAL_STORAGE
        }

        if (!hasReadImagesPermission()) {
            requestPermissionLauncher.launch(permission)
        }
    }

    lateinit var database: FishAppDb
        private set

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        database = DbProvider.getDb(this)

        //para ver la base de datos en el inspector
        // Fuerza apertura para Inspector
        lifecycleScope.launch {
            try {
                database.openHelper.readableDatabase // Query ligera
                //insertarDatosPrueba()
                Log.d("DB", "✅ Database abierta y visible para Inspector")
            } catch (e: Exception) {
                Log.e("DB", "❌ Error DB: ${e.message}")
            }
        }

        enableEdgeToEdge()
        setContent (){
            FishAppTheme() {
                requestReadImagesPermission()
                MyApp(
                    context = this,
                    onRequestImagesPermission =  { requestReadImagesPermission() }
                )
            }
        }
    }


    //funcion para comprobar en tiempo de ejecución que está concedido el permiso de leer fotos de la galeria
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
    }
}

