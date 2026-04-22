package com.example.tradehub.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tradehub.network.Item

@Composable
fun Search(
    modifier: Modifier = Modifier,
    initialQuery: String = "",
    items: List<Item> = emptyList(),
    onSearch: (String) -> Unit = {},
    onItemClick: (Item) -> Unit = {}
) {
    var query by rememberSaveable { mutableStateOf(initialQuery) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Search", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Search items") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { onSearch(query.trim()) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search")
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(items) { item ->
                ProductViewNormal(
                    item = item,
                    onViewDetails = onItemClick,
                    onPrimaryAction = onItemClick
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchPreview() {
    Search()
}
