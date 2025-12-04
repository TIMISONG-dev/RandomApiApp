package timisongdev.wmproject.presentation.detail

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import coil.compose.AsyncImage
import timisongdev.wmproject.domain.User
import timisongdev.wmproject.ui.theme.WMProjectTheme
import androidx.compose.material3.*
import androidx.compose.ui.graphics.vector.ImageVector
import org.koin.android.ext.android.get

class UserDetailActivity : ComponentActivity() {

    private lateinit var viewModel: UserDetailViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val userId = intent.getLongExtra("userId", -1)
        if (userId == -1L) {
            finish()
            return
        }

        viewModel = ViewModelProvider(
            this,
            UserDetailViewModel.Factory(userId, get())
        )[UserDetailViewModel::class.java]

        setContent {
            WMProjectTheme {
                UserDetailScreenContent(
                    viewModel = viewModel,
                    onBack = { finish() }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailScreenContent(
    viewModel: UserDetailViewModel,
    onBack: () -> Unit
) {
    val user by viewModel.user.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        user?.let {
            UserDetailContent(
                it,
                Modifier.padding(padding))
        } ?: Box(Modifier.fillMaxSize(), Alignment.Center) {
                Text("User not found")
            }
    }
}

@Composable
fun UserDetailContent(user: User, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = user.pictureLarge,
            contentDescription = null,
            modifier = Modifier
                .size(180.dp)
                .clip(CircleShape)
                .border(4.dp, MaterialTheme.colorScheme.primary, CircleShape)
        )

        Spacer(modifier = Modifier.height(32.dp))

        DetailRow(Icons.Default.Person,
            "Full Name", user.fullName)
        DetailRow(Icons.Default.AccountBox,
            "First Name", user.firstName)
        DetailRow(Icons.Default.AccountCircle,
            "Last Name", user.lastName)
        DetailRow(Icons.Default.FavoriteBorder,
            "Gender", user.gender.replaceFirstChar { it.uppercase() })
        DetailRow(Icons.Default.Info,
            "Age", user.age.toString())
        DetailRow(Icons.Default.LocationOn,
            "Country", user.country.uppercase())
        DetailRow(Icons.Default.DateRange,
            "Date of Birth", user.dateOfBirth)
    }
}

@Composable
private fun DetailRow(image: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Icon(
            image,
            "detail"
        )
        Spacer(Modifier.padding(8.dp))
        Text(
            text = "$label:",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(140.dp)
        )
        Text(text = value)
    }
}