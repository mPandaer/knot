package com.pandaer.knot.ui.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import com.pandaer.knot.presentation.timeline.TimelineUiState
import org.junit.Rule
import org.junit.Test

class TimelineScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun renders_list_of_items() {
        // Given
        val items = listOf(
            NoteItem(
                id = "1",
                content = "First note",
                type = ItemType.NOTE,
                status = ItemStatus.ACTIVE
            ),
            NoteItem(
                id = "2",
                content = "Second todo",
                type = ItemType.TODO,
                status = ItemStatus.ACTIVE
            )
        )

        val uiState = TimelineUiState(
            items = items,
            isLoading = false,
            isLoadingMore = false,
            endReached = true,
            totalCount = 2,
            error = null
        )

        // When
        composeTestRule.setContent {
            TimelineScreen(
                uiState = uiState,
                onToggleTodo = {}
            )
        }

        // Then - all items should be displayed
        composeTestRule.onNodeWithText("First note")
            .assertIsDisplayed()

        composeTestRule.onNodeWithText("Second todo")
            .assertIsDisplayed()
    }

    @Test
    fun displays_emptyState_when_listIsEmpty() {
        // Given
        val uiState = TimelineUiState(
            items = emptyList(),
            isLoading = false,
            isLoadingMore = false,
            endReached = true,
            totalCount = 0,
            error = null
        )

        // When
        composeTestRule.setContent {
            TimelineScreen(
                uiState = uiState,
                onToggleTodo = {}
            )
        }

        // Then - empty state message should be displayed
        composeTestRule.onNode(hasText(containsRegex = "(?i)empty|no.*item"))
            .assertExists()
    }

    @Test
    fun displays_loadingState_when_isLoading() {
        // Given
        val uiState = TimelineUiState(
            items = emptyList(),
            isLoading = true,
            isLoadingMore = false,
            endReached = false,
            totalCount = 0,
            error = null
        )

        // When
        composeTestRule.setContent {
            TimelineScreen(
                uiState = uiState,
                onToggleTodo = {}
            )
        }

        // Then - loading indicator should be displayed
        composeTestRule.onNode(hasText(containsRegex = "(?i)loading"))
            .assertExists()
    }
}
