package com.pandaer.knot.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pandaer.knot.domain.model.NoteItem

/**
 * A card component for displaying a todo item with checkbox interaction.
 *
 * @param item The todo item to display
 * @param onToggle Callback when the checkbox is clicked
 */
@Composable
fun TodoCard(item: NoteItem, onToggle: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = item.isCompleted,
                onCheckedChange = { onToggle() }
            )

            Text(
                text = item.content,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp),
                style = MaterialTheme.typography.bodyLarge,
                textDecoration = if (item.isCompleted) {
                    TextDecoration.LineThrough
                } else {
                    null
                },
                color = if (item.isCompleted) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TodoCardPreview_Active() {
    TodoCard(
        item = NoteItem(
            id = "1",
            content = "Active todo item",
            type = com.pandaer.knot.domain.model.ItemType.TODO,
            status = com.pandaer.knot.domain.model.ItemStatus.ACTIVE,
            createdAt = System.currentTimeMillis()
        ),
        onToggle = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun TodoCardPreview_Completed() {
    TodoCard(
        item = NoteItem(
            id = "1",
            content = "Completed todo item",
            type = com.pandaer.knot.domain.model.ItemType.TODO,
            status = com.pandaer.knot.domain.model.ItemStatus.DONE,
            createdAt = System.currentTimeMillis()
        ),
        onToggle = {}
    )
}
