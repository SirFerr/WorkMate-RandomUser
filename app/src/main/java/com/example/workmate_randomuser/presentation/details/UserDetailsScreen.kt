package com.example.workmate_randomuser.presentation.details

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.workmate_randomuser.Utility.copyToClipboard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailsScreen(
    viewModel: UserDetailsViewModel,
    userId: String,
    onBack: () -> Unit
) {
    var confirmDeleteDialog by remember { mutableStateOf(false) }


    val context = LocalContext.current

    LaunchedEffect(userId) { viewModel.load(userId) }
    val ui by viewModel.state.collectAsState()

    var selectedTab by remember { mutableStateOf(0) }

    val tabTitles = listOf("Identity", "Contact", "Location", "Media")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("User Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                },
                actions = {
                    IconButton(onClick = { confirmDeleteDialog = true }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete user",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (confirmDeleteDialog) {
            AlertDialog(
                onDismissRequest = { confirmDeleteDialog = false },
                title = { Text("Delete user?") },
                text = { Text("This action cannot be undone.") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            confirmDeleteDialog = false
                            viewModel.deleteUser { onBack() }
                        }
                    ) {
                        Text("Delete", color = MaterialTheme.colorScheme.error)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { confirmDeleteDialog = false }) {
                        Text("Cancel")
                    }
                }
            )
        }

        ui.user?.let { u ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 16.dp)
            ) {

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = u.avatarLarge,
                        contentDescription = null,
                        modifier = Modifier
                            .size(130.dp)
                            .padding(vertical = 12.dp)
                    )
                }

                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    edgePadding = 12.dp
                ) {
                    tabTitles.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = { Text(title) }
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))

                when (selectedTab) {
                    0 -> IdentityTab(u, context)
                    1 -> ContactTab(u, context)
                    2 -> LocationTab(u, context)
                    3 -> MediaTab(u, context)
                }
            }
        }
    }
}

@Composable
private fun IdentityTab(u: com.example.workmate_randomuser.domain.model.User, context: Context) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { InfoItem("Full name", "${u.firstName} ${u.lastName}", context) }
        item { InfoItem("Gender", u.gender, context) }
        item { InfoItem("Age", u.age?.toString(), context) }
        item { InfoItem("Nationality", u.nat, context) }
    }
}

@Composable
private fun ContactTab(u: com.example.workmate_randomuser.domain.model.User, context: Context) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { InfoItem("Email", u.email, context) }
        item { InfoItem("Phone", u.phone, context) }
        item { InfoItem("Username", u.username, context) }
    }
}

@Composable
private fun LocationTab(u: com.example.workmate_randomuser.domain.model.User, context: Context) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { InfoItem("Country", u.country, context) }
        item { InfoItem("State", u.state, context) }
        item { InfoItem("City", u.city, context) }
        item { InfoItem("Street", u.street, context) }
        item { InfoItem("Postcode", u.postcode, context) }
        item { InfoItem("Latitude", u.latitude, context) }
        item { InfoItem("Longitude", u.longitude, context) }
        item { InfoItem("Timezone", u.timezone, context) }
    }
}

@Composable
private fun MediaTab(u: com.example.workmate_randomuser.domain.model.User, context: Context) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { InfoItem("Avatar Large", u.avatarLarge, context) }
        item { InfoItem("Avatar Medium", u.avatarMedium, context) }
        item { InfoItem("Avatar Thumb", u.avatarThumb, context) }
    }
}

@Composable
private fun InfoItem(label: String, value: String?, context: Context) {
    if (value.isNullOrBlank()) return

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { copyToClipboard(context, label, value) }
            .padding(vertical = 6.dp)
    ) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}
