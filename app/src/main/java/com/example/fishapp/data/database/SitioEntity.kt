package com.example.fishapp.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sitios")
data class SitioEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_sitio")
    val id: Long = 0L,

    @ColumnInfo(name = "nombre_sitio")
    val nombreSitio: String,

    @ColumnInfo(name = "foto_sitio", defaultValue = "NULL")
    val fotoSitio: String? = null,

    @ColumnInfo(name = "tipo_sitio", defaultValue = "NULL")
    val tipoSitio: TipoSitio?,

    @ColumnInfo(name = "descripcion_sitio", defaultValue = "NULL")
    val descripcionSitio: String? = null
)

