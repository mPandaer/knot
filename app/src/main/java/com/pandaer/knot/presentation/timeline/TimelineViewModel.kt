package com.pandaer.knot.presentation.timeline

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pandaer.knot.domain.repository.NoteRepository
import com.pandaer.knot.domain.usecase.GetTimelineItemsUseCase
import com.pandaer.knot.domain.usecase.ToggleTodoStatusUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the timeline feed.
 * Manages the list of timeline items, loading states, and user actions.
 *
 * Uses GetTimelineItemsUseCase for pagination support and data access.
 * For v1, observes all items via repository flow - pagination to be implemented in future phases.
 */
@HiltViewModel
class TimelineViewModel @Inject constructor(
    private val getTimelineItemsUseCase: GetTimelineItemsUseCase,
    noteRepository: NoteRepository,
    private val toggleTodoStatusUseCase: ToggleTodoStatusUseCase
) : ViewModel() {

    companion object {
        const val PAGE_SIZE = 20
    }

    private val _uiState = MutableStateFlow(TimelineUiState())
    val uiState: StateFlow<TimelineUiState> = _uiState.asStateFlow()

    // Pagination state
    private var currentOffset = 0

    init {
        // Load total count
        loadTotalCount()

        // Observe timeline items from the repository
        // TODO: Implement proper pagination using GetTimelineItemsUseCase.loadPage()
        // For v1, we observe all items. In future phases, this will be replaced with
        // incremental pagination to handle large datasets (1000+ items) efficiently.
        viewModelScope.launch {
            noteRepository.getAllFlow()
                .catch { e ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isLoadingMore = false,
                        error = e.message ?: "Failed to load items"
                    )
                }
                .collect { items ->
                    _uiState.value = _uiState.value.copy(
                        items = items,
                        isLoading = false,
                        isLoadingMore = false,
                        endReached = items.size >= _uiState.value.totalCount,
                        error = null
                    )
                }
        }
    }

    /**
     * Loads the total count of items in the timeline.
     * Used to determine if we've reached the end of pagination.
     */
    private fun loadTotalCount() {
        viewModelScope.launch {
            try {
                val count = getTimelineItemsUseCase.getTotalCount()
                _uiState.value = _uiState.value.copy(totalCount = count)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to load item count"
                )
            }
        }
    }

    /**
     * Loads more items when scrolling near the end of the list.
     * Called by the UI when implementing infinite scroll.
     *
     * TODO: Implement in Phase 3.2+ when TimelineScreen with LazyColumn is added
     * This method will:
     * 1. Set isLoadingMore = true
     * 2. Call getTimelineItemsUseCase.loadPage(PAGE_SIZE, currentOffset)
     * 3. Append new items to existing list
     * 4. Update currentOffset += PAGE_SIZE
     * 5. Set endReached = true if returned items < PAGE_SIZE
     */
    fun onLoadMore() {
        // TODO: Implement pagination in Phase 3.2
        // For now, we observe all items via getAllFlow()
    }

    /**
     * Called when the user toggles the completion status of a todo item.
     * Fires and forgets - the database update will trigger a new flow emission.
     */
    fun onToggleTodoStatus(todoId: String) {
        viewModelScope.launch {
            try {
                toggleTodoStatusUseCase(todoId)
                // No need to manually update state - the flow will emit new data
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to toggle todo status"
                )
            }
        }
    }

    /**
     * Clears any error message from the UI state.
     * Called after the user has been notified of an error.
     */
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
