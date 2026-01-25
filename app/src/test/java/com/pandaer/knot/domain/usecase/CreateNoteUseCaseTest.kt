package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import com.pandaer.knot.domain.repository.NoteRepository
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for CreateNoteUseCase.
 */
class CreateNoteUseCaseTest {

    private lateinit var noteRepository: FakeNoteRepository
    private lateinit var tagRepository: FakeTagRepository
    private lateinit var createTagUseCase: CreateTagUseCase
    private lateinit var createNoteUseCase: CreateNoteUseCase

    @Before
    fun setup() {
        noteRepository = FakeNoteRepository()
        tagRepository = FakeTagRepository()
        createTagUseCase = CreateTagUseCase(tagRepository)
        createNoteUseCase = CreateNoteUseCase(noteRepository, createTagUseCase)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `invoke with empty content throws IllegalArgumentException`() = runTest {
        createNoteUseCase.invoke("")
    }

    @Test(expected = IllegalArgumentException::class)
    fun `invoke with blank content throws IllegalArgumentException`() = runTest {
        createNoteUseCase.invoke("   ")
    }

    @Test
    fun `invoke with valid content creates note successfully`() = runTest {
        val content = "Test note content"

        createNoteUseCase.invoke(content)

        val insertedItem = noteRepository.insertedItems.first()
        assert(insertedItem.content == content)
        assert(insertedItem.type == ItemType.NOTE)
        assert(insertedItem.status == ItemStatus.ACTIVE)
        assert(insertedItem.tags.isEmpty())
    }

    @Test
    fun `invoke with content and tags creates note with tags`() = runTest {
        val content = "Test note with tags"
        val tags = listOf("tag1", "tag2")

        createNoteUseCase.invoke(content, tags)

        val insertedItem = noteRepository.insertedItems.first()
        assert(insertedItem.content == content)
        assert(insertedItem.tags == tags)
    }

    @Test
    fun `invoke sets timestamp`() = runTest {
        val beforeTime = System.currentTimeMillis()

        createNoteUseCase.invoke("Test note")

        val afterTime = System.currentTimeMillis()
        val insertedItem = noteRepository.insertedItems.first()
        assert(insertedItem.createdAt >= beforeTime)
        assert(insertedItem.createdAt <= afterTime)
    }
}
