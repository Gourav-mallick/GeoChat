package com.example.geochat.presentation

import androidx.compose.animation.core.*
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.geochat.data.DummyData
import androidx.compose.ui.draw.scale
import androidx.compose.ui.tooling.preview.Preview
import com.example.geochat.data.Message
import com.example.geochat.data.MessageType
import com.example.geochat.data.repository.MessageRepository
import com.google.firebase.auth.FirebaseAuth


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivateChatScreen(
    userId: String,
    navController: NavController? = null
) {



    var message by remember { mutableStateOf("") }
    var isTyping by remember { mutableStateOf(false) }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val repo = MessageRepository()

    val myId = FirebaseAuth.getInstance().currentUser?.uid ?: ""


    val connectionId =
        if (myId < userId) "${myId}_${userId}"
        else "${userId}_${myId}"

    var messages by remember {
        mutableStateOf<List<Message>>(emptyList())
    }
    // Auto scroll
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    // Fake typing
    LaunchedEffect(Unit) {
        delay(2000)
        isTyping = true
        delay(3000)
        isTyping = false
    }




    LaunchedEffect(connectionId) {

        repo.listenMessages(connectionId) { list ->

            messages = list.map {

                Message(
                    id = it["id"].toString(),
                    userId = it["senderId"].toString(),
                    username = "",
                    message = it["message"].toString(),
                    timestamp = "now",
                    type =
                        if (it["senderId"] == myId)
                            MessageType.ME
                        else
                            MessageType.OTHER,
                    isRead = it["isRead"] as Boolean
                )
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        // ---------------- TOP BAR ----------------

        TopAppBar(
            title = {
                Column {
                    Text("Chat", fontWeight = FontWeight.Bold)
                    Text("Online", fontSize = 12.sp)
                }
            },
            navigationIcon = {
                IconButton(onClick = { navController?.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, null)
                }
            },
            actions = {
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Videocam, null)
                }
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

        // ---------------- MESSAGES ----------------

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(messages, key = { it.id }) { msg ->

                if (msg.type == MessageType.ME) {

                    // My Message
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

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                msg.timestamp,
                                fontSize = 10.sp,
                                color = Color.Gray
                            )
                            Spacer(Modifier.width(4.dp))
                            Icon(
                                imageVector = if (msg.isRead == true)
                                    Icons.Default.DoneAll
                                else Icons.Default.Done,
                                contentDescription = null,
                                tint = if (msg.isRead == true)
                                    Color(0xFF14B8A6)
                                else Color.Gray,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }

                } else {

                    // Other Message
                    Row {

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
                    }
                }
            }

            // Typing Indicator
            if (isTyping) {
                item {
                    TypingIndicator()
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
//                        val newMsg = Message(
//                            id = messages.size.toString(),
//                            userId = "me",
//                            username = "Me",
//                            message = message,
//                            timestamp = "Now",
//                            type = MessageType.ME,
//                            isRead = true
//                        )
//                        messages = messages + newMsg
                        repo.sendMessage(
                            connectionId = connectionId,
                            text = message
                        )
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


@Composable
fun TypingIndicator() {

    val infinite = rememberInfiniteTransition(label = "")

    val scale by infinite.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    Row(
        modifier = Modifier.padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        repeat(3) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .scale(scale)
                    .background(Color.Gray, CircleShape)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatPreview() {
    MaterialTheme {
        PrivateChatScreen(userId = "1")
    }
}