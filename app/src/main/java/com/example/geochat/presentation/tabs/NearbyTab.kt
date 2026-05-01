package com.example.geochat.presentation.tabs


import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.example.geochat.core.theme.AppThemeProvider
import com.example.geochat.data.*
import com.example.geochat.presentation.theme.GeoChatTheme
import com.example.geochat.data.repository.NearbyRepository
import com.example.geochat.data.repository.RequestRepository
import com.example.geochat.utils.parseLocation
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

enum class FilterType {
    ALL, KNOWN, UNKNOWN, ONLINE
}

@Composable
fun NearbyTab() {
    val repo = NearbyRepository()
    val requestRepo = RequestRepository()


    var activeFilter by remember { mutableStateOf(FilterType.ALL) }
    var requestsSent by remember { mutableStateOf(setOf<String>()) }

    var nearbyUsers by remember { mutableStateOf<List<User>>(emptyList()) }
    var radius by remember { mutableStateOf(5) }
    var showRadiusMenu by remember { mutableStateOf(false) }

    var connectedUsers by remember { mutableStateOf(setOf<String>()) }


        LaunchedEffect(radius) {

            val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return@LaunchedEffect

            FirebaseFirestore.getInstance()
                .collection("users")
                .document(uid)
                .get()
                .addOnSuccessListener { doc ->

                    val myLocation = doc.getString("location") ?: return@addOnSuccessListener

                    val parsed = parseLocation(myLocation) ?: return@addOnSuccessListener

                    repo.getNearbyUsers(
                        parsed.first,
                        parsed.second,
                        radius
                    ) { result ->

                        val uid = FirebaseAuth.getInstance().currentUser?.uid

                        nearbyUsers = result.filter {
                            it.id != uid
                        }
                    }
                }
        }

    LaunchedEffect(Unit) {

        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return@LaunchedEffect

        FirebaseFirestore.getInstance()
            .collection("connections")
            .addSnapshotListener { snap, _ ->

                if (snap != null) {

                    val ids = mutableSetOf<String>()

                    for (doc in snap.documents) {

                        val userA = doc.getString("userA")
                        val userB = doc.getString("userB")

                        if (userA == uid) {
                            userB?.let { ids.add(it) }
                        }

                        if (userB == uid) {
                            userA?.let { ids.add(it) }
                        }
                    }

                    connectedUsers = ids
                }
            }
    }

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
                    color = Color(0xFF1E3A8A),
                    shape = RoundedCornerShape(
                        bottomStart = 32.dp,
                        bottomEnd = 32.dp
                    )
                )
                .statusBarsPadding()
                .padding(20.dp)
        ) {

            Column {

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        text = "Nearby (${radius} KM)",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )



                    Box {

                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier
                                .clickable {
                                    showRadiusMenu = true
                                }
                        )

                        DropdownMenu(
                            expanded = showRadiusMenu,
                            onDismissRequest = { showRadiusMenu = false }
                        ) {

                            (1..10).forEach { km ->

                                DropdownMenuItem(
                                    text = { Text("$km KM") },
                                    onClick = {

                                        radius = km
                                        showRadiusMenu = false

                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "📍 Showing active users around Chinchwad",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.9f)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // -------- FILTER CHIPS --------

                val chipColors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.surface,
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.horizontalScroll(rememberScrollState())
                ) {

                    FilterChip(
                        selected = activeFilter == FilterType.ALL,
                        onClick = { activeFilter = FilterType.ALL },
                        label = { Text("All") },
                        colors = chipColors,
                        shape = RoundedCornerShape(20.dp)
                    )

                    FilterChip(
                        selected = activeFilter == FilterType.KNOWN,
                        onClick = { activeFilter = FilterType.KNOWN },
                        label = { Text("Known") },
                        colors = chipColors,
                        shape = RoundedCornerShape(20.dp)
                    )

                    FilterChip(
                        selected = activeFilter == FilterType.UNKNOWN,
                        onClick = { activeFilter = FilterType.UNKNOWN },
                        label = { Text("Unknown") },
                        colors = chipColors,
                        shape = RoundedCornerShape(20.dp)
                    )

                    FilterChip(
                        selected = activeFilter == FilterType.ONLINE,
                        onClick = { activeFilter = FilterType.ONLINE },
                        label = { Text("Online Only") },
                        colors = chipColors,
                        shape = RoundedCornerShape(20.dp)
                    )
                }
            }
        }

        // ---------------- GRID ----------------

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(
                bottom = 90.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(nearbyUsers, key = { it.id }){ nearby ->

                val user = nearby
                val isSent = requestsSent.contains(user.id)

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        // -------- Avatar --------

                        Box {

                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .background(
                                        brush = Brush.linearGradient(
                                            listOf(
                                                Color(0xFF1E3A8A),
                                                Color(0xFF14B8A6)
                                            )
                                        ),
                                        shape = CircleShape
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
                            }

                            if (user.isOnline) {
                                Box(
                                    modifier = Modifier
                                        .size(14.dp)
                                        .align(Alignment.TopEnd)
                                        .background(Color.Green, CircleShape)
                                        .border(
                                            2.dp,
                                            MaterialTheme.colorScheme.surface,
                                            CircleShape
                                        )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = user.name,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            maxLines = 1
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "${user.distance ?: ""} away",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant                        )

                        if (user.mutualConnections != null &&
                            user.mutualConnections > 0
                        ) {

                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Icon(
                                    imageVector = Icons.Default.Group,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp),
                                    tint = Color(0xFF14B8A6)
                                )

                                Spacer(modifier = Modifier.width(4.dp))

                                Text(
                                    text = "${user.mutualConnections} mutual",
                                    fontSize = 12.sp,
                                    color = Color(0xFF14B8A6)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // -------- BUTTON --------

                        when {

                            connectedUsers.contains(user.id) -> {

                                Button(
                                    onClick = {
                                        // open chat
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Message")
                                }
                            }

                            isSent -> {

                                Button(
                                    onClick = {},
                                    enabled = false,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Request Sent")
                                }
                            }

                            else -> {

                                OutlinedButton(
                                    onClick = {

                                        requestRepo.sendRequest(user.id)

                                        requestsSent = requestsSent + user.id
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Send Request")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview(name = "Light Mode", showSystemUi = true)
@Preview(name = "Dark Mode", showSystemUi = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun NearbyPreview() {

    AppThemeProvider {
        GeoChatTheme {
            NearbyTab()
        }
    }

}