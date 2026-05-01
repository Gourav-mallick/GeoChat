package com.example.geochat.presentation.tabs


import android.content.Context
import android.location.Geocoder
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.example.geochat.core.theme.AppThemeProvider
import com.example.geochat.core.theme.LocalThemeState
import com.example.geochat.core.theme.ThemeType
import com.example.geochat.data.*
import com.example.geochat.data.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import java.util.Locale


@Composable
fun ProfileTab(
    onNavigateToRequests: () -> Unit,
    onLogout: () -> Unit
) {

    val themeState = LocalThemeState.current

    var radiusValue by remember { mutableStateOf(5f) }
    var showInNearby by remember { mutableStateOf(true) }
    var invisibleMode by remember { mutableStateOf(false) }
    var usernameError by remember { mutableStateOf<String?>(null) }

    val authRepository = AuthRepository()

    var currentUser by remember { mutableStateOf<User?>(null) }

    LaunchedEffect(Unit) {

        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return@LaunchedEffect

        authRepository.listenUser(uid) { user ->
            currentUser = user
        }
    }


    val email = FirebaseAuth.getInstance().currentUser?.email ?: ""

    var editBio by remember { mutableStateOf(false) }
    var bioText by remember { mutableStateOf("") }


    val context = LocalContext.current

    val locationName = remember(currentUser?.location) {

        currentUser?.location?.let {

            val parts = it.split(",")

            if (parts.size == 2) {

                val lat = parts[0].toDouble()
                val lon = parts[1].toDouble()

                getAddressFromLocation(context, lat, lon)

            } else "Unknown"
        } ?: "Unknown"
    }

    val connections = DummyData.connections
    val groups = DummyData.groups
    val messageRequests = DummyData.messageRequests
    val blockedUsers = DummyData.blockedUsers




    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {

        // ---------------- HEADER ----------------

        item {

            currentUser?.let { user ->

                ProfileHeader(
                    user = user,
                    connectionCount = connections.size,
                    groupCount = groups.size,
                    requestCount = messageRequests.size
                )

            }
        }
        // ---------------- PERSONAL INFO ----------------

        item {
            ProfileCard("Personal Info", Icons.Default.Person) {
                ProfileClickableRow("Phone", "+91 98765 43210")
                ProfileClickableRow("Email", email)
                if (editBio) {

                    Column {

                        OutlinedTextField(
                            value = bioText,
                            onValueChange = { bioText = it },
                            label = { Text("Your Bio") },
                            modifier = Modifier.fillMaxWidth(),
                            maxLines = 3
                        )

                        Spacer(Modifier.height(6.dp))

                        Button(
                            onClick = {

                                val uid = FirebaseAuth.getInstance().currentUser?.uid

                                uid?.let {
                                    authRepository.updateBio(it, bioText)
                                }

                                editBio = false
                            }
                        ) {
                            Text("Save")
                        }
                    }

                } else {

                    ProfileClickableRow(
                        "About me",
                        currentUser?.bio ?: "Add bio",
                        onClick = {
                            bioText = currentUser?.bio ?: ""
                            editBio = true
                        }
                    )
                }
            }
        }

        // ---------------- CONNECTIONS ----------------

        item {
            ProfileCard("Connections", Icons.Default.Group) {

                ProfileClickableRow(
                    "My Connections",
                    connections.size.toString()
                )

                ProfileClickableRow(
                    "Message Requests",
                    messageRequests.size.toString(),
                    onClick = onNavigateToRequests
                )

                ProfileClickableRow(
                    "Blocked Users",
                    blockedUsers.size.toString()
                )
            }
        }

        // ---------------- LOCATION SETTINGS ----------------

        item {
            ProfileCard("Location Settings", Icons.Default.LocationOn) {

                ProfileClickableRow(
                    "Current Location",
                    locationName
                )
                Spacer(Modifier.height(6.dp))

                Text("Radius")
                Slider(
                    value = radiusValue,
                    onValueChange = { radiusValue = it },
                    valueRange = 1f..10f
                )
                Text(
                    "${radiusValue.toInt()} km",
                    color = Color(0xFF14B8A6),
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(6.dp))

                SwitchRow("Show me in Nearby", showInNearby) {
                    showInNearby = it
                }

                SwitchRow("Invisible Mode", invisibleMode) {
                    invisibleMode = it
                }
            }
        }

        // ---------------- PRIVACY SETTINGS ----------------

        item {
            ProfileCard("Privacy Settings", Icons.Default.Security) {
                ProfileClickableRow("Who can send message request", "Everyone")
                ProfileClickableRow("Who can see my location", "Connections")
                ProfileClickableRow("Last Seen visibility", "Connections only")
            }
        }

        // ---------------- NOTIFICATION SETTINGS ----------------

        item {
            ProfileCard("Notification Settings", Icons.Default.Notifications) {
                SwitchRow("New Message", true) {}
                SwitchRow("Group Message", true) {}
                SwitchRow("Nearby Alert", false) {}
                SwitchRow("Request Notification", true) {}
            }
        }

        // ---------------- APP SETTINGS ----------------

        item {
            ProfileCard("App Settings", Icons.Default.Settings) {

                SwitchRow(
                    "Dark Mode",
                    themeState.theme == ThemeType.Dark
                ) {
                    themeState.toggleTheme()
                }

                ProfileClickableRow("Language", "English")

                ProfileClickableRow(
                    "Clear Chat History",
                    "",
                    textColor = Color.Red
                )
            }
        }

        // ---------------- LOGOUT ----------------

        item {
            Spacer(Modifier.height(10.dp))

            OutlinedButton(
                onClick = {
                   // 🔴 clear Firebase session
                    FirebaseAuth.getInstance().signOut()

                    onLogout() // navigate to login

                },
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
                    .height(48.dp),
                border = BorderStroke(1.dp, Color.Red),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Default.Logout, null, tint = Color.Red)
                Spacer(Modifier.width(8.dp))
                Text("Logout", color = Color.Red)
            }

            Spacer(Modifier.height(12.dp))

            Text(
                "GeoChat v${com.example.geochat.BuildConfig.VERSION_NAME}",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


@Composable
fun ProfileHeader(
    user: User,
    connectionCount: Int,
    groupCount: Int,
    requestCount: Int
) {

    val repo = remember { AuthRepository() }

    var editUsername by remember { mutableStateOf(false) }
    var usernameText by remember { mutableStateOf(user.username) }

    val uid = FirebaseAuth.getInstance().currentUser?.uid

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color(0xFF1E3A8A),
                RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
            )
            .padding(20.dp)
            .statusBarsPadding()
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                "Profile",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            ProfileAvatar(user = user, onImageClick = {})

            Spacer(Modifier.height(8.dp))

            Text(
                user.name,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(Modifier.height(6.dp))

            // ---------------- USERNAME SECTION ----------------

            if (editUsername) {

                OutlinedTextField(
                    value = usernameText,
                    onValueChange = {
                        usernameText = if (it.startsWith("@")) it else "@$it"
                    },
                    label = { Text("Username") },
                    singleLine = true
                )

                Text(
                    "Enter your Insta user id for better connection",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp
                )

                Spacer(Modifier.height(6.dp))

                Button(
                    onClick = {

                        uid?.let {
                            repo.updateUsername(it, usernameText)
                        }

                        editUsername = false
                    }
                ) {
                    Text("Save")
                }

            } else {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        if (user.username.isEmpty()) "Set username"
                        else user.username,
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    Spacer(Modifier.width(6.dp))

                    Icon(
                        Icons.Default.Edit,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier
                            .size(18.dp)
                            .clickable {
                                editUsername = true
                            }
                    )
                }
            }

            Spacer(Modifier.height(6.dp))

            Text(
                user.bio,
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 13.sp
            )

            Spacer(Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                ProfileStat(connectionCount, "Connections")
                ProfileStat(groupCount, "Groups")
                ProfileStat(requestCount, "Requests")
            }
        }
    }

    Spacer(Modifier.height(10.dp))
}

