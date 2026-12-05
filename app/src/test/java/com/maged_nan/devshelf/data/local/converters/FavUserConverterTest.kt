package com.maged_nan.devshelf.data.local.converters

import com.maged_nan.devshelf.data.local.models.FavUser
import kotlinx.serialization.json.Json
import org.junit.Assert.*
import org.junit.Test

class FavUserConverterTest {

    private val user= FavUser(
        name = "Ada Lovelace",
        userName = "ada",
        profileImage = "https://example.com/ada.png")
    private val converter= FavUserConverter()

    @Test
    fun`fromUser then toUser return same user`(){
        val jsonResult=converter.fromFavUser(user)
        assertEquals(user,converter.toFavUser(jsonResult))
    }

    @Test
    fun `fromUser with null return null`(){
        assertNull(converter.fromFavUser(null))
    }

    @Test
    fun`toUser with json return user`(){
        val jsonUser= Json.encodeToString(user)
        assertEquals(user,converter.toFavUser(jsonUser))
    }

    @Test
    fun `toUser with null return null`(){
        assertNull(converter.toFavUser(null))
    }

    @Test
    fun `toUser ignores unknown keys`(){
        val stored = """{"name":"Ada Lovelace","userName":"ada","profileImage":"https://example.com/ada.png","extra":1}"""
        assertEquals(user,converter.toFavUser(stored))
    }
}