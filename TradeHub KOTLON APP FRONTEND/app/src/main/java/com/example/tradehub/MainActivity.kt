package com.example.tradehub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import android.content.Context
import com.example.tradehub.ui.theme.TradeHubTheme
import com.example.tradehub.ui.screens.AuthScreenComponent
import com.example.tradehub.ui.screens.MainAppNavigation
import com.example.tradehub.viewmodel.AuthViewModel
import com.example.tradehub.viewmodel.MarketplaceViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TradeHubTheme {
                val authViewModel: AuthViewModel = viewModel()
                val marketplaceViewModel: MarketplaceViewModel = viewModel()
                val isAuthenticated by authViewModel.isAuthenticated.collectAsState()
                val currentUser by authViewModel.currentUser.collectAsState()

                // Check for saved token on startup
                LaunchedEffect(Unit) {
                    val sharedPref = getSharedPreferences("TradeHub", Context.MODE_PRIVATE)
                    val savedToken = sharedPref.getString("auth_token", null)
                    if (savedToken != null) {
                        authViewModel.loadCurrentUser(savedToken)
                    }
                }

                // Save token when user logs in
                LaunchedEffect(authViewModel.authToken) {
                    if (authViewModel.authToken != null) {
                        val sharedPref = getSharedPreferences("TradeHub", Context.MODE_PRIVATE)
                        sharedPref.edit().putString("auth_token", authViewModel.authToken).apply()
                    }
                }

                if (isAuthenticated && currentUser != null) {
                    // User is logged in, show main app
                    MainAppNavigation(
                        authViewModel = authViewModel,
                        marketplaceViewModel = marketplaceViewModel
                    )
                } else {
                    // User is not logged in, show auth screen
                    AuthScreenComponent(authViewModel = authViewModel)
                }
            }
        }
    }
}
