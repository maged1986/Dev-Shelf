package com.maged_nan.devshelf.local.data.dao

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.maged_nan.devshelf.data.local.dao.CachedPostsDao
import com.maged_nan.devshelf.data.local.database.PostsDataBase
import com.maged_nan.devshelf.data.local.models.CachedPosts
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CachedPostsDaoTest {

    private lateinit var dataBase: PostsDataBase

    private lateinit var cachedPostsDao: CachedPostsDao

    private val post= CachedPosts(
        id = 1,
        title = "wow",
        description = "great",
        coverImage=null,
        publishedAt = null,
        url = null,
        readablePublishDate = null,
        user = null
    )

    private val newPost= CachedPosts(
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
        cachedPostsDao=dataBase.getCachedPostsDao()
    }

    @Test
    fun testDatabaseIsCreated() {
        assertNotNull(dataBase)
    }

    @Test
    fun `insert_post_then_getAll_will_return_the_same_post`() = runTest {
        cachedPostsDao.insertCachedData(post)
        assertEquals(post, cachedPostsDao.getALLCachedData().single())
    }

    @Test
    fun `insert_newPost_Will_replace_old`(){runTest{
        cachedPostsDao.insertCachedData(newPost)
        assertEquals(1,cachedPostsDao.getALLCachedData().size)
        assertEquals(newPost,cachedPostsDao.getCachedFile(1))
    }}

    @Test
    fun delete(){
        cachedPostsDao.deleteCachedFile(post)
        assertEquals(0,cachedPostsDao.getALLCachedData().size)
    }

    @Test
    fun getFile_will_return_the_expected_post(){runTest {
        cachedPostsDao.insertCachedData(post)
        assertEquals(post,cachedPostsDao.getCachedFile(1))
    }
    }

    @After
    fun closeDB(){
        dataBase.close()
    }


}