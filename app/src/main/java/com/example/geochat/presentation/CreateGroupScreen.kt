package com.example.geochat.presentation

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.geochat.data.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateGroupScreen(
    navController: NavController? = null
) {

    var groupName by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var privacy by remember { mutableStateOf("public") }
    var radius by remember { mutableStateOf("") }
    var selectedMembers by remember { mutableStateOf(setOf<String>()) }

    val connections = DummyData.connections

    Column(modifier = Modifier.fillMaxSize()) {

        // ---------------- TOP BAR ----------------

        TopAppBar(
            title = { Text("Create Group", fontWeight = FontWeight.Bold) },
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

        // ---------------- FORM ----------------

        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            // -------- GROUP NAME --------

            Text("Group Name *", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(6.dp))

            OutlinedTextField(
                value = groupName,
                onValueChange = { groupName = it },
                placeholder = { Text("e.g., Coffee Lovers Club") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                singleLine = true
            )

            Spacer(Modifier.height(20.dp))

            // -------- DESCRIPTION --------

            Text("Description", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(6.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                placeholder = { Text("Describe what your group is about...") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                minLines = 4
            )

            Spacer(Modifier.height(20.dp))

            // -------- SELECT MEMBERS --------

            Text(
                "Select Members (${selectedMembers.size})",
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.outline,
                        RoundedCornerShape(16.dp)
                    )
            ) {

                LazyColumn {

                    items(connections) { connection ->

                        val user = connection.user
                        val isSelected = selectedMembers.contains(user.id)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedMembers =
                                        if (isSelected)
                                            selectedMembers - user.id
                                        else
                                            selectedMembers + user.id
                                }
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            // Avatar
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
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
                            }

                            Spacer(Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(user.name, fontWeight = FontWeight.Medium)
                                Text(
                                    user.username,
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )
                            }

                            // Check Circle
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .border(
                                        2.dp,
                                        if (isSelected)
                                            Color(0xFF14B8A6)
                                        else
                                            Color.Gray,
                                        CircleShape
                                    )
                                    .background(
                                        if (isSelected)
                                            Color(0xFF14B8A6)
                                        else
                                            Color.Transparent,
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isSelected) {
                                    Icon(
                                        Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // -------- PRIVACY --------

            Text("Privacy *", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

                listOf("public", "private").forEach { type ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { privacy = type }
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.outline,
                                RoundedCornerShape(16.dp)
                            )
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        RadioButton(
                            selected = privacy == type,
                            onClick = { privacy = type }
                        )

                        Spacer(Modifier.width(8.dp))

                        Column {
                            Text(
                                if (type == "public") "Public" else "Private",
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                if (type == "public")
                                    "Nearby users can join"
                                else
                                    "Invite only",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // -------- RADIUS DROPDOWN --------

            Text("Location Radius *", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))

            var expanded by remember { mutableStateOf(false) }

            Box {

                OutlinedTextField(
                    value = radius,
                    onValueChange = {},
                    modifier = Modifier.fillMaxWidth(),
                    readOnly = true,
                    placeholder = { Text("Select radius") },
                    shape = RoundedCornerShape(16.dp),
                    trailingIcon = {
                        Icon(Icons.Default.ArrowDropDown, null)
                    }
                )

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    listOf("2 km", "5 km", "10 km", "25 km").forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                radius = it
                                expanded = false
                            }
                        )
                    }
                }

                Spacer(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable { expanded = true }
                )
            }

            Spacer(Modifier.height(20.dp))

            // -------- INFO BOX --------

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFFE0F2FE),
                        RoundedCornerShape(16.dp)
                    )
                    .padding(14.dp)
            ) {
                Text(
                    "💡 Your group will be visible to people within the selected radius from your current location.",
                    fontSize = 13.sp,
                    color = Color(0xFF1E40AF)
                )
            }

            Spacer(Modifier.height(24.dp))

            // -------- CREATE BUTTON --------

            Button(
                onClick = { navController?.popBackStack() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1E3A8A)
                )
            ) {
                Icon(Icons.Default.Add, null)
                Spacer(Modifier.width(6.dp))
                Text("Create Group")
            }

            Spacer(Modifier.height(40.dp))
        }
    }
}


@Preview(showBackground = true)
@Composable
fun CreateGroupPreview() {
    MaterialTheme {
        CreateGroupScreen()
    }
}