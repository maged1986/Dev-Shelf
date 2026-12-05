package com.maged_nan.devshelf.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.maged_nan.devshelf.data.local.models.FavPosts

@Dao
interface FavPostsDao {

    @Insert(onConflict = REPLACE)
    suspend fun insertFavPost(favPosts: FavPosts)

    @Query("SELECT* FROM fav_posts")
    fun getAllPosts(): List<FavPosts>

    @Query("SELECT * FROM fav_posts")
    fun getFavPaging(): PagingSource<Int, FavPosts>

    @Query("SELECT * FROM fav_posts WHERE id=:id")
    fun getFavFile(id: Int): FavPosts

    @Delete()
    fun deleteFavPosts(favPosts: FavPosts)
}