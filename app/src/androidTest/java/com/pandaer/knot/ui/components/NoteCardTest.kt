package com.pandaer.knot.ui.components

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.pandaer.knot.domain.model.ItemStatus
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.model.NoteItem
import org.junit.Rule
import org.junit.Test
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NoteCardTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun displays_content_and_time() {
        // Given
        val noteItem = NoteItem(
            id = "1",
            content = "Test note content",
            type = ItemType.NOTE,
            status = ItemStatus.ACTIVE,
            createdAt = System.currentTimeMillis()
        )

        // When
        composeTestRule.setContent {
            NoteCard(item = noteItem)
        }

        // Then - content is displayed
        composeTestRule.onNodeWithText("Test note content")
            .assertIsDisplayed()

        // Then - some time text is displayed (format may vary)
        // The card should show time information
        composeTestRule.onNode(hasText(containsRegex = "\\d+:\\d+"))
            .assertExists()
    }
}
