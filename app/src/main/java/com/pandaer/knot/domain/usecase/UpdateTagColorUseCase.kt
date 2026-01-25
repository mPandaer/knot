package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.Tag
import com.pandaer.knot.domain.model.TagPalette
import com.pandaer.knot.domain.repository.TagRepository

/**
 * Use case for updating a tag's color.
 * Validates that the color is from the predefined palette.
 */
class UpdateTagColorUseCase(
    private val tagRepository: TagRepository
) {
    /**
     * Updates the color of an existing tag.
     *
     * @param name The tag name to update
     * @param newColor The new color (must be from the predefined palette)
     * @return The updated Tag
     * @throws IllegalArgumentException if the color format is invalid
     * @throws NoSuchElementException if the tag does not exist
     */
    suspend operator fun invoke(name: String, newColor: String): Tag {
        // Validate color format
        require(newColor.isNotBlank()) { "Color cannot be blank" }
        require(TagPalette.isValidColor(newColor)) {
            "Invalid color format. Color must be from the predefined palette."
        }

        // Check if tag exists
        val existingTag = tagRepository.getByName(name)
            ?: throw NoSuchElementException("Tag '$name' not found")

        // Update color
        tagRepository.updateColor(name, newColor)

        // Return updated tag
        return existingTag.copy(color = newColor)
    }
}
