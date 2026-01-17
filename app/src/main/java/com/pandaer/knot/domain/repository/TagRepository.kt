package com.pandaer.knot.domain.repository

import com.pandaer.knot.domain.model.Tag
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for tag operations.
 * Defines the contract for data layer implementations.
 */
interface TagRepository {

    suspend fun insert(tag: Tag)

    suspend fun update(tag: Tag)

    suspend fun delete(tag: Tag)

    suspend fun deleteByName(name: String)

    suspend fun getByName(name: String): Tag?

    fun getAllFlow(): Flow<List<Tag>>

    fun getAllByUsageFlow(): Flow<List<Tag>>

    suspend fun searchByPrefix(query: String, limit: Int = 10): List<Tag>

    suspend fun incrementUsageCount(name: String)

    suspend fun decrementUsageCount(name: String)

    suspend fun updateColor(name: String, color: String)

    suspend fun getCount(): Int
}
