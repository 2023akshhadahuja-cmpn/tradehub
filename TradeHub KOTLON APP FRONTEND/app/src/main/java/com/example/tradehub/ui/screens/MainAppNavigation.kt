package com.example.tradehub.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tradehub.network.Chat
import com.example.tradehub.network.Item
import com.example.tradehub.viewmodel.AuthViewModel
import com.example.tradehub.viewmodel.MarketplaceViewModel

enum class MainTab(val label: String) {
    MARKETPLACE("Home"),
    SEARCH("Search"),
    SELL("Sell"),
    CHATS("Chat"),
    PROFILE("Profile")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppNavigation(
    authViewModel: AuthViewModel,
    marketplaceViewModel: MarketplaceViewModel
) {
    val token = authViewModel.authToken
    val currentUser by authViewModel.currentUser.collectAsState()
    val items by marketplaceViewModel.items.collectAsState()
    val myItems by marketplaceViewModel.myItems.collectAsState()
    val chats by marketplaceViewModel.chats.collectAsState()
    val selectedChat by marketplaceViewModel.selectedChat.collectAsState()
    val selectedItem by marketplaceViewModel.selectedItem.collectAsState()
    val error by marketplaceViewModel.error.collectAsState()

    var selectedTab by remember { mutableStateOf(MainTab.MARKETPLACE) }
    var showSettings by remember { mutableStateOf(false) }
    var openChat by remember { mutableStateOf(false) }

    LaunchedEffect(token) {
        if (!token.isNullOrBlank()) {
            marketplaceViewModel.loadItems()
            marketplaceViewModel.loadMyItems(token)
            marketplaceViewModel.loadChats(token)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TradeHub") },
                actions = {
                    if (!showSettings && selectedItem == null && !openChat) {
                        TextButton(onClick = { authViewModel.logout() }) {
                            Text("Logout")
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (!showSettings && selectedItem == null && !openChat) {
                BottomAppBar {
                    NavigationBarItem(
                        selected = selectedTab == MainTab.MARKETPLACE,
                        onClick = { selectedTab = MainTab.MARKETPLACE },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { Text(MainTab.MARKETPLACE.label) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == MainTab.SEARCH,
                        onClick = { selectedTab = MainTab.SEARCH },
                        icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                        label = { Text(MainTab.SEARCH.label) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == MainTab.SELL,
                        onClick = { selectedTab = MainTab.SELL },
                        icon = { Icon(Icons.Default.Add, contentDescription = "Sell") },
                        label = { Text(MainTab.SELL.label) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == MainTab.CHATS,
                        onClick = { selectedTab = MainTab.CHATS },
                        icon = { Icon(Icons.Default.Chat, contentDescription = "Chat") },
                        label = { Text(MainTab.CHATS.label) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == MainTab.PROFILE,
                        onClick = { selectedTab = MainTab.PROFILE },
                        icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                        label = { Text(MainTab.PROFILE.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (!error.isNullOrBlank()) {
                Text(
                    text = "Error: $error",
                    color = MaterialTheme.colorScheme.error
                )
            }

            if (showSettings) {
                Setting(
                    currentEmail = currentUser?.email.orEmpty(),
                    onChangeEmail = { newEmail ->
                        if (newEmail.isNotBlank()) authViewModel.changeEmail(newEmail)
                    },
                    onChangePassword = { oldPassword, newPassword ->
                        authViewModel.changePassword(oldPassword, newPassword)
                    },
                    onBack = { showSettings = false }
                )
                return@Column
            }

            val currentSelectedItem = selectedItem
            if (currentSelectedItem != null) {
                ItemDetailScreen(
                    item = currentSelectedItem,
                    onBack = { marketplaceViewModel.clearSelectedItem() },
                    onContactSeller = {
                        selectedTab = MainTab.CHATS
                        openChat = false
                    },
                    onAddReview = { rating, comment ->
                        val authToken = token ?: return@ItemDetailScreen
                        marketplaceViewModel.addReview(authToken, currentSelectedItem.sellerId, rating, comment)
                    }
                )
                return@Column
            }

            if (openChat && selectedChat != null) {
                Chat2(
                    chat = selectedChat,
                    currentUserId = currentUser?.id,
                    onBack = { openChat = false },
                    onSendMessage = { message ->
                        val authToken = token ?: return@Chat2
                        val recipientId = otherUserId(selectedChat, currentUser?.id) ?: return@Chat2
                        marketplaceViewModel.sendMessage(authToken, recipientId, message)
                    }
                )
                return@Column
            }

            when (selectedTab) {
                MainTab.MARKETPLACE -> MarketplaceContent(
                    items = items,
                    onItemSelected = { item -> marketplaceViewModel.loadItemById(item.id) },
                    onRefresh = { marketplaceViewModel.loadItems() }
                )
                MainTab.SEARCH -> Search(
                    items = items,
                    onSearch = { query -> marketplaceViewModel.loadItems(search = query.ifBlank { null }) },
                    onItemClick = { item -> marketplaceViewModel.loadItemById(item.id) }
                )
                MainTab.SELL -> Seller(
                    myItems = myItems,
                    onCreateItem = { title, description, price, category ->
                        val authToken = token ?: return@Seller
                        marketplaceViewModel.createItem(
                            token = authToken,
                            title = title,
                            description = description,
                            price = price,
                            category = category,
                            images = emptyList(),
                            condition = "Good"
                        )
                        marketplaceViewModel.loadMyItems(authToken)
                    },
                    onMarkSold = { item ->
                        val authToken = token ?: return@Seller
                        marketplaceViewModel.markItemAsSold(authToken, item.id)
                    },
                    onDeleteItem = { item ->
                        val authToken = token ?: return@Seller
                        marketplaceViewModel.deleteItem(authToken, item.id)
                    }
                )
                MainTab.CHATS -> Chat(
                    chats = chats,
                    currentUserId = currentUser?.id,
                    onOpenChat = { chat ->
                        val authToken = token ?: return@Chat
                        val recipientId = otherUserId(chat, currentUser?.id) ?: return@Chat
                        marketplaceViewModel.loadChat(authToken, recipientId)
                        openChat = true
                    }
                )
                MainTab.PROFILE -> Profile(
                    user = currentUser,
                    myItemsCount = myItems.size,
                    onOpenSettings = { showSettings = true },
                    onLogout = { authViewModel.logout() }
                )
            }
        }
    }
}

@Composable
private fun MarketplaceContent(
    items: List<Item>,
    onItemSelected: (Item) -> Unit,
    onRefresh: () -> Unit
) {
    TextButton(onClick = onRefresh) { Text("Refresh Marketplace") }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items.forEach { item ->
            ProductViewNormal(
                item = item,
                onViewDetails = onItemSelected,
                onPrimaryAction = onItemSelected
            )
        }
    }
}

private fun otherUserId(chat: Chat?, currentUserId: String?): String? {
    if (chat == null || currentUserId == null) return null
    return if (chat.buyerId == currentUserId) chat.sellerId else chat.buyerId
}
