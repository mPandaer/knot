package com.pandaer.knot.data.repository

import com.pandaer.knot.data.local.dao.NoteItemDao
import com.pandaer.knot.data.repository.mapper.NoteItemMapper
import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import com.pandaer.knot.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of NoteRepository using Room database.
 */
@Singleton
class NoteRepositoryImpl @Inject constructor(
    private val noteItemDao: NoteItemDao
) : NoteRepository {

    override suspend fun insert(item: NoteItem) {
        noteItemDao.insert(NoteItemMapper.toEntity(item))
    }

    override suspend fun update(item: NoteItem) {
        noteItemDao.update(NoteItemMapper.toEntity(item))
    }

    override suspend fun delete(item: NoteItem) {
        noteItemDao.delete(NoteItemMapper.toEntity(item))
    }

    override suspend fun deleteById(id: String) {
        noteItemDao.deleteById(id)
    }

    override suspend fun getById(id: String): NoteItem? {
        return noteItemDao.getById(id)?.let { NoteItemMapper.toDomain(it) }
    }

    override fun getAllFlow(): Flow<List<NoteItem>> {
        return noteItemDao.getAllFlow().map { NoteItemMapper.toDomainList(it) }
    }

    override suspend fun getItemsPaginated(limit: Int, offset: Int): List<NoteItem> {
        return NoteItemMapper.toDomainList(noteItemDao.getItemsPaginated(limit, offset))
    }

    override fun getByTypeFlow(type: ItemType): Flow<List<NoteItem>> {
        return noteItemDao.getByTypeFlow(type.name).map { NoteItemMapper.toDomainList(it) }
    }

    override fun getByStatusFlow(status: ItemStatus): Flow<List<NoteItem>> {
        return noteItemDao.getByStatusFlow(status.name).map { NoteItemMapper.toDomainList(it) }
    }

    override fun getByTypeAndStatusFlow(type: ItemType, status: ItemStatus): Flow<List<NoteItem>> {
        return noteItemDao.getByTypeAndStatusFlow(type.name, status.name)
            .map { NoteItemMapper.toDomainList(it) }
    }

    override fun getByTagFlow(tag: String): Flow<List<NoteItem>> {
        return noteItemDao.getByTagFlow(tag).map { NoteItemMapper.toDomainList(it) }
    }

    override fun searchFlow(query: String): Flow<List<NoteItem>> {
        return noteItemDao.searchFlow(query).map { NoteItemMapper.toDomainList(it) }
    }

    override suspend fun getCount(): Int {
        return noteItemDao.getCount()
    }

    override suspend fun getActiveTodoCount(): Int {
        return noteItemDao.getActiveTodoCount()
    }
}
