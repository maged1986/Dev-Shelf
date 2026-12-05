package com.maged_nan.devshelf.data.local.converters

import com.maged_nan.devshelf.data.local.models.CachedUser
import kotlinx.serialization.json.Json
import org.junit.Assert.*
import org.junit.Test

class CachedUserConverterTest {
    private val user = CachedUser(
        name = "Ada Lovelace",
        userName = "ada",
        profileImage = "https://example.com/ada.png"
    )

    private val converter = CachedUserConverter()

    @Test
    fun `fromUser then toUser return the same user`(){
        val encoded= converter.fromCachedUser(user)
        assertEquals(user,converter.toCachedUser(encoded))
    }

   @Test
   fun `fromUser with null will return null`(){
       assertNull(converter.fromCachedUser(null))
   }

    @Test
    fun `toUser take json return user`(){
        val jsonUser= Json.encodeToString(user)
        assertEquals(user, converter.toCachedUser(jsonUser))
    }

    @Test
    fun `toUser with null return null`(){
        assertNull(converter.toCachedUser(null))
    }

    @Test
    fun `toUser ignore unknown keys`(){
        val stored = """{"name":"Ada Lovelace","userName":"ada",
            |"profileImage":"https://example.com/ada.png","extra":1}""".trimMargin()
        assertEquals(user,converter.toCachedUser(stored))
    }
}