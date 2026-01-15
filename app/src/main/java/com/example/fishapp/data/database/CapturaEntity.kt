package com.example.fishapp.data.database


import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import java.time.LocalDateTime
import androidx.room.Index

@Entity(
    tableName = "capturas",
    foreignKeys = [
        ForeignKey(
            entity = EspecieEntity::class,
            parentColumns = ["id_especie"],
            childColumns = ["especie_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = SitioEntity::class,
            parentColumns = ["id_sitio"],
            childColumns = ["sitio_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [  // ✅ OPTIMIZADO CON PERPLEXITY
        Index(value = ["especie_id"]),
        Index(value = ["sitio_id"])
    ]
)
data class CapturaEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_captura")
    val idCaptura: Long = 0,

    @ColumnInfo(name = "sitio_id")
    val sitioId: Long,     // FK a Spot

    @ColumnInfo(name = "fecha_hora_captura")
    val fechaHoraCaptura: LocalDateTime,  // Auto-set pero editable

    @ColumnInfo(name = "foto_captura", defaultValue = "NULL")
    val fotoCaptura: String? = null,

    //DESCRIPCION CAPTURA
    @ColumnInfo(name = "especie_id")
    val especieId: Long?,  // FK a Especie
    @ColumnInfo(name = "peso_cantidad")
    val pesoCantidad: String? = "0",
    @ColumnInfo(name = "peso_unidad")
    val pesoUnidad: Float? = 0F,
    @ColumnInfo(name="cebo")
    val cebo: String,

    // CONDICIONES METEOROLOGICAS
    @ColumnInfo(name="info_meteorologica")
    val infoMeteorologica: Boolean = false,
    @ColumnInfo(name = "viento_kmh")
    val vientoKmH: Int? = null,
    @ColumnInfo(name = "tipo_viento")
    @TypeConverters(TipoViento::class)
    val tipoViento: TipoViento? = null,
    @ColumnInfo(name = "tipo_lluvia")
    @TypeConverters(TipoLluvia::class)
    val tipoLluvia: TipoLluvia? = null,
    @TypeConverters(TipoLuna::class)
    val tipoLuna: TipoLuna? = null,


    //CONDICIONES DEL MAR
    @ColumnInfo(name="info_mar")
    val infoMar: Boolean = false,
    @ColumnInfo(name = "mar_fondo")
    val marFondo: Float? = null,  // 0.0-10.0
    @ColumnInfo(name = "tipo_agua")
    @TypeConverters(TipoAgua::class)
    val tipoAgua: TipoAgua? = null,
    @TypeConverters(TipoMarea::class)
    val tipoMarea: TipoMarea? = null,
    @ColumnInfo(name = "marea_subiendo")
    val mareaSubiendo: Boolean = true,
    @ColumnInfo(name = "horas_subida_bajada")
    val horasSubidaBajada: Int = 0


)
