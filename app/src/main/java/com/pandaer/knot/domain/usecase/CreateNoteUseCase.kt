package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import com.pandaer.knot.domain.repository.NoteRepository
import javax.inject.Inject

/**
 * Use case for creating a new note item.
 * Validates input and persists the note to the repository.
 */
class CreateNoteUseCase @Inject constructor(
    private val noteRepository: NoteRepository,
    private val createTagUseCase: CreateTagUseCase
) {
    /**
     * Creates a new note with the given content and optional tags.
     *
     * @param content The note content (must not be empty or blank)
     * @param tags Optional list of tags to associate with the note
     * @throws IllegalArgumentException if content is empty or blank
     */
    suspend operator fun invoke(content: String, tags: List<String> = emptyList()) {
        require(content.isNotBlank()) { "Note content cannot be empty or blank" }

        // Ensure all tags exist before creating the note
        tags.forEach { tagName ->
            createTagUseCase(tagName)
        }

        val noteItem = NoteItem(
            content = content,
            type = ItemType.NOTE,
            status = ItemStatus.ACTIVE,
            tags = tags,
            createdAt = System.currentTimeMillis()
        )

        noteRepository.insert(noteItem)
    }
}
