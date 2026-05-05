package com.example.appusingfrag.viewmodel


import android.app.Application
import androidx.lifecycle.*

import com.example.appusingfrag.data.AppDatabase
import com.example.appusingfrag.data.Task
import kotlinx.coroutines.launch

class TaskViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.getInstance(app).taskDao()
    val allTasks = dao.getAllTasks()
    val doneCount = dao.getDoneCount()
    val totalCount = dao.getTotalCount()

    fun insert(task: Task) = viewModelScope.launch { dao.insert(task) }
    fun delete(task: Task) = viewModelScope.launch { dao.delete(task) }
    fun toggleDone(id: Int, done: Boolean) = viewModelScope.launch { dao.updateDone(id, done) }
}