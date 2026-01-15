package com.example.fishapp.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import java.time.LocalDateTime
import androidx.room.Index

@Entity(tableName = "especies")
data class EspecieEntity(
    //Clave principal y mapeo con ColumnInfo
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_especie")
    val idEspecie: Long,
    @ColumnInfo(name = "nombre_especie")
    var nombreEspecie : String,
    @ColumnInfo(name = "talla_minima")
    var tallaMinimaEspecie : Int?,
    @ColumnInfo(name = "tipo_especie")
    var tipoEspecie: TipoEspecie?,
    @ColumnInfo(name = "imagen_especie")
    var imagenEspecie: String?
)
