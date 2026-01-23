package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.repository.NoteRepository

/**
 * Use case for updating the reminder time of a Todo item.
 * Allows setting, updating, or clearing the reminder.
 */
class UpdateTodoReminderUseCase(
    private val noteRepository: NoteRepository
) {
    /**
     * Updates the reminder time for a todo item.
     *
     * @param todoId The ID of the todo item to update
     * @param remindedAt The new reminder timestamp, or null to clear the reminder
     * @throws IllegalArgumentException if the item is not a TODO type or if remindedAt is in the past
     */
    suspend operator fun invoke(todoId: String, remindedAt: Long?) {
        val item = noteRepository.getById(todoId) ?: return

        require(item.type == ItemType.TODO) {
            "Cannot update reminder: item is of type ${item.type}, only TODO items can have reminders"
        }

        // Validate reminder time if provided (not null)
        remindedAt?.let {
            require(it > System.currentTimeMillis()) { "Reminder time must be in the future" }
        }

        val updatedItem = item.copy(remindedAt = remindedAt)
        noteRepository.update(updatedItem)
    }
}
