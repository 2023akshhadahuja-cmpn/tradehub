package com.example.tradehub.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tradehub.network.Item

@Composable
fun ItemDetailScreen(
    modifier: Modifier = Modifier,
    item: Item? = null,
    onBack: () -> Unit = {},
    onContactSeller: (Item) -> Unit = {},
    onAddReview: (rating: Int, comment: String) -> Unit = { _, _ -> }
) {
    val fallback = item ?: previewItem
    var ratingText by remember { mutableStateOf("5") }
    var comment by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Item Details", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = onBack) { Text("Back") }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(fallback.title, style = MaterialTheme.typography.titleLarge)
                Text(fallback.description)
                Text("Category: ${fallback.category}")
                Text("Condition: ${fallback.condition}")
                Text("Price: ₹${fallback.price}", style = MaterialTheme.typography.titleMedium)
                Button(onClick = { onContactSeller(fallback) }, modifier = Modifier.fillMaxWidth()) {
                    Text("Contact Seller")
                }
            }
        }

        Text("Add Review", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = ratingText,
            onValueChange = { ratingText = it },
            label = { Text("Rating (1-5)") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = comment,
            onValueChange = { comment = it },
            label = { Text("Comment") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val rating = ratingText.toIntOrNull() ?: return@Button
                if (rating !in 1..5 || comment.isBlank()) return@Button
                onAddReview(rating, comment.trim())
                comment = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit Review")
        }
    }
}

private val previewItem = Item(
    id = "preview-item",
    sellerId = "seller-1",
    title = "Antique Oak Rocking Chair",
    description = "Authentic handcrafted rocking chair in excellent condition.",
    price = 45000.0,
    category = "furniture",
    images = emptyList(),
    condition = "Excellent",
    location = "Pune",
    status = "available",
    viewCount = 98,
    createdAt = "2026-01-01T00:00:00.000Z"
)

@Preview(showBackground = true)
@Composable
private fun ItemDetailScreenPreview() {
    ItemDetailScreen()
}
