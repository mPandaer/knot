package com.pandaer.knot.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pandaer.knot.domain.model.ItemType

/**
 * A stateless input bar component for creating notes and todos.
 *
 * @param text The current text in the input field
 * @param type The current item type (NOTE or TODO)
 * @param onTextChange Callback when the text changes
 * @param onTypeChange Callback when the type toggle is clicked
 * @param onSubmit Callback when the submit button is clicked
 */
@Composable
fun InputBar(
    text: String,
    type: ItemType,
    onTextChange: (String) -> Unit,
    onTypeChange: (ItemType) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isSubmitEnabled = text.isNotBlank()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
    ) {
        // Type toggle button
        IconButton(
            onClick = {
                val newType = when (type) {
                    ItemType.NOTE -> ItemType.TODO
                    ItemType.TODO -> ItemType.NOTE
                }
                onTypeChange(newType)
            }
        ) {
            Icon(
                imageVector = when (type) {
                    ItemType.NOTE -> Icons.Default.Favorite
                    ItemType.TODO -> Icons.Default.Info
                },
                contentDescription = "Toggle Type Button",
                tint = when (type) {
                    ItemType.NOTE -> MaterialTheme.colorScheme.primary
                    ItemType.TODO -> MaterialTheme.colorScheme.tertiary
                }
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Text input field
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            modifier = Modifier.weight(1f),
            placeholder = {
                Text(
                    when (type) {
                        ItemType.NOTE -> "Enter a note..."
                        ItemType.TODO -> "Enter a todo..."
                    }
                )
            },
            minLines = 1,
            maxLines = 5,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences
            ),
            singleLine = false,
        )

        Spacer(modifier = Modifier.width(8.dp))

        // Submit button
        IconButton(
            onClick = onSubmit,
            enabled = isSubmitEnabled
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Submit Button",
                tint = if (isSubmitEnabled) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun InputBarPreview_Note() {
    InputBar(
        text = "Sample note",
        type = ItemType.NOTE,
        onTextChange = {},
        onTypeChange = {},
        onSubmit = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun InputBarPreview_Todo() {
    InputBar(
        text = "Sample todo",
        type = ItemType.TODO,
        onTextChange = {},
        onTypeChange = {},
        onSubmit = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun InputBarPreview_Empty() {
    InputBar(
        text = "",
        type = ItemType.NOTE,
        onTextChange = {},
        onTypeChange = {},
        onSubmit = {}
    )
}
