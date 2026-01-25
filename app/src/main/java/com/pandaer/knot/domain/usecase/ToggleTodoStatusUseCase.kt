package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.repository.NoteRepository
import javax.inject.Inject

/**
 * Use case for toggling the completion status of a Todo item.
 * Switches between ACTIVE and DONE states.
 */
class ToggleTodoStatusUseCase @Inject constructor(
    private val noteRepository: NoteRepository
) {
    /**
     * Toggles the status of a todo item between ACTIVE and DONE.
     *
     * @param todoId The ID of the todo item to toggle
     * @throws IllegalArgumentException if the item is not a TODO type
     */
    suspend operator fun invoke(todoId: String) {
        val item = noteRepository.getById(todoId) ?: return

        require(item.type == ItemType.TODO) {
            "Cannot toggle status: item is of type ${item.type}, only TODO items can be toggled"
        }

        val newStatus = if (item.status == ItemStatus.ACTIVE) {
            ItemStatus.DONE
        } else {
            ItemStatus.ACTIVE
        }

        val updatedItem = item.copy(status = newStatus)
        noteRepository.update(updatedItem)
    }
}
