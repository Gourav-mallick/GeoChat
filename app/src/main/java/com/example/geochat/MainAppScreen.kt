package com.example.geochat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.geochat.core.theme.AppThemeProvider
import com.example.geochat.presentation.tabs.ChatsTab
import com.example.geochat.presentation.tabs.GroupsTab
import com.example.geochat.presentation.tabs.NearbyTab
import com.example.geochat.presentation.tabs.ProfileTab

import androidx.compose.ui.platform.LocalContext
import androidx.room.Entity


enum class MainTab {
    CHATS,
    NEARBY,
    GROUPS,
    PROFILE
}

@Composable
fun MainAppScreen(navController: NavController) {


    val context = LocalContext.current


    var activeTab by remember { mutableStateOf(MainTab.CHATS) }





    Box(Modifier.fillMaxSize()) {

        when (activeTab) {

            MainTab.CHATS -> ChatsTab(
                onOpenChat = { userId ->
                    navController.navigate("chat/$userId")
                }
            )

            MainTab.NEARBY -> NearbyTab()

            MainTab.GROUPS -> GroupsTab(
                onOpenGroup = { groupId ->
                    navController.navigate("group/$groupId")
                },
                onCreateGroup = {
                    navController.navigate("create_group")
                }
            )

            MainTab.PROFILE -> ProfileTab(
                onNavigateToRequests = {
                    navController.navigate("message_requests")
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("main") { inclusive = true }
                    }
                }
            )
        }

        BottomNavigationBar(
            activeTab = activeTab,
            onTabSelected = { activeTab = it },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
@Composable
fun BottomNavigationBar(
    activeTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier
) {

    val tabs = listOf(
        MainTab.CHATS to Icons.Default.Chat,
        MainTab.NEARBY to Icons.Default.LocationOn,
        MainTab.GROUPS to Icons.Default.Group,
        MainTab.PROFILE to Icons.Default.Person
    )

    Surface(
        modifier = modifier
            .fillMaxWidth(),
        tonalElevation = 8.dp,
        shadowElevation = 8.dp,
        color = MaterialTheme.colorScheme.background
    ) {

        Row(
            modifier = Modifier
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            tabs.forEach { (tab, icon) ->

                val isActive = tab == activeTab

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            if (isActive)
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                            else
                                Color.Transparent
                        )
                        .clickable { onTabSelected(tab) }
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                ) {

                    Icon(
                        imageVector = icon,
                        contentDescription = tab.name,
                        tint = if (isActive)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        text = tab.name.lowercase().replaceFirstChar { it.uppercase() },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (isActive)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}































