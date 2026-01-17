package com.pandaer.knot.domain.usecase

import app.cash.turbine.test
import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for GetTimelineItemsUseCase with pagination support.
 */
class GetTimelineItemsUseCaseTest {

    private lateinit var noteRepository: FakeNoteRepository
    private lateinit var getTimelineItemsUseCase: GetTimelineItemsUseCase

    @Before
    fun setup() {
        noteRepository = FakeNoteRepository()
        getTimelineItemsUseCase = GetTimelineItemsUseCase(noteRepository)
    }

    // loadPage tests

    @Test
    fun `loadPage returns empty list when repository is empty`() = runTest {
        val items = getTimelineItemsUseCase.loadPage(limit = 10, offset = 0)

        assert(items.isEmpty())
    }

    @Test
    fun `loadPage returns correct number of items when limit is specified`() = runTest {
        // Insert 20 items
        repeat(20) { index ->
            noteRepository.insert(
                NoteItem(
                    id = "id_$index",
                    content = "Note $index",
                    type = ItemType.NOTE
                )
            )
        }

        val items = getTimelineItemsUseCase.loadPage(limit = 10, offset = 0)

        assert(items.size == 10)
    }

    @Test
    fun `loadPage returns correct items with offset`() = runTest {
        // Insert items with predictable IDs
        val note1 = NoteItem(id = "1", content = "First", type = ItemType.NOTE)
        val note2 = NoteItem(id = "2", content = "Second", type = ItemType.NOTE)
        val note3 = NoteItem(id = "3", content = "Third", type = ItemType.NOTE)

        noteRepository.insert(note1)
        noteRepository.insert(note2)
        noteRepository.insert(note3)

        val items = getTimelineItemsUseCase.loadPage(limit = 2, offset = 1)

        assert(items.size == 2)
        // Should skip first item and return second and third
        assert(items[0] == note2)
        assert(items[1] == note3)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `loadPage throws exception when limit is zero`() = runTest {
        getTimelineItemsUseCase.loadPage(limit = 0, offset = 0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `loadPage throws exception when limit is negative`() = runTest {
        getTimelineItemsUseCase.loadPage(limit = -1, offset = 0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `loadPage throws exception when offset is negative`() = runTest {
        getTimelineItemsUseCase.loadPage(limit = 10, offset = -1)
    }

    @Test
    fun `loadPage handles mixed item types correctly`() = runTest {
        val note = NoteItem(id = "1", content = "A note", type = ItemType.NOTE)
        val todo = NoteItem(id = "2", content = "A todo", type = ItemType.TODO)

        noteRepository.insert(note)
        noteRepository.insert(todo)

        val items = getTimelineItemsUseCase.loadPage(limit = 10, offset = 0)

        assert(items.size == 2)
        assert(items.any { it.type == ItemType.NOTE })
        assert(items.any { it.type == ItemType.TODO })
    }

    // observeDataChanges tests

    @Test
    fun `observeDataChanges emits zero initially when repository is empty`() = runTest {
        getTimelineItemsUseCase.observeDataChanges().test {
            val count = awaitItem()
            assert(count == 0)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `observeDataChanges emits count updates when items are added`() = runTest {
        getTimelineItemsUseCase.observeDataChanges().test {
            // Initial empty state
            assert(awaitItem() == 0)

            // Insert first note
            noteRepository.insert(
                NoteItem(id = "1", content = "First note", type = ItemType.NOTE)
            )
            assert(awaitItem() == 1)

            // Insert second note
            noteRepository.insert(
                NoteItem(id = "2", content = "Second note", type = ItemType.NOTE)
            )
            assert(awaitItem() == 2)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `observeDataChanges emits count updates when items are deleted`() = runTest {
        val note = NoteItem(id = "1", content = "Test note", type = ItemType.NOTE)
        noteRepository.insert(note)

        getTimelineItemsUseCase.observeDataChanges().test {
            assert(awaitItem() == 1)

            noteRepository.delete(note)
            assert(awaitItem() == 0)

            cancelAndIgnoreRemainingEvents()
        }
    }

    // getTotalCount tests

    @Test
    fun `getTotalCount returns zero when repository is empty`() = runTest {
        val count = getTimelineItemsUseCase.getTotalCount()

        assert(count == 0)
    }

    @Test
    fun `getTotalCount returns correct count after insertions`() = runTest {
        repeat(15) { index ->
            noteRepository.insert(
                NoteItem(
                    id = "id_$index",
                    content = "Note $index",
                    type = ItemType.NOTE
                )
            )
        }

        val count = getTimelineItemsUseCase.getTotalCount()

        assert(count == 15)
    }

    // Integration test: pagination workflow

    @Test
    fun `pagination workflow loads items correctly across multiple pages`() = runTest {
        // Insert 25 items
        repeat(25) { index ->
            noteRepository.insert(
                NoteItem(
                    id = "id_$index",
                    content = "Note $index",
                    type = ItemType.NOTE
                )
            )
        }

        // Verify total count
        val totalCount = getTimelineItemsUseCase.getTotalCount()
        assert(totalCount == 25)

        // Load first page (10 items)
        val page1 = getTimelineItemsUseCase.loadPage(limit = 10, offset = 0)
        assert(page1.size == 10)

        // Load second page (10 items)
        val page2 = getTimelineItemsUseCase.loadPage(limit = 10, offset = 10)
        assert(page2.size == 10)

        // Load third page (5 remaining items)
        val page3 = getTimelineItemsUseCase.loadPage(limit = 10, offset = 20)
        assert(page3.size == 5)

        // Verify no overlap between pages
        val allIds = (page1 + page2 + page3).map { it.id }.toSet()
        assert(allIds.size == 25)
    }
}
