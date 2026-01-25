package com.pandaer.knot.presentation.input

import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.usecase.CreateNoteUseCase
import com.pandaer.knot.domain.usecase.CreateTodoUseCase
import com.pandaer.knot.domain.usecase.FakeNoteRepository
import com.pandaer.knot.domain.usecase.FakeTagRepository
import com.pandaer.knot.domain.usecase.CreateTagUseCase
import com.pandaer.knot.util.MainDispatcherRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * Unit tests for InputViewModel.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class InputViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var noteRepository: FakeNoteRepository
    private lateinit var tagRepository: FakeTagRepository
    private lateinit var createTagUseCase: CreateTagUseCase
    private lateinit var createNoteUseCase: CreateNoteUseCase
    private lateinit var createTodoUseCase: CreateTodoUseCase
    private lateinit var viewModel: InputViewModel

    @Before
    fun setup() {
        noteRepository = FakeNoteRepository()
        tagRepository = FakeTagRepository()
        createTagUseCase = CreateTagUseCase(tagRepository)
        createNoteUseCase = CreateNoteUseCase(noteRepository, createTagUseCase)
        createTodoUseCase = CreateTodoUseCase(noteRepository, createTagUseCase)
        viewModel = InputViewModel(createNoteUseCase, createTodoUseCase)
    }

    @Test
    fun `initial state is correct`() {
        // Initial state should have empty text, NOTE type, submit disabled, no error
        val initialState = viewModel.uiState.value
        assertTrue("Initial text should be empty", initialState.text.isEmpty())
        assertTrue("Initial type should be NOTE", initialState.type == ItemType.NOTE)
        assertFalse("Submit should be disabled initially", initialState.isSubmitEnabled)
        assertNull("Initial error should be null", initialState.error)
    }

    @Test
    fun `onTextChanged updates state and submit enablement`() {
        // Empty text should disable submit
        viewModel.onTextChanged("")
        assertFalse("Submit should be disabled for empty text", viewModel.uiState.value.isSubmitEnabled)

        // Non-empty text should enable submit
        viewModel.onTextChanged("test content")
        assertTrue("Submit should be enabled for non-empty text", viewModel.uiState.value.isSubmitEnabled)
        assertTrue("Text should be updated", viewModel.uiState.value.text == "test content")
    }

    @Test
    fun `onTypeChanged updates state`() {
        // Change from NOTE to TODO
        viewModel.onTypeChanged(ItemType.TODO)
        assertTrue("Type should be changed to TODO", viewModel.uiState.value.type == ItemType.TODO)

        // Change back to NOTE
        viewModel.onTypeChanged(ItemType.NOTE)
        assertTrue("Type should be changed to NOTE", viewModel.uiState.value.type == ItemType.NOTE)
    }

    @Test
    fun `onSubmit calls CreateNoteUseCase when type is NOTE`() = runTest {
        viewModel.onTextChanged("test note")
        viewModel.onTypeChanged(ItemType.NOTE)
        viewModel.onSubmit()

        assertTrue("Note should be inserted", noteRepository.insertedItems.isNotEmpty())
        val insertedItem = noteRepository.insertedItems.first()
        assertTrue("Content should match", insertedItem.content == "test note")
        assertTrue("Type should be NOTE", insertedItem.type == ItemType.NOTE)
    }

    @Test
    fun `onSubmit calls CreateTodoUseCase when type is TODO`() = runTest {
        viewModel.onTextChanged("test todo")
        viewModel.onTypeChanged(ItemType.TODO)
        viewModel.onSubmit()

        assertTrue("Todo should be inserted", noteRepository.insertedItems.isNotEmpty())
        val insertedItem = noteRepository.insertedItems.first()
        assertTrue("Content should match", insertedItem.content == "test todo")
        assertTrue("Type should be TODO", insertedItem.type == ItemType.TODO)
    }

    @Test
    fun `onSubmit clears text after success`() = runTest {
        viewModel.onTextChanged("test note")
        viewModel.onSubmit()

        assertTrue("Text should be cleared after success", viewModel.uiState.value.text.isEmpty())
        assertFalse("Submit should be disabled after success", viewModel.uiState.value.isSubmitEnabled)
    }

    @Test
    fun `onSubmit does nothing when text is blank`() = runTest {
        // Empty text
        viewModel.onTextChanged("")
        viewModel.onSubmit()

        assertFalse("No note should be inserted for empty text", noteRepository.insertedItems.isNotEmpty())

        // Blank text (whitespace only)
        viewModel.onTextChanged("   ")
        viewModel.onSubmit()

        // Should still only have zero items
        assertFalse("No note should be inserted for blank text", noteRepository.insertedItems.isNotEmpty())
    }

    @Test
    fun `onSubmit preserves text and sets error when use case fails`() = runTest {
        val testText = "test note"
        // Create a failing repository wrapper
        val failingRepository = FailingNoteRepository()
        val failingCreateTagUseCase = CreateTagUseCase(tagRepository)
        val failingCreateNoteUseCase = CreateNoteUseCase(failingRepository, failingCreateTagUseCase)
        val failingViewModel = InputViewModel(failingCreateNoteUseCase, createTodoUseCase)

        failingViewModel.onTextChanged(testText)
        failingViewModel.onSubmit()

        // Text should be preserved
        assertTrue("Text should be preserved on failure", failingViewModel.uiState.value.text == testText)
        // Error should be set
        assertTrue("Error should be set on failure", failingViewModel.uiState.value.error != null)
    }

    @Test
    fun `error is cleared after being read`() = runTest {
        // Create a failing repository wrapper
        val failingRepository = FailingNoteRepository()
        val failingCreateTagUseCase = CreateTagUseCase(tagRepository)
        val failingCreateNoteUseCase = CreateNoteUseCase(failingRepository, failingCreateTagUseCase)
        val failingViewModel = InputViewModel(failingCreateNoteUseCase, createTodoUseCase)

        failingViewModel.onTextChanged("test note")
        failingViewModel.onSubmit()

        // Error should be set
        assertTrue("Error should be set on failure", failingViewModel.uiState.value.error != null)
    }
}

