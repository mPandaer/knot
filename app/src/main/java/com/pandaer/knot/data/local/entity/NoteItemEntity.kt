package com.pandaer.knot.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room entity representing a note or todo item in the database.
 * Both notes and todos share the same structure for unified timeline display.
 */
@Entity(
    tableName = "note_items",
    indices = [
        Index("createdAt"),
        Index("type"),
        Index("status"),
        Index("type", "status")
    ]
)
data class NoteItemEntity(
    @PrimaryKey
    val id: String,
    val content: String,
    val type: String,      // "NOTE" or "TODO"
    val status: String,    // "ACTIVE" or "DONE"
    val tags: String,      // JSON array: ["work", "urgent"]
    val createdAt: Long,   // Unix timestamp in milliseconds
    val remindedAt: Long?  // Nullable Unix timestamp for todo reminders
)
