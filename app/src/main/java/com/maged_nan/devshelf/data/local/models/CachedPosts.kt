package com.maged_nan.devshelf.data.local.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "cache_data")
data class CachedPosts(
    @PrimaryKey(autoGenerate = false)
    val id:Int,
    val title :String,
    val description:String?=null,
    val  coverImage:String?= null,
    val publishedAt:String?=null,
    val url:String?=null,
    val readablePublishDate:String?=null,
    val user:CachedUser? =null
)
