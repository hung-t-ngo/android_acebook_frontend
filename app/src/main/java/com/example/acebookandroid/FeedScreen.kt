package com.example.acebookandroid

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun FeedScreen(viewModel: ViewModel) {
    var postContent by remember {mutableStateOf("")}

    LaunchedEffect(Unit) {
        viewModel.fetchPosts()
    }

    Scaffold(
        topBar = {
            TopBar(onLogout = {
                // TODO: Clear token
            })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            PostComposer(
                content = postContent,
                onChange = {postContent = it},
                onSubmit = {
                    if (postContent.isNotBlank()) {
                        viewModel.createPost(postContent)
                        postContent = ""
                    }
                },
                onCancel = {postContent = ""})

            Spacer(modifier = Modifier.height(16.dp))

            if (viewModel.errorMessage != null) {
                Text(
                    text = viewModel.errorMessage!!,
                    color = MaterialTheme.colorScheme.error
                )
            } else if (viewModel.isLoading) {
                CircularProgressIndicator()
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(viewModel.posts, key = { it._id }) { post ->
                        PostCard(post)
                    }
                }
            }
        }
    }
}

@Composable
fun TopBar(onLogout: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Acebook", style = MaterialTheme.typography.titleLarge)
        TextButton(onClick = onLogout) {
            Text("Logout")
        }
    }
}

@Composable
fun PostComposer(
    content: String,
    onChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onCancel: () -> Unit,
    ) {
    Column {
        TextField(
            value = content,
            onValueChange = onChange,
            placeholder = { Text("What's on your mind?") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onCancel) {
                Text("Cancel")
            }
            Button(onClick = onSubmit) {
                Text("Post")
            }
        }
    }
}

@Composable
fun PostCard(post: Post) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = post.author.username, fontWeight = FontWeight.Bold)
            Text(text = post.createdAt, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = post.content)
        }
    }
}

