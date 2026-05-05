package com.example.appusingfrag.data


import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface TaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: Task)

    @Delete
    suspend fun delete(task: Task)

    @Query("UPDATE tasks SET done = :done WHERE id = :id")
    suspend fun updateDone(id: Int, done: Boolean)

    @Query("SELECT * FROM tasks ORDER BY done ASC, timestamp DESC")
    fun getAllTasks(): LiveData<List<Task>>

    @Query("SELECT COUNT(*) FROM tasks WHERE done = 1")
    fun getDoneCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM tasks")
    fun getTotalCount(): LiveData<Int>
}