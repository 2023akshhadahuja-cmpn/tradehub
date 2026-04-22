package com.example.tradehub.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tradehub.network.Item

@Composable
fun ProductViewNormal(
    modifier: Modifier = Modifier,
    item: Item? = null,
    onViewDetails: (Item) -> Unit = {},
    onPrimaryAction: (Item) -> Unit = {}
) {
    val fallback = item ?: previewItem

    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(fallback.title, style = MaterialTheme.typography.titleMedium)
            Text("${fallback.category} • ${fallback.condition}", style = MaterialTheme.typography.bodyMedium)
            Text("₹${fallback.price}", style = MaterialTheme.typography.headlineSmall)
            Text(
                text = fallback.location ?: "Location not provided",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { onViewDetails(fallback) }) {
                    Text("View Details")
                }
                Button(onClick = { onPrimaryAction(fallback) }) {
                    Text(if (fallback.status == "sold") "Sold" else "Place Bid")
                }
            }
        }
    }
}

private val previewItem = Item(
    id = "preview-item",
    sellerId = "seller-1",
    title = "Royal Typewriter - 1940s Model",
    description = "A classic collectible in good condition.",
    price = 22000.0,
    category = "collectibles",
    images = emptyList(),
    condition = "Used",
    location = "Mumbai",
    status = "available",
    viewCount = 156,
    createdAt = "2026-01-01T00:00:00.000Z"
)

@Preview(showBackground = true)
@Composable
private fun ProductViewNormalPreview() {
    ProductViewNormal()
}
