package com.pandaer.knot.ui.components

import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.isEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import com.pandaer.knot.domain.model.ItemType
import org.junit.Rule
import org.junit.Test

class InputBarTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun displays_textField_and_submitButton() {
        // Given
        var submittedText = ""
        var submittedType = ItemType.NOTE

        // When
        composeTestRule.setContent {
            InputBar(
                text = "Test note",
                type = ItemType.NOTE,
                onTextChange = { },
                onTypeChange = { submittedType = it },
                onSubmit = { submittedText = "Test note" }
            )
        }

        // Then
        composeTestRule.onNodeWithContentDescription("Input Field")
            .assertExists()
            .isDisplayed()

        composeTestRule.onNodeWithContentDescription("Submit Button")
            .assertExists()
            .isDisplayed()
    }

    @Test
    fun submitButton_isDisabled_when_textIsEmpty() {
        // Given
        composeTestRule.setContent {
            InputBar(
                text = "",
                type = ItemType.NOTE,
                onTextChange = { },
                onTypeChange = { },
                onSubmit = { }
            )
        }

        // Then
        composeTestRule.onNodeWithContentDescription("Submit Button")
            .assertIsNotEnabled()
    }

    @Test
    fun submitButton_isDisabled_when_textIsBlank() {
        // Given
        composeTestRule.setContent {
            InputBar(
                text = "   ",
                type = ItemType.NOTE,
                onTextChange = { },
                onTypeChange = { },
                onSubmit = { }
            )
        }

        // Then
        composeTestRule.onNodeWithContentDescription("Submit Button")
            .assertIsNotEnabled()
    }

    @Test
    fun submitButton_isEnabled_when_textIsPresent() {
        // Given
        composeTestRule.setContent {
            InputBar(
                text = "Test note",
                type = ItemType.NOTE,
                onTextChange = { },
                onTypeChange = { },
                onSubmit = { }
            )
        }

        // Then
        composeTestRule.onNodeWithContentDescription("Submit Button")
            .assertIsEnabled()
    }

    @Test
    fun typing_updatesTextState_callback() {
        // Given
        var capturedText = ""
        val newText = "New note content"

        composeTestRule.setContent {
            InputBar(
                text = capturedText,
                type = ItemType.NOTE,
                onTextChange = { capturedText = it },
                onTypeChange = { },
                onSubmit = { }
            )
        }

        // When
        composeTestRule.onNodeWithContentDescription("Input Field")
            .performTextClearance()
        composeTestRule.onNodeWithContentDescription("Input Field")
            .performTextInput(newText)

        // Then
        assert(capturedText == newText)
    }

    @Test
    fun typeToggle_changesState_callback() {
        // Given
        var currentType = ItemType.NOTE

        composeTestRule.setContent {
            InputBar(
                text = "Test",
                type = currentType,
                onTextChange = { },
                onTypeChange = { currentType = it },
                onSubmit = { }
            )
        }

        // When - click the type toggle button
        composeTestRule.onNodeWithContentDescription("Toggle Type Button")
            .performClick()

        // Then - should switch to TODO
        assert(currentType == ItemType.TODO)

        // When - click again
        composeTestRule.onNodeWithContentDescription("Toggle Type Button")
            .performClick()

        // Then - should switch back to NOTE
        assert(currentType == ItemType.NOTE)
    }

    @Test
    fun submitClick_triggersCallback() {
        // Given
        var submitClicked = false

        composeTestRule.setContent {
            InputBar(
                text = "Test note",
                type = ItemType.NOTE,
                onTextChange = { },
                onTypeChange = { },
                onSubmit = { submitClicked = true }
            )
        }

        // When
        composeTestRule.onNodeWithContentDescription("Submit Button")
            .performClick()

        // Then
        assert(submitClicked)
    }

    @Test
    fun submitClick_doesNotTriggerCallback_whenTextIsEmpty() {
        // Given
        var submitClicked = false

        composeTestRule.setContent {
            InputBar(
                text = "",
                type = ItemType.NOTE,
                onTextChange = { },
                onTypeChange = { },
                onSubmit = { submitClicked = true }
            )
        }

        // When - clicking a disabled button should still trigger callback
        // The component itself guards against empty text, but UI click should work
        composeTestRule.onNodeWithContentDescription("Submit Button")
            .performClick()

        // Then - callback should not have been called because button is disabled
        // Actually, performClick on a disabled node in Compose test doesn't trigger it
        // So submitClicked should remain false
        assert(!submitClicked)
    }
}
