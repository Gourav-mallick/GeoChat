package com.example.geochat.core.theme


import android.content.Context
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.platform.LocalContext
import com.example.geochat.presentation.theme.GeoChatTheme
import kotlinx.coroutines.launch

enum class ThemeType {
    Light,
    Dark
}

class ThemeState(
    val theme: ThemeType,
    val toggleTheme: () -> Unit
)

// Like React createContext
val LocalThemeState = compositionLocalOf<ThemeState> {
    error("ThemeState not provided")
}

@Composable
fun AppThemeProvider(
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var theme by remember { mutableStateOf(ThemeType.Light) }

    LaunchedEffect(Unit) {
        ThemeDataStore.getTheme(context).collect { saved ->
            theme = if (saved == "dark") ThemeType.Dark else ThemeType.Light
        }
    }

    val toggleTheme: () -> Unit = {

        val newTheme =
            if (theme == ThemeType.Light) ThemeType.Dark else ThemeType.Light

        theme = newTheme

        scope.launch {
            ThemeDataStore.saveTheme(
                context,
                if (newTheme == ThemeType.Dark) "dark" else "light"
            )
        }
    }

    CompositionLocalProvider(
        LocalThemeState provides ThemeState(theme, toggleTheme)
    ) {
        GeoChatTheme(
            darkTheme = theme == ThemeType.Dark
        ) {
            content()
        }
    }
}