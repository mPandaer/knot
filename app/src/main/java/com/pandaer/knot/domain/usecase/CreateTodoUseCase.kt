package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import com.pandaer.knot.domain.repository.NoteRepository
import javax.inject.Inject

/**
 * Use case for creating a new Todo item.
 * Validates input and persists the todo to the repository.
 */
class CreateTodoUseCase @Inject constructor(
    private val noteRepository: NoteRepository,
    private val createTagUseCase: CreateTagUseCase
) {
    /**
     * Creates a new todo with the given content and optional parameters.
     *
     * @param content The todo content (must not be empty or blank)
     * @param tags Optional list of tags to associate with the todo
     * @param remindedAt Optional future reminder timestamp
     * @throws IllegalArgumentException if content is empty or blank, or if remindedAt is in the past
     */
    suspend operator fun invoke(
        content: String,
        tags: List<String> = emptyList(),
        remindedAt: Long? = null
    ) {
        require(content.isNotBlank()) { "Todo content cannot be empty or blank" }

        // Validate reminder time if provided
        remindedAt?.let {
            require(it > System.currentTimeMillis()) { "Reminder time must be in the future" }
        }

        // Ensure all tags exist before creating the todo
        tags.forEach { tagName ->
            createTagUseCase(tagName)
        }

        val todoItem = NoteItem(
            content = content,
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE,
            tags = tags,
            createdAt = System.currentTimeMillis(),
            remindedAt = remindedAt
        )

        noteRepository.insert(todoItem)
    }
}
