package com.pandaer.knot.data.repository.mapper

import com.pandaer.knot.data.local.entity.TagEntity
import com.pandaer.knot.domain.model.Tag

/**
 * Mapper functions for converting between TagEntity and Tag domain model.
 */
object TagMapper {

    fun toEntity(tag: Tag): TagEntity {
        return TagEntity(
            name = tag.name,
            color = tag.color,
            usageCount = tag.usageCount,
            lastUsedAt = tag.lastUsedAt
        )
    }

    fun toDomain(entity: TagEntity): Tag {
        return Tag(
            name = entity.name,
            color = entity.color,
            usageCount = entity.usageCount,
            lastUsedAt = entity.lastUsedAt
        )
    }

    fun toDomainList(entities: List<TagEntity>): List<Tag> {
        return entities.map { toDomain(it) }
    }
}
