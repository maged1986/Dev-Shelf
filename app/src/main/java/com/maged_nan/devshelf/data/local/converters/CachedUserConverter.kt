package com.maged_nan.devshelf.data.local.converters

import androidx.room.TypeConverter
import com.maged_nan.devshelf.data.local.models.CachedUser
import kotlinx.serialization.json.Json
import okhttp3.Cache

class CachedUserConverter {
    private val json= Json{ignoreUnknownKeys= true}
    @TypeConverter
    fun fromCachedUser(value: CachedUser?): String? =
        value?.let { json.encodeToString(it) }

    @TypeConverter
    fun toCachedUser(value: String?): CachedUser? =
        value?.let { json.decodeFromString(value)
        }


}