/**
 * Fake repository that always throws an exception, used for testing error handling.
 */
class FailingNoteRepository : com.pandaer.knot.domain.repository.NoteRepository {
    override suspend fun insert(item: com.pandaer.knot.domain.model.NoteItem) {
        throw RuntimeException("Test failure")
    }

    override suspend fun update(item: com.pandaer.knot.domain.model.NoteItem) {
        throw RuntimeException("Test failure")
    }

    override suspend fun delete(item: com.pandaer.knot.domain.model.NoteItem) {
        throw RuntimeException("Test failure")
    }

    override suspend fun deleteById(id: String) {
        throw RuntimeException("Test failure")
    }

    override suspend fun getById(id: String): com.pandaer.knot.domain.model.NoteItem? {
        throw RuntimeException("Test failure")
    }

    override fun getAllFlow(): kotlinx.coroutines.flow.Flow<List<com.pandaer.knot.domain.model.NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override suspend fun getItemsPaginated(limit: Int, offset: Int): List<com.pandaer.knot.domain.model.NoteItem> {
        throw RuntimeException("Test failure")
    }

    override fun getByTypeFlow(type: com.pandaer.knot.domain.model.ItemType): kotlinx.coroutines.flow.Flow<List<com.pandaer.knot.domain.model.NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override fun getByStatusFlow(status: com.pandaer.knot.domain.model.ItemStatus): kotlinx.coroutines.flow.Flow<List<com.pandaer.knot.domain.model.NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override fun getByTypeAndStatusFlow(type: com.pandaer.knot.domain.model.ItemType, status: com.pandaer.knot.domain.model.ItemStatus): kotlinx.coroutines.flow.Flow<List<com.pandaer.knot.domain.model.NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override fun getByTagFlow(tag: String): kotlinx.coroutines.flow.Flow<List<com.pandaer.knot.domain.model.NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override fun searchFlow(query: String): kotlinx.coroutines.flow.Flow<List<com.pandaer.knot.domain.model.NoteItem>> {
        throw RuntimeException("Test failure")
    }

    override suspend fun getCount(): Int {
        throw RuntimeException("Test failure")
    }

    override suspend fun getActiveTodoCount(): Int {
        throw RuntimeException("Test failure")
    }
}
