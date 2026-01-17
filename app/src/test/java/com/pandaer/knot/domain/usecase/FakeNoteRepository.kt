package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import com.pandaer.knot.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

/**
 * Fake implementation of NoteRepository for testing purposes.
 */
class FakeNoteRepository : NoteRepository {

    val insertedItems = mutableListOf<NoteItem>()
    private val items = MutableStateFlow<List<NoteItem>>(emptyList())

    override suspend fun insert(item: NoteItem) {
        insertedItems.add(item)
        items.value = items.value + item
    }

    override suspend fun update(item: NoteItem) {
        val index = items.value.indexOfFirst { it.id == item.id }
        if (index != -1) {
            val updatedList = items.value.toMutableList()
            updatedList[index] = item
            items.value = updatedList
        }
    }

    override suspend fun delete(item: NoteItem) {
        items.value = items.value.filter { it.id != item.id }
    }

    override suspend fun deleteById(id: String) {
        items.value = items.value.filter { it.id != id }
    }

    override suspend fun getById(id: String): NoteItem? {
        return items.value.find { it.id == id }
    }

    override fun getAllFlow(): Flow<List<NoteItem>> = items

    override suspend fun getItemsPaginated(limit: Int, offset: Int): List<NoteItem> {
        return items.value.drop(offset).take(limit)
    }

    override fun getByTypeFlow(type: ItemType): Flow<List<NoteItem>> {
        return items.map { list -> list.filter { it.type == type } }
    }

    override fun getByStatusFlow(status: ItemStatus): Flow<List<NoteItem>> {
        return items.map { list -> list.filter { it.status == status } }
    }

    override fun getByTypeAndStatusFlow(type: ItemType, status: ItemStatus): Flow<List<NoteItem>> {
        return items.map { list -> list.filter { it.type == type && it.status == status } }
    }

    override fun getByTagFlow(tag: String): Flow<List<NoteItem>> {
        return items.map { list -> list.filter { tag in it.tags } }
    }

    override fun searchFlow(query: String): Flow<List<NoteItem>> {
        return items.map { list -> list.filter { it.content.contains(query, ignoreCase = true) } }
    }

    override suspend fun getCount(): Int = items.value.size

    override suspend fun getActiveTodoCount(): Int {
        return items.value.count { it.type == ItemType.TODO && it.status == ItemStatus.ACTIVE }
    }
}
