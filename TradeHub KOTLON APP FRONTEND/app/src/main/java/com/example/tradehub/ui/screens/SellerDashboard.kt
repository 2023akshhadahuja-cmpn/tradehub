package com.example.tradehub.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
fun Seller(
    modifier: Modifier = Modifier,
    myItems: List<Item> = emptyList(),
    onCreateItem: (title: String, description: String, price: Double, category: String) -> Unit = { _, _, _, _ -> },
    onMarkSold: (Item) -> Unit = {},
    onDeleteItem: (Item) -> Unit = {}
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("collectibles") }
    var priceText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Seller Dashboard", style = MaterialTheme.typography.headlineSmall)

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Create Listing", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(title, { title = it }, label = { Text("Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(description, { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(category, { category = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(priceText, { priceText = it }, label = { Text("Price") }, modifier = Modifier.fillMaxWidth())
                Button(
                    onClick = {
                        val price = priceText.toDoubleOrNull() ?: return@Button
                        if (title.isBlank() || description.isBlank() || category.isBlank()) return@Button
                        onCreateItem(title.trim(), description.trim(), price, category.trim())
                        title = ""
                        description = ""
                        category = "collectibles"
                        priceText = ""
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Publish Item")
                }
            }
        }

        Text("My Listings", style = MaterialTheme.typography.titleMedium)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(myItems) { item ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(item.title, style = MaterialTheme.typography.titleMedium)
                        Text("₹${item.price}")
                        Text("Status: ${item.status}")
                        Button(onClick = { onMarkSold(item) }, modifier = Modifier.fillMaxWidth()) {
                            Text("Mark as Sold")
                        }
                        Button(onClick = { onDeleteItem(item) }, modifier = Modifier.fillMaxWidth()) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SellerPreview() {
    Seller()
}
