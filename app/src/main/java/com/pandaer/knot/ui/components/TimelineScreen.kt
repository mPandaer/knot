package com.pandaer.knot.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import com.pandaer.knot.presentation.timeline.TimelineUiState

/**
 * The main timeline screen component that displays a list of note and todo items.
 *
 * @param uiState The UI state containing the list of items and loading states
 * @param onToggleTodo Callback when a todo checkbox is clicked
 */
@Composable
fun TimelineScreen(
    uiState: TimelineUiState,
    onToggleTodo: (NoteItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        when {
            uiState.isLoading -> {
                // Loading state
                LoadingView()
            }
            uiState.items.isEmpty() -> {
                // Empty state
                EmptyView()
            }
            else -> {
                // Content state
                TimelineList(
                    items = uiState.items,
                    onToggleTodo = onToggleTodo
                )
            }
        }
    }
}

@Composable
private fun LoadingView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Loading...",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
private fun EmptyView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "No items yet",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Start by adding a note or todo below",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun TimelineList(
    items: List<NoteItem>,
    onToggleTodo: (NoteItem) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 8.dp)
    ) {
        items(
            items = items,
            key = { it.id }
        ) { item ->
            when (item.type) {
                ItemType.NOTE -> NoteCard(item = item)
                ItemType.TODO -> TodoCard(
                    item = item,
                    onToggle = { onToggleTodo(item) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TimelineScreenPreview_Empty() {
    TimelineScreen(
        uiState = TimelineUiState(
            items = emptyList(),
            isLoading = false
        ),
        onToggleTodo = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun TimelineScreenPreview_WithItems() {
    val items = listOf(
        NoteItem(
            id = "1",
            content = "Welcome to Knot!",
            type = ItemType.NOTE,
            status = ItemStatus.ACTIVE
        ),
        NoteItem(
            id = "2",
            content = "Try adding a todo",
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE
        ),
        NoteItem(
            id = "3",
            content = "Completed task",
            type = ItemType.TODO,
            status = ItemStatus.DONE
        )
    )

    TimelineScreen(
        uiState = TimelineUiState(
            items = items,
            isLoading = false
        ),
        onToggleTodo = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun TimelineScreenPreview_Loading() {
    TimelineScreen(
        uiState = TimelineUiState(
            items = emptyList(),
            isLoading = true
        ),
        onToggleTodo = {}
    )
}
