package com.example.tradehub.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tradehub.network.Chat

@Composable
fun Chat(
    modifier: Modifier = Modifier,
    chats: List<Chat> = emptyList(),
    currentUserId: String? = null,
    onOpenChat: (Chat) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Chats", style = MaterialTheme.typography.headlineSmall)

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(chats) { chat ->
                val otherUser = if (chat.buyerId == currentUserId) chat.seller else chat.buyer
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(otherUser?.name ?: "Conversation", style = MaterialTheme.typography.titleMedium)
                        Text(chat.lastMessage ?: "No messages yet", style = MaterialTheme.typography.bodyMedium)
                        TextButton(onClick = { onOpenChat(chat) }) {
                            Text("Open")
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChatPreview() {
    Chat()
}
