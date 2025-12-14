package com.techbol.test.ui.task

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.techbol.test.domain.User
import com.techbol.test.ui.theme.MyApplicationTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskItemScreen(
    modifier: Modifier = Modifier,
    viewModel: TaskItemViewModel = hiltViewModel(),
    onItemClicked: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Tasks") })
        },
        modifier = modifier
    ) { paddingValues ->
        when (val state = uiState) {
            is TaskItemUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is TaskItemUiState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "Error: ${state.throwable.message}")
                }
            }
            is TaskItemUiState.Success -> {
                UserList(
                    users = state.data, 
                    modifier = Modifier.padding(paddingValues), 
                    onItemClicked = onItemClicked
                )
            }
        }
    }
}

@Composable
internal fun UserList(
    users: List<User>,
    modifier: Modifier = Modifier,
    onItemClicked: (String)->Unit,
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(users) { user ->
            UserItem(user = user, onItemClicked = onItemClicked)
        }
    }
}

@Composable
fun UserItem(user: User, onItemClicked: (String)->Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onItemClicked(user.id) }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Name: ${user.name}")
            Text(text = "Email: ${user.email}")
        }
    }
}

// Previews

@Preview(showBackground = true)
@Composable
private fun DefaultPreview() {
    val mockUsers = listOf(
        User("1", "John Doe", "john.doe@example.com", "", "", "", ""),
        User("2", "Jane Smith", "jane.smith@example.com", "", "", "", "")
    )
    MyApplicationTheme {
        UserList(users = mockUsers, onItemClicked = {})
    }
}
