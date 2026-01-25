package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.Tag
import com.pandaer.knot.domain.model.TagPalette
import com.pandaer.knot.domain.repository.TagRepository
import javax.inject.Inject

/**
 * Use case for creating tags with automatic color assignment.
 * Ensures idempotency - if a tag with the same name exists, it returns the existing tag.
 */
class CreateTagUseCase @Inject constructor(
    private val tagRepository: TagRepository
) {
    /**
     * Creates a new tag or returns an existing one.
     *
     * @param name The tag name (case-sensitive)
     * @param color Optional color. If not provided, a random color from the palette is assigned.
     * @return The created or existing Tag
     */
    suspend operator fun invoke(name: String, color: String? = null): Tag {
        // Check if tag already exists (idempotency)
        val existingTag = tagRepository.getByName(name)
        if (existingTag != null) {
            return existingTag
        }

        // Create new tag with random color if not provided
        val tagColor = color ?: TagPalette.getRandomColor()
        val newTag = Tag(
            name = name,
            color = tagColor,
            usageCount = 0,
            lastUsedAt = System.currentTimeMillis()
        )

        tagRepository.insert(newTag)
        return newTag
    }
}
