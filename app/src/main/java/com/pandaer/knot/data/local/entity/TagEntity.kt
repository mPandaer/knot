package com.pandaer.knot.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room entity representing a tag with metadata.
 * Stores tag color, usage count, and last used timestamp for ordering.
 */
@Entity(
    tableName = "tags",
    indices = [
        Index("lastUsedAt"),
        Index("usageCount")
    ]
)
data class TagEntity(
    @PrimaryKey
    val name: String,
    val color: String,      // Hex color code (e.g., "#FF5722")
    val usageCount: Int,
    val lastUsedAt: Long    // Unix timestamp in milliseconds
)
