package vn.edu.vlsc.lab7.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room Entity representing a note stored in `notes_table`.
 */
@Entity(tableName = "notes_table")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)
