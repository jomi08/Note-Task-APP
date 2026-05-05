package com.example.appusingfrag.viewmodel



import android.app.Application
import androidx.lifecycle.*

import com.example.appusingfrag.data.AppDatabase
import com.example.appusingfrag.data.Note
import kotlinx.coroutines.launch

class NoteViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.getInstance(app).noteDao()
    val allNotes = dao.getAllNotes()
    val noteCount = dao.getCount()

    fun insert(note: Note) = viewModelScope.launch { dao.insert(note) }
    fun delete(note: Note) = viewModelScope.launch { dao.delete(note) }
    fun togglePin(id: Int, pinned: Boolean) = viewModelScope.launch { dao.updatePinned(id, pinned) }
    fun getByMood(mood: String) = dao.getNotesByMood(mood)
}