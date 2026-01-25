package com.pandaer.knot.domain.usecase

import com.pandaer.knot.domain.model.NoteItem
import com.pandaer.knot.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Use case for retrieving timeline items with pagination support.
 * Supports both paginated loading for performance and reactive updates for data changes.
 *
 * This implements the "mixed stream pagination" requirement from the roadmap,
 * ensuring 60fps scrolling with 1000+ items as specified in project constraints.
 */
class GetTimelineItemsUseCase @Inject constructor(
    private val noteRepository: NoteRepository
) {
    /**
     * Loads a specific page of timeline items.
     * Used for implementing lazy loading in the UI (LazyColumn).
     *
     * @param limit Maximum number of items to return
     * @param offset Number of items to skip
     * @return List of note items for the requested page
     */
    suspend fun loadPage(limit: Int, offset: Int): List<NoteItem> {
        require(limit > 0) { "Limit must be greater than 0" }
        require(offset >= 0) { "Offset must be non-negative" }

        return noteRepository.getItemsPaginated(limit, offset)
    }

    /**
     * Observes changes to the timeline data.
     * Returns a flow that emits the total count whenever the underlying data changes.
     * This allows the UI to detect when new items are added or existing items are modified.
     *
     * @return Flow emitting the total number of items in the timeline
     */
    fun observeDataChanges(): Flow<Int> {
        return noteRepository.getAllFlow().map { it.size }
    }

    /**
     * Gets the total count of items in the timeline.
     * Useful for calculating pagination boundaries.
     *
     * @return Total number of items
     */
    suspend fun getTotalCount(): Int {
        return noteRepository.getCount()
    }
}
