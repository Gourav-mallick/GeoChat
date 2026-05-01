package com.example.geochat.presentation


import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import com.example.geochat.data.DummyData
import com.example.geochat.data.MessageRequest
import com.example.geochat.data.repository.ConnectionRepository
import com.example.geochat.data.repository.MessageRequestRepository
import com.google.firebase.auth.FirebaseAuth


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessageRequestScreen(
    navController: NavController? = null
) {

//    var requests by remember {
//        mutableStateOf(DummyData.messageRequests)
//    }

    var requests by remember {
        mutableStateOf<List<MessageRequest>>(emptyList())
    }

    val repo = MessageRequestRepository()

    LaunchedEffect(Unit) {

        repo.listenRequests {

            requests = it
        }

    }

    Column(modifier = Modifier.fillMaxSize()) {

        // ---------------- TOP APP BAR ----------------

        TopAppBar(
            title = {
                Column {
                    Text("Message Requests")
                    Text("${requests.size} pending", fontSize = 12.sp)
                }
            },
            navigationIcon = {
                IconButton(onClick = { navController?.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, null)
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF1E3A8A),
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White
            )
        )

        if (requests.isEmpty()) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No pending requests")
            }

        } else {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                items(
                    items = requests,
                    key = { it.user.id }   // explicit key
                ) { request: MessageRequest ->           // explicit type

                    Card(
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            // -------- USER INFO --------

                            Row {

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = request.user.name,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Text(
                                        text = request.user.username,
                                        fontSize = 12.sp
                                    )

                                    Spacer(Modifier.height(4.dp))

                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {

                                        request.user.distance?.let { distance ->
                                            Text(distance, fontSize = 12.sp)
                                        }

                                        request.user.mutualConnections?.let { mutual ->
                                            if (mutual > 0) {
                                                Text("$mutual mutual", fontSize = 12.sp)
                                            }
                                        }
                                    }
                                }

                                Text(
                                    text = request.requestTime,
                                    fontSize = 12.sp
                                )
                            }

                            Spacer(Modifier.height(12.dp))

                            // -------- REQUEST MESSAGE --------

                            Text("\"${request.requestMessage}\"")

                            Spacer(Modifier.height(16.dp))

                            // -------- ACTION BUTTONS --------

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Button(
                                    onClick = {

                                        val connRepo = ConnectionRepository()

                                        val currentUser = FirebaseAuth.getInstance().currentUser!!.uid
                                        val otherUser = request.user.id

                                        connRepo.createConnection(
                                            userA = currentUser,
                                            userB = otherUser
                                        )

                                        // remove request from UI
                                        requests = requests.filterNot {
                                            it.user.id == request.user.id
                                        }

                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Accept")
                                }

                                OutlinedButton(
                                    onClick = {
                                        requests = requests.filterNot {
                                            it.user.id == request.user.id
                                        }
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Decline")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MessageRequestPreview() {
    MaterialTheme {
        MessageRequestScreen()
    }
}