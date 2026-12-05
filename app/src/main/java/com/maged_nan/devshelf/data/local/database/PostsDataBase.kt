package com.maged_nan.devshelf.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.maged_nan.devshelf.data.local.converters.CachedUserConverter
import com.maged_nan.devshelf.data.local.converters.FavUserConverter
import com.maged_nan.devshelf.data.local.dao.CachedPostsDao
import com.maged_nan.devshelf.data.local.dao.FavPostsDao
import com.maged_nan.devshelf.data.local.models.CachedPosts
import com.maged_nan.devshelf.data.local.models.FavPosts

@Database(entities = [CachedPosts::class, FavPosts::class], exportSchema = false, version = 1)
@TypeConverters(CachedUserConverter::class, FavUserConverter::class)
abstract class PostsDataBase : RoomDatabase() {
    abstract fun getCachedPostsDao(): CachedPostsDao
    abstract fun getFavPostsDao(): FavPostsDao

}