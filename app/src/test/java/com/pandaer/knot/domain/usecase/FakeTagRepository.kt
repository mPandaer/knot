package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.Tag
import com.pandaer.knot.domain.repository.TagRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

/**
 * Fake implementation of TagRepository for testing purposes.
 */
class FakeTagRepository : TagRepository {

    val insertedTags = mutableListOf<Tag>()
    private val tags = MutableStateFlow<List<Tag>>(emptyList())

    override suspend fun insert(tag: Tag) {
        insertedTags.add(tag)
        tags.value = tags.value + tag
    }

    override suspend fun update(tag: Tag) {
        val index = tags.value.indexOfFirst { it.name == tag.name }
        if (index != -1) {
            val updatedList = tags.value.toMutableList()
            updatedList[index] = tag
            tags.value = updatedList
        }
    }

    override suspend fun delete(tag: Tag) {
        tags.value = tags.value.filter { it.name != tag.name }
    }

    override suspend fun deleteByName(name: String) {
        tags.value = tags.value.filter { it.name != name }
    }

    override suspend fun getByName(name: String): Tag? {
        return tags.value.find { it.name == name }
    }

    override fun getAllFlow(): Flow<List<Tag>> = tags

    override fun getAllByUsageFlow(): Flow<List<Tag>> {
        return tags.map { list -> list.sortedByDescending { it.usageCount } }
    }

    override suspend fun searchByPrefix(query: String, limit: Int): List<Tag> {
        return tags.value
            .filter { it.name.startsWith(query, ignoreCase = true) }
            .take(limit)
    }

    override suspend fun incrementUsageCount(name: String) {
        val tag = getByName(name)
        if (tag != null) {
            update(tag.copy(usageCount = tag.usageCount + 1))
        }
    }

    override suspend fun decrementUsageCount(name: String) {
        val tag = getByName(name)
        if (tag != null) {
            update(tag.copy(usageCount = maxOf(0, tag.usageCount - 1)))
        }
    }

    override suspend fun updateColor(name: String, color: String) {
        val tag = getByName(name)
        if (tag != null) {
            update(tag.copy(color = color))
        }
    }

    override suspend fun getCount(): Int = tags.value.size
}
