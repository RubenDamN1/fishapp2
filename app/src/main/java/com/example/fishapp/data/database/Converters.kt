package com.example.fishapp.data.database

import androidx.room.TypeConverter
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

class Converters {
    @TypeConverter
    fun fromTipoAgua(tipoAgua: TipoAgua?): String? = ""

    @TypeConverter
    fun toTipoAgua(value: String?): TipoAgua? =
        value?.let { TipoAgua.entries.find { enum -> enum.value == value } }

    @TypeConverter
    fun fromTipoViento(tipoViento: TipoViento?): String? = tipoViento?.value

    @TypeConverter
    fun toTipoViento(value: String?): TipoViento? =
        value?.let { TipoViento.entries.find { enum -> enum.value == value } }

    @TypeConverter
    fun fromTipoLLuvia(tipoLluvia: TipoLluvia?): String? = tipoLluvia?.value

    @TypeConverter
    fun toTipoLluvia(value: String?): TipoLluvia? =
        value?.let { TipoLluvia.entries.find { enum -> enum.value == value } }

    @TypeConverter
    fun fromLocalDateTime(dateTime: LocalDateTime?): Long? {
        return dateTime?.atZone(ZoneId.systemDefault())?.toInstant()?.toEpochMilli()
    }

    @TypeConverter
    fun toLocalDateTime(timestamp: Long?): LocalDateTime? {
        return timestamp?.let {
            LocalDateTime.ofInstant(Instant.ofEpochMilli(it), ZoneId.systemDefault())
        }
    }
}