package com.pandaer.knot.presentation.timeline

import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import com.pandaer.knot.domain.usecase.FakeNoteRepository
import com.pandaer.knot.domain.usecase.GetTimelineItemsUseCase
import com.pandaer.knot.domain.usecase.ToggleTodoStatusUseCase
import com.pandaer.knot.util.MainDispatcherRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * Unit tests for TimelineViewModel.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class TimelineViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var noteRepository: FakeNoteRepository
    private lateinit var getTimelineItemsUseCase: GetTimelineItemsUseCase
    private lateinit var toggleTodoStatusUseCase: ToggleTodoStatusUseCase
    private lateinit var viewModel: TimelineViewModel

    @Before
    fun setup() {
        noteRepository = FakeNoteRepository()
        getTimelineItemsUseCase = GetTimelineItemsUseCase(noteRepository)
        toggleTodoStatusUseCase = ToggleTodoStatusUseCase(noteRepository)
        viewModel = TimelineViewModel(getTimelineItemsUseCase, noteRepository, toggleTodoStatusUseCase)
    }

    @Test
    fun `initial state has empty items and is not loading after init`() {
        // With UnconfinedTestDispatcher, the init block runs immediately
        // So the state will already be updated with the flow emission
        val initialState = viewModel.uiState.value
        assertFalse("Initial state should not be loading after flow emits", initialState.isLoading)
        assertTrue("Initial items should be empty (empty repository)", initialState.items.isEmpty())
        assertTrue("Initial totalCount should be 0", initialState.totalCount == 0)
        assertFalse("Initial isLoadingMore should be false", initialState.isLoadingMore)
    }

    @Test
    fun `state shows items when repository emits list`() = runTest {
        // Insert some test items
        val testItems = listOf(
            NoteItem(content = "Test Note 1", type = ItemType.NOTE),
            NoteItem(content = "Test Todo 1", type = ItemType.TODO),
            NoteItem(content = "Test Note 2", type = ItemType.NOTE)
        )

        // Use for loop with yield to ensure items are inserted
        for (item in testItems) {
            noteRepository.insert(item)
        }

        // Create a new ViewModel after inserting items to avoid async issues
        val newViewModel = TimelineViewModel(getTimelineItemsUseCase, noteRepository, toggleTodoStatusUseCase)

        // With UnconfinedTestDispatcher, init block runs immediately
        val state = newViewModel.uiState.value
        assertFalse("State should not be loading", state.isLoading)
        assertTrue("Items should be present", state.items.size == testItems.size)
        assertTrue("Total count should match", state.totalCount == testItems.size)
        assertTrue("End should be reached when all items loaded", state.endReached)
    }

    @Test
    fun `state shows empty view when repository emits empty list`() = runTest {
        // Repository is empty by default

        // Wait for the state to be updated
        kotlinx.coroutines.delay(100) // Give time for flow to emit

        val state = viewModel.uiState.value
        assertFalse("State should not be loading", state.isLoading)
        assertTrue("Items should be empty", state.items.isEmpty())
        assertTrue("isEmpty should be true when no items", state.isEmpty)
        assertFalse("isError should be false when no error", state.isError)
    }

    @Test
    fun `onToggleTodoStatus calls ToggleTodoStatusUseCase`() = runTest {
        // Insert a test todo
        val testTodo = NoteItem(
            id = "test-todo-id",
            content = "Test Todo",
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE
        )
        noteRepository.insert(testTodo)

        // Wait for items to load
        kotlinx.coroutines.delay(100)

        // Toggle the todo status
        viewModel.onToggleTodoStatus("test-todo-id")

        // Give time for the toggle to complete and flow to update
        kotlinx.coroutines.delay(100)

        // Verify the status was toggled
        val updatedItem = noteRepository.getById("test-todo-id")
        assertTrue("Todo status should be toggled to DONE", updatedItem?.status == ItemStatus.DONE)

        // Toggle back
        viewModel.onToggleTodoStatus("test-todo-id")
        kotlinx.coroutines.delay(100)

        val toggledBackItem = noteRepository.getById("test-todo-id")
        assertTrue("Todo status should be toggled back to ACTIVE", toggledBackItem?.status == ItemStatus.ACTIVE)
    }

    @Test
    fun `clearError removes error from state`() = runTest {
        // Create a failing repository
        val failingRepository = FailingNoteRepository()
        val failingGetTimelineItemsUseCase = GetTimelineItemsUseCase(failingRepository)
        val failingToggleTodoStatusUseCase = ToggleTodoStatusUseCase(failingRepository)
        val failingViewModel = TimelineViewModel(
            failingGetTimelineItemsUseCase,
            failingRepository,
            failingToggleTodoStatusUseCase
        )

        // Wait for error
        kotlinx.coroutines.delay(100)

        val stateWithError = failingViewModel.uiState.value
        assertTrue("Error should be set", stateWithError.error != null)

        // Clear error
        failingViewModel.clearError()

        val stateAfterClear = failingViewModel.uiState.value
        assertFalse("Error should be cleared", stateAfterClear.error != null)
    }
}

/**
 * Fake repository that always throws an exception, used for testing error handling.
 */
class FailingNoteRepository : com.pandaer.knot.domain.repository.NoteRepository {
    override suspend fun insert(item: NoteItem) {
        throw RuntimeException("Test failure")
    }

    override suspend fun update(item: NoteItem) {
        throw RuntimeException("Test failure")
    }

    override suspend fun delete(item: NoteItem) {
        throw RuntimeException("Test failure")
    }

    override suspend fun deleteById(id: String) {
        throw RuntimeException("Test failure")
    }

    override suspend fun getById(id: String): NoteItem? {
        throw RuntimeException("Test failure")
    }

    override fun getAllFlow(): kotlinx.coroutines.flow.Flow<List<NoteItem>> =
        kotlinx.coroutines.flow.flow {
            throw RuntimeException("Test failure")
        }

    override suspend fun getItemsPaginated(limit: Int, offset: Int): List<NoteItem> {
        throw RuntimeException("Test failure")
    }

    override fun getByTypeFlow(type: ItemType): kotlinx.coroutines.flow.Flow<List<NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override fun getByStatusFlow(status: ItemStatus): kotlinx.coroutines.flow.Flow<List<NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override fun getByTypeAndStatusFlow(
        type: ItemType,
        status: ItemStatus
    ): kotlinx.coroutines.flow.Flow<List<NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override fun getByTagFlow(tag: String): kotlinx.coroutines.flow.Flow<List<NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override fun searchFlow(query: String): kotlinx.coroutines.flow.Flow<List<NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override suspend fun getCount(): Int {
        throw RuntimeException("Test failure")
    }

    override suspend fun getActiveTodoCount(): Int {
        throw RuntimeException("Test failure")
    }
}
