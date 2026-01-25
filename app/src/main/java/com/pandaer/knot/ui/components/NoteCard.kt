package com.pandaer.knot.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pandaer.knot.domain.model.NoteItem
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * A card component for displaying a note item.
 *
 * @param item The note item to display
 */
@Composable
fun NoteCard(item: NoteItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = item.content,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = formatTime(item.createdAt),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * Formats a timestamp to a readable time string.
 */
private fun formatTime(timestamp: Long): String {
    val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
    return sdf.format(Date(timestamp))
}

@Preview(showBackground = true)
@Composable
private fun NoteCardPreview() {
    NoteCard(
        item = NoteItem(
            id = "1",
            content = "This is a sample note",
            type = com.pandaer.knot.domain.model.ItemType.NOTE,
            status = com.pandaer.knot.domain.model.ItemStatus.ACTIVE,
            createdAt = System.currentTimeMillis()
        )
    )
}
