package com.example.geochat.presentation.tabs

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.geochat.data.*
import com.example.geochat.data.repository.ChatRepository

@Composable
fun ChatsTab(
    navController: NavController? = null,
    onOpenChat: (String) -> Unit)
{

    var searchQuery by remember { mutableStateOf("") }

   // val connections = DummyData.connections


    var connections by remember {
        mutableStateOf<List<Connection>>(emptyList())
    }

    val repo = ChatRepository()

    LaunchedEffect(Unit) {

        repo.listenConnections {

            connections = it
        }
    }

    val filteredConnections = connections.filter {
        it.user.name.contains(searchQuery, ignoreCase = true)
    }

    val pinnedChats = filteredConnections.filter { it.isPinned }
    val unpinnedChats = filteredConnections.filter { !it.isPinned }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        // ---------------- HEADER ----------------

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFF1E3A8A),
                    RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                )
                .padding(horizontal = 20.dp, vertical = 24.dp)
        ) {

            Column {

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        "Chats",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Row {
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Search, null, tint = Color.White)
                        }
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.MoreVert, null, tint = Color.White)
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))

                // Search Field
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search conversations...") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent
                    ),
                    leadingIcon = {
                        Icon(Icons.Default.Search, null)
                    }
                )
            }
        }

        // ---------------- CHAT LIST ----------------

        if (filteredConnections.isEmpty()) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .background(
                                MaterialTheme.colorScheme.surfaceVariant,
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Search,
                            null,
                            modifier = Modifier.size(60.dp),
                            tint = Color.Gray
                        )
                    }

                    Spacer(Modifier.height(16.dp))

                    Text(
                        "No conversations yet",
                        fontWeight = FontWeight.SemiBold
                    )

                    Text(
                        "Start chatting with nearby people",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }

        } else {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                contentPadding = PaddingValues(bottom = 80.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                // Pinned Chats
                items(pinnedChats, key = { it.id }) { connection ->
                    ChatItem(connection, true, onOpenChat)
                }

                if (pinnedChats.isNotEmpty() && unpinnedChats.isNotEmpty()) {
                    item {
                        Divider(
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                }

                // Unpinned Chats
                items(unpinnedChats, key = { it.id }) { connection ->
                    ChatItem(connection, false, onOpenChat)
                }
            }
        }
    }
}


@Composable
fun ChatItem(
    connection: Connection,
    isPinned: Boolean,
    onOpenChat: (String) -> Unit
) {

    val user = connection.user

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onOpenChat(user.id)
            }
    ){

        Row(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Avatar with gradient
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(
                        Brush.linearGradient(
                            listOf(
                                Color(0xFF1E3A8A),
                                Color(0xFF14B8A6)
                            )
                        ),
                        CircleShape
                    )
                    .padding(2.dp)
            ) {
                AsyncImage(
                    model = user.avatar,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )

                if (user.isOnline) {
                    Box(
                        modifier = Modifier
                            .size(14.dp)
                            .align(Alignment.BottomEnd)
                            .background(Color.Green, CircleShape)
                            .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape)                    )
                }
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Row(verticalAlignment = Alignment.CenterVertically) {

                        Text(
                            user.name,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        if (isPinned) {
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                Icons.Default.PushPin,
                                null,
                                modifier = Modifier.size(14.dp),
                                tint = Color(0xFF14B8A6)
                            )
                        }
                    }

                    Text(
                        connection.lastMessageTime,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant                    )
                }

                Spacer(Modifier.height(4.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        connection.lastMessage,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    if (connection.unreadCount > 0) {
                        Box(
                            modifier = Modifier
                                .background(
                                    Color(0xFF14B8A6),
                                    CircleShape
                                )
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                connection.unreadCount.toString(),
                                color = Color.White,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

