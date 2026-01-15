package com.example.fishapp.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import java.time.LocalDateTime
import androidx.room.Index

@Entity(
    tableName = "diasfallidos",
    foreignKeys = [
        ForeignKey(
            entity = SitioEntity::class,
            parentColumns = ["id_sitio"],
            childColumns = ["sitio_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [  // ✅ OPTIMIZADO
        Index(value = ["sitio_id"])
    ]
)
data class DiaFallidoEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_dia")
    val id: Long = 0,

    @ColumnInfo(name = "sitio_id")
    val sitioId: Long,     // FK a Spot

    @ColumnInfo(name = "fecha_hora")
    val fechaHora: LocalDateTime,  // Auto-set pero editable

    @ColumnInfo(name = "horas_pesca")
    val horasPesca: Int,

    // CONDICIONES METEOROLOGICAS
    @ColumnInfo(name="info_meteorologica")
    val infoMeteorologica: Boolean = false,
    @ColumnInfo(name = "viento_kmh")
    val vientoKmH: Int? = null,
    @ColumnInfo(name = "direccion_viento")
    @TypeConverters(TipoViento::class)
    val tipoViento: TipoViento? = null,
    @ColumnInfo(name = "lluvia")
    @TypeConverters(TipoLluvia::class)
    val tipoLluvia: TipoLluvia? = null,
    @TypeConverters(TipoLuna::class)
    val tipoLuna: TipoLuna? = null,

    //CONDICIONES DEL MAR
    @ColumnInfo(name="info_mar")
    val infoMar: Boolean = false,
    @ColumnInfo(name = "mar_fondo")
    val marFondo: Float? = null,  // 0.0-10.0
    @ColumnInfo(name = "color_agua")
    @TypeConverters(TipoAgua::class)
    val tipoAgua: TipoAgua? = null,
    @TypeConverters(TipoMarea::class)
    val tipoMarea: TipoMarea? = null,
    @ColumnInfo(name = "marea_subiendo")
    val mareaSubiendo: Boolean = true,


    )