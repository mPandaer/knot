package com.pandaer.knot.domain.model

import java.util.UUID

/**
 * Domain model representing a note or todo item.
 * This is the pure Kotlin representation used in the domain and presentation layers.
 */
data class NoteItem(
    val id: String = UUID.randomUUID().toString(),
    val content: String,
    val type: ItemType,
    val status: ItemStatus = ItemStatus.ACTIVE,
    val tags: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis(),
    val remindedAt: Long? = null
) {
    val isNote: Boolean get() = type == ItemType.NOTE
    val isTodo: Boolean get() = type == ItemType.TODO
    val isCompleted: Boolean get() = status == ItemStatus.DONE
    val hasReminder: Boolean get() = remindedAt != null
}
