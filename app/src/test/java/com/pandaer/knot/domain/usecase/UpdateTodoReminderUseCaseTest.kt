package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for UpdateTodoReminderUseCase.
 */
class UpdateTodoReminderUseCaseTest {

    private lateinit var noteRepository: FakeNoteRepository
    private lateinit var updateTodoReminderUseCase: UpdateTodoReminderUseCase

    @Before
    fun setup() {
        noteRepository = FakeNoteRepository()
        updateTodoReminderUseCase = UpdateTodoReminderUseCase(noteRepository)
    }

    @Test
    fun `invoke sets future reminder on todo`() = runTest {
        val todo = NoteItem(
            id = "1",
            content = "Todo with reminder",
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE,
            remindedAt = null
        )
        noteRepository.insert(todo)

        val futureReminder = System.currentTimeMillis() + 7200000 // 2 hours from now
        updateTodoReminderUseCase.invoke(todo.id, futureReminder)

        val updatedItem = noteRepository.getById(todo.id)
        assert(updatedItem?.remindedAt == futureReminder)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `invoke throws exception for past reminder time`() = runTest {
        val todo = NoteItem(
            id = "2",
            content = "Todo",
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE
        )
        noteRepository.insert(todo)

        val pastReminder = System.currentTimeMillis() - 1000 // 1 second ago
        updateTodoReminderUseCase.invoke(todo.id, pastReminder)
    }

    @Test
    fun `invoke clears reminder when null is provided`() = runTest {
        val todo = NoteItem(
            id = "3",
            content = "Todo with existing reminder",
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE,
            remindedAt = System.currentTimeMillis() + 3600000
        )
        noteRepository.insert(todo)

        updateTodoReminderUseCase.invoke(todo.id, null)

        val updatedItem = noteRepository.getById(todo.id)
        assert(updatedItem?.remindedAt == null)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `invoke throws exception for NOTE type items`() = runTest {
        val note = NoteItem(
            id = "4",
            content = "Regular note",
            type = ItemType.NOTE,
            status = ItemStatus.ACTIVE
        )
        noteRepository.insert(note)

        val futureReminder = System.currentTimeMillis() + 3600000
        updateTodoReminderUseCase.invoke(note.id, futureReminder)
    }

    @Test
    fun `invoke updates existing reminder to new future time`() = runTest {
        val originalReminder = System.currentTimeMillis() + 3600000 // 1 hour from now
        val todo = NoteItem(
            id = "5",
            content = "Todo with reminder",
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE,
            remindedAt = originalReminder
        )
        noteRepository.insert(todo)

        val newReminder = System.currentTimeMillis() + 86400000 // 24 hours from now
        updateTodoReminderUseCase.invoke(todo.id, newReminder)

        val updatedItem = noteRepository.getById(todo.id)
        assert(updatedItem?.remindedAt == newReminder)
    }
}
