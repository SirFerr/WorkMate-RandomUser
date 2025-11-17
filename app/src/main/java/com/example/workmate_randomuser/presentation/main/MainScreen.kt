package com.example.workmate_randomuser.presentation.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@ExperimentalMaterial3Api
@Composable
fun MainScreen(
    viewModel: MainViewModel,
    onOpenDetails: (String) -> Unit
) {
    val ui by viewModel.state.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Random Users") }) }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            GenderSelector(ui.gender, viewModel::changeGender)
            NationalitySelector(ui.nat, viewModel::changeNat)

            Button(
                onClick = { viewModel.generate(onOpenDetails) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generate")
            }

            if (ui.isLoading) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }

            ui.error?.let { error ->
                Text(error.uiMessage, color = MaterialTheme.colorScheme.error)
            }

            Divider()

            Text(
                text = "Saved Users",
                style = MaterialTheme.typography.titleMedium
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(ui.users) { user ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clickable { onOpenDetails(user.id) }
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {
                        AsyncImage(
                            model = user.avatarThumb ?: user.avatarMedium ?: user.avatarLarge,
                            contentDescription = null,
                            modifier = Modifier.size(48.dp)
                        )

                        Spacer(Modifier.width(12.dp))

                        Column {
                            val name = "${user.firstName.orEmpty()} ${user.lastName.orEmpty()}".trim()
                                .ifEmpty { "Unknown" }

                            Text(name)
                            Text(
                                listOfNotNull(user.city, user.country).joinToString(", ")
                                    .ifEmpty { "No location" },
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BaseDropdownSelector(
    label: String,
    selected: String,
    items: List<String>,
    onChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onChange(item)
                        expanded = false
                    }
                )
            }
        }
    }
}



@Composable
fun GenderSelector(
    selected: String,
    onChange: (String) -> Unit
) {
    val items = listOf("any", "male", "female")

    BaseDropdownSelector(
        label = "Gender",
        selected = selected,
        items = items,
        onChange = onChange
    )
}

@Composable
fun NationalitySelector(
    selected: String,
    onChange: (String) -> Unit
) {
    val items = listOf("any", "US", "GB", "DE", "FR", "ES", "NL", "IT")

    BaseDropdownSelector(
        label = "Nationality",
        selected = selected,
        items = items,
        onChange = onChange
    )
}

