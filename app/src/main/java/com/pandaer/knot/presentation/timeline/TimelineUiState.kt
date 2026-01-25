package com.pandaer.knot.presentation.timeline

import com.pandaer.knot.domain.model.NoteItem

/**
 * UI State for the timeline feed.
 * Manages the list of timeline items, loading states, and error messages.
 * Supports pagination for handling large datasets efficiently.
 */
data class TimelineUiState(
    val items: List<NoteItem> = emptyList(),
    val isLoading: Boolean = true,
    val isLoadingMore: Boolean = false,
    val endReached: Boolean = false,
    val totalCount: Int = 0,
    val error: String? = null
) {
    /**
     * Returns true if the timeline is in a loading state (initial or loading more).
     */
    val isAnyLoading: Boolean get() = isLoading || isLoadingMore

    /**
     * Returns true if there are no items to display.
     * Only true when not loading and items list is empty.
     */
    val isEmpty: Boolean get() = !isAnyLoading && items.isEmpty()

    /**
     * Returns true if there has been an error and no items are loaded.
     */
    val isError: Boolean get() = error != null && items.isEmpty()
}
