package com.pandaer.knot.data.repository.mapper

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.pandaer.knot.data.local.entity.NoteItemEntity
import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem

/**
 * Mapper functions for converting between NoteItemEntity and NoteItem domain model.
 */
object NoteItemMapper {

    private val gson = Gson()
    private val listType = object : TypeToken<List<String>>() {}.type

    fun toEntity(item: NoteItem): NoteItemEntity {
        return NoteItemEntity(
            id = item.id,
            content = item.content,
            type = item.type.name,
            status = item.status.name,
            tags = gson.toJson(item.tags),
            createdAt = item.createdAt,
            remindedAt = item.remindedAt
        )
    }

    fun toDomain(entity: NoteItemEntity): NoteItem {
        val tags: List<String> = try {
            gson.fromJson(entity.tags, listType) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }

        val type = runCatching { ItemType.valueOf(entity.type) }
            .getOrDefault(ItemType.NOTE)
        val status = runCatching { ItemStatus.valueOf(entity.status) }
            .getOrDefault(ItemStatus.ACTIVE)

        return NoteItem(
            id = entity.id,
            content = entity.content,
            type = type,
            status = status,
            tags = tags,
            createdAt = entity.createdAt,
            remindedAt = entity.remindedAt
        )
    }

    fun toDomainList(entities: List<NoteItemEntity>): List<NoteItem> {
        return entities.map { toDomain(it) }
    }
}
