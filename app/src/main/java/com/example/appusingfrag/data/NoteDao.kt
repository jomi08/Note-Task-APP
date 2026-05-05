package com.example.appusingfrag.data


import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface NoteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(note: Note)

    @Delete
    suspend fun delete(note: Note)

    @Query("UPDATE notes SET pinned = :pinned WHERE id = :id")
    suspend fun updatePinned(id: Int, pinned: Boolean)

    @Query("SELECT * FROM notes ORDER BY pinned DESC, timestamp DESC")
    fun getAllNotes(): LiveData<List<Note>>

    @Query("SELECT * FROM notes WHERE mood = :mood ORDER BY timestamp DESC")
    fun getNotesByMood(mood: String): LiveData<List<Note>>

    @Query("SELECT COUNT(*) FROM notes")
    fun getCount(): LiveData<Int>
}