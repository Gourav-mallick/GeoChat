package com.example.geochat

import androidx.compose.runtime.Composable
import com.example.geochat.core.theme.AppThemeProvider
import com.example.geochat.navigation.GeoChatNavHost
import com.example.geochat.presentation.theme.GeoChatTheme

@Composable
fun GeoChatApp() {
    AppThemeProvider {          // ✅ provide ThemeState
            GeoChatNavHost()

    }
}