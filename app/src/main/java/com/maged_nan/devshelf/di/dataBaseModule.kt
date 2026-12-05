package com.maged_nan.devshelf.di

import androidx.room.Room
import com.maged_nan.devshelf.data.local.database.PostsDataBase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataBaseModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            PostsDataBase::class.java,
            "posts_db"
        ).build()
    }

    single{
        get<PostsDataBase>().getCachedPostsDao()
    }

    single{
        get<PostsDataBase>().getFavPostsDao()
    }
}