package com.pandaer.knot.domain.model

/**
 * Domain model representing a tag with metadata.
 */
data class Tag(
    val name: String,
    val color: String,
    val usageCount: Int = 0,
    val lastUsedAt: Long = System.currentTimeMillis()
)
