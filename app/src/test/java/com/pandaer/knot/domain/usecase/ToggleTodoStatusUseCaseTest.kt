package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for ToggleTodoStatusUseCase.
 */
class ToggleTodoStatusUseCaseTest {

    private lateinit var noteRepository: FakeNoteRepository
    private lateinit var toggleTodoStatusUseCase: ToggleTodoStatusUseCase

    @Before
    fun setup() {
        noteRepository = FakeNoteRepository()
        toggleTodoStatusUseCase = ToggleTodoStatusUseCase(noteRepository)
    }

    @Test
    fun `invoke toggles ACTIVE todo to DONE`() = runTest {
        val todo = NoteItem(
            id = "1",
            content = "Active todo",
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE
        )
        noteRepository.insert(todo)

        toggleTodoStatusUseCase.invoke(todo.id)

        val updatedItem = noteRepository.getById(todo.id)
        assert(updatedItem?.status == ItemStatus.DONE)
    }

    @Test
    fun `invoke toggles DONE todo to ACTIVE`() = runTest {
        val todo = NoteItem(
            id = "2",
            content = "Completed todo",
            type = ItemType.TODO,
            status = ItemStatus.DONE
        )
        noteRepository.insert(todo)

        toggleTodoStatusUseCase.invoke(todo.id)

        val updatedItem = noteRepository.getById(todo.id)
        assert(updatedItem?.status == ItemStatus.ACTIVE)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `invoke throws exception for NOTE type items`() = runTest {
        val note = NoteItem(
            id = "3",
            content = "Regular note",
            type = ItemType.NOTE,
            status = ItemStatus.ACTIVE
        )
        noteRepository.insert(note)

        toggleTodoStatusUseCase.invoke(note.id)
    }

    @Test
    fun `invoke handles non-existent item gracefully`() = runTest {
        // Attempting to toggle a non-existent item should not throw an exception
        // The repository's update method handles missing items silently
        toggleTodoStatusUseCase.invoke("non-existent-id")

        // Verify no exception was thrown and repository state is unchanged
        assert(noteRepository.getCount() == 0)
    }
}
