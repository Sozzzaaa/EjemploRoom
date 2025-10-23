package upiita.ejercicio.ejemploroom.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import upiita.ejercicio.ejemploroom.viewmodel.UserViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search


@ExperimentalMaterial3Api
@Composable
fun UserListScreen(viewModel: UserViewModel, onSearch: () -> Unit) {
    val users by viewModel.users.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadUsers() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("User List") },
                actions = { IconButton(onClick = onSearch) { Icon(Icons.Default.Search, null) } }
            )
        }
    ) { padding ->
        LazyColumn(Modifier.padding(padding)) {
            items(users) { user ->
                ListItem(
                    headlineText = { Text(user.name) },
                    supportingText = { Text(user.email) }
                )
            }
        }
    }
}