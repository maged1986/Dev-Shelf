package com.maged_nan.devshelf.data.local.models

import kotlinx.serialization.Serializable

@Serializable
data class CachedUser(  val name:String,
                        val userName:String?=null,
                        val profileImage:String?=null)
