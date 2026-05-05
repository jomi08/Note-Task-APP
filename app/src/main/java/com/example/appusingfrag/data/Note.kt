package com.example.appusingfrag.data


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val mood: String,       // "😊 Happy", "😤 Focused", "😴 Chill", "🔥 Hyped", "💭 Reflective"
    val colorHex: String,   // e.g. "#FF6B6B"
    val pinned: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)