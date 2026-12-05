package com.maged_nan.devshelf.data.local.converters

import androidx.room.TypeConverter
import com.maged_nan.devshelf.data.local.models.FavUser
import kotlinx.serialization.json.Json

class FavUserConverter {
     private val json= Json{ignoreUnknownKeys = true}
    @TypeConverter
    fun fromFavUser(value: FavUser?): String? =
        value?.let { json.encodeToString(it) }

    @TypeConverter
    fun toFavUser(value: String?): FavUser? =
        value?.let { json.decodeFromString<FavUser>(it) }
}