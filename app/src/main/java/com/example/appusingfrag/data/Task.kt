package com.example.appusingfrag.data


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val priority: String,   // "🔴 High", "🟡 Medium", "🟢 Low"
    val done: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)