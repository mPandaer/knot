package com.pandaer.knot.domain.repository

import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for note item operations.
 * Defines the contract for data layer implementations.
 */
interface NoteRepository {

    suspend fun insert(item: NoteItem)

    suspend fun update(item: NoteItem)

    suspend fun delete(item: NoteItem)

    suspend fun deleteById(id: String)

    suspend fun getById(id: String): NoteItem?

    fun getAllFlow(): Flow<List<NoteItem>>

    suspend fun getItemsPaginated(limit: Int, offset: Int): List<NoteItem>

    fun getByTypeFlow(type: ItemType): Flow<List<NoteItem>>

    fun getByStatusFlow(status: ItemStatus): Flow<List<NoteItem>>

    fun getByTypeAndStatusFlow(type: ItemType, status: ItemStatus): Flow<List<NoteItem>>

    fun getByTagFlow(tag: String): Flow<List<NoteItem>>

    fun searchFlow(query: String): Flow<List<NoteItem>>

    suspend fun getCount(): Int

    suspend fun getActiveTodoCount(): Int
}
