package com.maged_nan.devshelf.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.maged_nan.devshelf.data.local.models.CachedPosts

@Dao
interface CachedPostsDao {

    @Insert(onConflict = REPLACE)
    suspend fun insertCachedData(cachedPosts: CachedPosts)

    @Query("SELECT * FROM cache_data")
    fun getALLCachedData(): List<CachedPosts>

    @Query("SELECT * FROM cache_data")
    fun getCachedPaging(): PagingSource<Int, CachedPosts>

    @Query("SELECT * FROM cache_data WHERE id=:id")
    fun getCachedFile(id: Int): CachedPosts

    @Delete()
    fun deleteCachedFile(cachedPosts: CachedPosts)
}