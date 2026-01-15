package com.example.fishapp.utils

import android.content.Context
import android.net.Uri
import android.util.Log
import java.io.File
import java.io.FileOutputStream

fun copyImageToPrivateDir(context: Context, uri: Uri): String? {
    return try {
        val inputStream = context.contentResolver.openInputStream(uri)
        val fileName = "especie_${System.currentTimeMillis()}.jpg"
        val outputFile = File(context.filesDir, fileName)

        inputStream?.use { input ->
            FileOutputStream(outputFile).use { output ->
                input.copyTo(output)
            }
        }

        Log.d("ImageUtils", "Imagen copiada: ${outputFile.absolutePath}")
        outputFile.absolutePath
    } catch (e: Exception) {
        Log.e("ImageUtils", "Error copiando: ${e.message}")
        null
    }
}