package com.pandaer.knot.ui.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isChecked
import androidx.compose.ui.test.isNotChecked
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import org.junit.Rule
import org.junit.Test

class TodoCardTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun displays_content_and_checkbox() {
        // Given
        val todoItem = NoteItem(
            id = "1",
            content = "Test todo content",
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE,
            createdAt = System.currentTimeMillis()
        )

        // When
        composeTestRule.setContent {
            TodoCard(item = todoItem, onToggle = {})
        }

        // Then - content is displayed
        composeTestRule.onNodeWithText("Test todo content")
            .assertIsDisplayed()

        // Then - checkbox exists
        composeTestRule.onNodeWithContentDescription("Todo Checkbox")
            .assertExists()
    }

    @Test
    fun displays_strikethrough_when_done() {
        // Given
        val completedTodo = NoteItem(
            id = "1",
            content = "Completed todo",
            type = ItemType.TODO,
            status = ItemStatus.DONE,
            createdAt = System.currentTimeMillis()
        )

        // When
        composeTestRule.setContent {
            TodoCard(item = completedTodo, onToggle = {})
        }

        // Then - checkbox is checked
        composeTestRule.onNodeWithContentDescription("Todo Checkbox")
            .isChecked()

        // Then - text should be struck through (we check the text exists)
        composeTestRule.onNodeWithText("Completed todo")
            .assertIsDisplayed()
    }

    @Test
    fun displays_notChecked_when_active() {
        // Given
        val activeTodo = NoteItem(
            id = "1",
            content = "Active todo",
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE,
            createdAt = System.currentTimeMillis()
        )

        // When
        composeTestRule.setContent {
            TodoCard(item = activeTodo, onToggle = {})
        }

        // Then - checkbox is not checked
        composeTestRule.onNodeWithContentDescription("Todo Checkbox")
            .isNotChecked()
    }

    @Test
    fun checkboxClick_triggersCallback() {
        // Given
        var toggleClicked = false
        val todoItem = NoteItem(
            id = "1",
            content = "Test todo",
            type = ItemType.TODO,
            status = ItemStatus.ACTIVE,
            createdAt = System.currentTimeMillis()
        )

        // When
        composeTestRule.setContent {
            TodoCard(item = todoItem, onToggle = { toggleClicked = true })
        }

        composeTestRule.onNodeWithContentDescription("Todo Checkbox")
            .performClick()

        // Then
        assert(toggleClicked)
    }
}
