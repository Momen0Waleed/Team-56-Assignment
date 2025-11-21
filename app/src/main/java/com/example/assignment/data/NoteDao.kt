package com.example.assignment.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NoteDao {

    @Insert
    suspend fun insertNote(note: Note)

    @Query("SELECT * FROM notes")
    suspend fun getAllNotes(): List<Note>

    @Query("SELECT DISTINCT category FROM notes")
    suspend fun getAllCategories(): List<String>

    @Query("SELECT * FROM notes WHERE category = :cat")
    suspend fun getNotesByCategory(cat: String): List<Note>
}
