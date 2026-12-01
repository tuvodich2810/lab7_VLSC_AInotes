package vn.edu.vlsc.lab7

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import vn.edu.vlsc.lab7.data.local.AppDatabase
import vn.edu.vlsc.lab7.data.local.NoteDao
import vn.edu.vlsc.lab7.data.local.NoteEntity

@RunWith(AndroidJUnit4::class)
class NoteDatabaseTest {

    private lateinit var database: AppDatabase
    private lateinit var noteDao: NoteDao

    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        noteDao = database.noteDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun insertUpdateDelete_andOrderByTimestampDesc() = runBlocking {
        val older = NoteEntity(title = "Old Note", content = "First", timestamp = 1000L)
        val newer = NoteEntity(title = "New Note", content = "Second", timestamp = 2000L)

        noteDao.insertNote(older)
        noteDao.insertNote(newer)

        val inserted = noteDao.getAllNotes().first()
        assertEquals(2, inserted.size)
        assertEquals("New Note", inserted[0].title)
        assertEquals("Old Note", inserted[1].title)

        val updated = inserted[1].copy(title = "Updated Old", content = "Edited", timestamp = 3000L)
        noteDao.updateNote(updated)

        val afterUpdate = noteDao.getAllNotes().first()
        assertEquals("Updated Old", afterUpdate[0].title)
        assertEquals("Edited", afterUpdate[0].content)

        noteDao.deleteNote(afterUpdate[0])
        val afterDelete = noteDao.getAllNotes().first()
        assertEquals(1, afterDelete.size)
        assertTrue(afterDelete.none { it.title == "Updated Old" })
    }
}
