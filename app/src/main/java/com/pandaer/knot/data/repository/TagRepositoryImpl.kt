package com.pandaer.knot.data.repository

import com.pandaer.knot.data.local.dao.TagDao
import com.pandaer.knot.data.repository.mapper.TagMapper
import com.pandaer.knot.domain.model.Tag
import com.pandaer.knot.domain.repository.TagRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of TagRepository using Room database.
 */
@Singleton
class TagRepositoryImpl @Inject constructor(
    private val tagDao: TagDao
) : TagRepository {

    override suspend fun insert(tag: Tag) {
        tagDao.insert(TagMapper.toEntity(tag))
    }

    override suspend fun update(tag: Tag) {
        tagDao.update(TagMapper.toEntity(tag))
    }

    override suspend fun delete(tag: Tag) {
        tagDao.delete(TagMapper.toEntity(tag))
    }

    override suspend fun deleteByName(name: String) {
        tagDao.deleteByName(name)
    }

    override suspend fun getByName(name: String): Tag? {
        return tagDao.getByName(name)?.let { TagMapper.toDomain(it) }
    }

    override fun getAllFlow(): Flow<List<Tag>> {
        return tagDao.getAllFlow().map { TagMapper.toDomainList(it) }
    }

    override fun getAllByUsageFlow(): Flow<List<Tag>> {
        return tagDao.getAllByUsageFlow().map { TagMapper.toDomainList(it) }
    }

    override suspend fun searchByPrefix(query: String, limit: Int): List<Tag> {
        return TagMapper.toDomainList(tagDao.searchByPrefix(query, limit))
    }

    override suspend fun incrementUsageCount(name: String) {
        tagDao.incrementUsageCount(name, System.currentTimeMillis())
    }

    override suspend fun decrementUsageCount(name: String) {
        tagDao.decrementUsageCount(name)
    }

    override suspend fun updateColor(name: String, color: String) {
        tagDao.updateColor(name, color)
    }

    override suspend fun getCount(): Int {
        return tagDao.getCount()
    }
}