@Composable
fun ProfileStat(value: Int, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            value.toString(),
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        Text(
            label,
            color = Color.White.copy(alpha = 0.7f),
            fontSize = 12.sp
        )
    }
}

@Composable
fun ProfileCard(
    title: String,
    icon: ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
    ){
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = Color(0xFF1E3A8A))
                Spacer(Modifier.width(8.dp))
                Text(title, fontWeight = FontWeight.SemiBold)
            }

            Spacer(Modifier.height(6.dp))

            content()
        }
    }
}

@Composable
fun SwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
fun ProfileClickableRow(
    title: String,
    value: String,
    textColor: Color = MaterialTheme.colorScheme.onSurface,
    onClick: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = onClick != null) {
                onClick?.invoke()
            }
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(title, fontSize = 14.sp)
            if (value.isNotEmpty()) {
                Text(
                    value,
                    fontSize = 12.sp,
                    color = textColor.copy(alpha = 0.7f)
                )
            }
        }

        Icon(Icons.Default.ChevronRight, null)
    }
}

fun getInitials(name: String): String {
    val parts = name.trim().split(" ")
    return when {
        parts.size >= 2 -> "${parts[0].first()}${parts[1].first()}".uppercase()
        parts.isNotEmpty() -> parts[0].take(2).uppercase()
        else -> "U"
    }
}


@Composable
fun ProfileAvatar(
    user: User,
    onImageClick: () -> Unit
) {

    Box(contentAlignment = Alignment.BottomEnd) {

        if (user.avatar.isNotEmpty()) {

            AsyncImage(
                model = user.avatar,
                contentDescription = null,
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.White, CircleShape)
            )

        } else {

            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = getInitials(user.name),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E3A8A)
                )
            }
        }

        // Camera Button

        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(CircleShape)
                .background(Color(0xFF14B8A6))
                .clickable { onImageClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.CameraAlt,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}



fun getAddressFromLocation(
    context: Context,
    latitude: Double,
    longitude: Double
): String {

    return try {

        val geocoder = Geocoder(context, Locale.getDefault())

        val addresses = geocoder.getFromLocation(latitude, longitude, 1)

        if (!addresses.isNullOrEmpty()) {

            val address = addresses[0]

            "${address.subLocality ?: ""}, ${address.locality ?: ""}"

        } else {
            "Unknown"
        }

    } catch (e: Exception) {
        "Unknown"
    }
}

@Preview(showSystemUi = true)
@Composable
fun ProfilePreview() {
    AppThemeProvider {
        ProfileTab(
            onNavigateToRequests = {},
            onLogout = {}
        )
    }
}