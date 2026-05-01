package com.example.geochat.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.geochat.data.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupChatScreen(
    groupId: String,
    navController: NavController? = null
) {

    val group = DummyData.groups.find { it.id == groupId }
        ?: return

    var message by remember { mutableStateOf("") }
    var messages by remember {
        mutableStateOf(DummyData.generateGroupMessages(groupId))
    }

    val listState = rememberLazyListState()

    // Auto scroll to bottom
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {

        // ---------------- TOP APP BAR ----------------

        TopAppBar(
            title = {
                Column {
                    Text(group.name, fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Group,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp),
                            tint = Color.White
                        )
                        Spacer(Modifier.width(4.dp))
                        Text("${group.membersCount} members", fontSize = 12.sp)
                    }
                }
            },
            navigationIcon = {
                IconButton(onClick = { navController?.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, null)
                }
            },
            actions = {
                IconButton(onClick = {}) {
                    Icon(Icons.Default.MoreVert, null)
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF1E3A8A),
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White,
                actionIconContentColor = Color.White
            )
        )

        // ---------------- MESSAGE LIST ----------------

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(messages, key = { it.id }) { msg ->

                when (msg.type) {

                    MessageType.SYSTEM -> {

                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                msg.message,
                                fontSize = 12.sp,
                                color = Color.Gray,
                                modifier = Modifier
                                    .background(
                                        MaterialTheme.colorScheme.surfaceVariant,
                                        RoundedCornerShape(50)
                                    )
                                    .padding(horizontal = 16.dp, vertical = 6.dp)
                            )
                        }
                    }

                    MessageType.ME -> {

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.End
                        ) {

                            Box(
                                modifier = Modifier
                                    .background(
                                        Color(0xFF1E3A8A),
                                        RoundedCornerShape(
                                            topStart = 20.dp,
                                            topEnd = 6.dp,
                                            bottomStart = 20.dp,
                                            bottomEnd = 20.dp
                                        )
                                    )
                                    .padding(12.dp)
                            ) {
                                Text(msg.message, color = Color.White)
                            }

                            Text(
                                msg.timestamp,
                                fontSize = 10.sp,
                                color = Color.Gray,
                                modifier = Modifier.padding(end = 6.dp, top = 4.dp)
                            )
                        }
                    }

                    MessageType.USER -> {

                        Row {

                            // Avatar
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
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
                                    model = msg.avatar
                                        ?: "https://api.dicebear.com/7.x/avataaars/svg?seed=default",
                                    contentDescription = null,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            }

                            Spacer(Modifier.width(8.dp))

                            Column {

                                Text(
                                    msg.username,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF14B8A6)
                                )

                                Box(
                                    modifier = Modifier
                                        .background(
                                            MaterialTheme.colorScheme.surface,
                                            RoundedCornerShape(
                                                topStart = 6.dp,
                                                topEnd = 20.dp,
                                                bottomStart = 20.dp,
                                                bottomEnd = 20.dp
                                            )
                                        )
                                        .padding(12.dp)
                                ) {
                                    Text(msg.message)
                                }

                                Text(
                                    msg.timestamp,
                                    fontSize = 10.sp,
                                    color = Color.Gray,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                    }
                    MessageType.OTHER -> {

                        Row {

                            Box(
                                modifier = Modifier
                                    .size(36.dp)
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
                                    model = msg.avatar
                                        ?: "https://api.dicebear.com/7.x/avataaars/svg?seed=default",
                                    contentDescription = null,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            }

                            Spacer(Modifier.width(8.dp))

                            Column {

                                Text(
                                    msg.username,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF14B8A6)
                                )

                                Box(
                                    modifier = Modifier
                                        .background(
                                            MaterialTheme.colorScheme.surface,
                                            RoundedCornerShape(
                                                topStart = 6.dp,
                                                topEnd = 20.dp,
                                                bottomStart = 20.dp,
                                                bottomEnd = 20.dp
                                            )
                                        )
                                        .padding(12.dp)
                                ) {
                                    Text(msg.message)
                                }

                                Text(
                                    msg.timestamp,
                                    fontSize = 10.sp,
                                    color = Color.Gray,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // ---------------- INPUT AREA ----------------

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(onClick = {}) {
                Icon(Icons.Default.InsertEmoticon, null)
            }

            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                placeholder = { Text("Type a message...") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(50),
                singleLine = true
            )

            Spacer(Modifier.width(8.dp))

            if (message.isNotBlank()) {
                FloatingActionButton(
                    onClick = {
                        val newMessage = Message(
                            id = (messages.size + 1).toString(),
                            userId = "me",
                            username = "Me",
                            message = message.trim(),
                            timestamp = "Now",
                            type = MessageType.ME
                        )
                        messages = messages + newMessage
                        message = ""
                    },
                    containerColor = Color(0xFF14B8A6),
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(Icons.Default.Send, null)
                }
            } else {
                FloatingActionButton(
                    onClick = {},
                    containerColor = Color(0xFF14B8A6),
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(Icons.Default.Mic, null)
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GroupChatPreview() {
    MaterialTheme {
        GroupChatScreen(groupId = "g1")
    }
}