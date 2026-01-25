package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for CreateTodoUseCase.
 */
class CreateTodoUseCaseTest {

    private lateinit var noteRepository: FakeNoteRepository
    private lateinit var tagRepository: FakeTagRepository
    private lateinit var createTagUseCase: CreateTagUseCase
    private lateinit var createTodoUseCase: CreateTodoUseCase

    @Before
    fun setup() {
        noteRepository = FakeNoteRepository()
        tagRepository = FakeTagRepository()
        createTagUseCase = CreateTagUseCase(tagRepository)
        createTodoUseCase = CreateTodoUseCase(noteRepository, createTagUseCase)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `invoke with empty content throws IllegalArgumentException`() = runTest {
        createTodoUseCase.invoke("")
    }

    @Test(expected = IllegalArgumentException::class)
    fun `invoke with blank content throws IllegalArgumentException`() = runTest {
        createTodoUseCase.invoke("   ")
    }

    @Test
    fun `invoke with valid content creates todo with defaults`() = runTest {
        val content = "Buy groceries"

        createTodoUseCase.invoke(content)

        val insertedItem = noteRepository.insertedItems.first()
        assert(insertedItem.content == content)
        assert(insertedItem.type == ItemType.TODO)
        assert(insertedItem.status == ItemStatus.ACTIVE)
        assert(insertedItem.tags.isEmpty())
        assert(insertedItem.remindedAt == null)
    }

    @Test
    fun `invoke with content and tags creates todo with tags`() = runTest {
        val content = "Complete project"
        val tags = listOf("work", "urgent")

        createTodoUseCase.invoke(content, tags)

        val insertedItem = noteRepository.insertedItems.first()
        assert(insertedItem.content == content)
        assert(insertedItem.type == ItemType.TODO)
        assert(insertedItem.tags == tags)
    }

    @Test
    fun `invoke with future reminder creates todo with reminder`() = runTest {
        val content = "Call mom"
        val futureReminder = System.currentTimeMillis() + 3600000 // 1 hour from now

        createTodoUseCase.invoke(content, remindedAt = futureReminder)

        val insertedItem = noteRepository.insertedItems.first()
        assert(insertedItem.content == content)
        assert(insertedItem.remindedAt == futureReminder)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `invoke with past reminder throws IllegalArgumentException`() = runTest {
        val pastReminder = System.currentTimeMillis() - 1000 // 1 second ago

        createTodoUseCase.invoke("Todo with past reminder", remindedAt = pastReminder)
    }

    @Test
    fun `invoke sets timestamp`() = runTest {
        val beforeTime = System.currentTimeMillis()

        createTodoUseCase.invoke("Test todo")

        val afterTime = System.currentTimeMillis()
        val insertedItem = noteRepository.insertedItems.first()
        assert(insertedItem.createdAt >= beforeTime)
        assert(insertedItem.createdAt <= afterTime)
    }
}
