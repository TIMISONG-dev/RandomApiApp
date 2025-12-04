package timisongdev.wmproject.presentation.list

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import timisongdev.wmproject.presentation.detail.UserDetailActivity
import timisongdev.wmproject.ui.theme.WMProjectTheme

class UserListActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WMProjectTheme {
                UserListScreenContent(
                    onUserClick = { userId ->
                        val intent = Intent(
                            this@UserListActivity,
                            UserDetailActivity::class.java
                        )
                        intent.putExtra("userId", userId)
                        startActivity(intent)
                    },
                    onBack = { finish() }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreenContent(
    viewModel: UserListViewModel = koinViewModel(),
    onUserClick: (Long) -> Unit,
    onBack: () -> Unit
) {
    val users by viewModel.users.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Generated Users") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack,
                            "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (users.isEmpty()) {
            Box(Modifier.fillMaxSize(), Alignment.Center) {
                Text("No users in list")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(users) { user ->
                    ListItem(
                        headlineContent = { Text(user.fullName) },
                        supportingContent = {
                            Text("${user.age} years • ${user.country}")
                        },
                        leadingContent = {
                            AsyncImage(
                                model = user.pictureThumbnail,
                                contentDescription = null,
                                modifier = Modifier.size(56.dp).clip(CircleShape)
                            )
                        },
                        modifier = Modifier
                            .clickable { onUserClick(user.id) }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}