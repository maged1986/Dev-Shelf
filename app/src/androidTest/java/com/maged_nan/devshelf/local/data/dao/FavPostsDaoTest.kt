package com.maged_nan.devshelf.local.data.dao

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.maged_nan.devshelf.data.local.dao.FavPostsDao
import com.maged_nan.devshelf.data.local.database.PostsDataBase
import com.maged_nan.devshelf.data.local.models.CachedPosts
import com.maged_nan.devshelf.data.local.models.FavPosts
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class FavPostsDaoTest {

    private lateinit var dataBase: PostsDataBase

    private lateinit var favPostsDao: FavPostsDao

    private val post= FavPosts(
        id = 1,
        title = "wow",
        description = "great",
        coverImage=null,
        publishedAt = null,
        url = null,
        readablePublishDate = null,
        user = null
    )
    private val newPost= FavPosts(
        id = 1,
        title = "good",
        description = "great",
        coverImage=null,
        publishedAt = null,
        url = null,
        readablePublishDate = null,
        user = null
    )

    @Before
    fun setupDB(){
        val context= InstrumentationRegistry.getInstrumentation().targetContext
        dataBase= Room.inMemoryDatabaseBuilder(context, PostsDataBase::class.java)
            .allowMainThreadQueries().build()
        favPostsDao=dataBase.getFavPostsDao()

    }

    @Test
    fun testDatabaseIsCreated() {
        assertNotNull(dataBase)
    }

    @Test
    fun `insert_post_then_getAll_will_return_the_same_post`() = runTest {
        favPostsDao.insertFavPost(post)
        assertEquals(post, favPostsDao.getAllPosts().single())
    }

    @Test
    fun `insert_newPost_Will_replace_old`(){runTest{
        favPostsDao.insertFavPost(newPost)
        assertEquals(1,favPostsDao.getAllPosts().size)
        assertEquals(newPost,favPostsDao.getFavFile(1))
    }}

    @Test
    fun delete(){
        favPostsDao.deleteFavPosts(post)
        assertEquals(0,favPostsDao.getAllPosts().size)
    }

    @Test
    fun getFile_will_return_the_expected_post(){runTest {
        favPostsDao.insertFavPost(post)
        assertEquals(post,favPostsDao.getFavFile(1))
    }
    }

    @After
    fun closeDB(){
        dataBase.close()
    }
}