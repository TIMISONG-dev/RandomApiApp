package timisongdev.wmproject.presentation

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel
import timisongdev.wmproject.ui.theme.WMProjectTheme
import timisongdev.wmproject.presentation.generate.GenerateUserViewModel
import timisongdev.wmproject.presentation.list.UserListActivity
import java.util.Locale.getDefault

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WMProjectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GenerateUserScreen(
                        onNavigateToList = {
                            val intent = Intent(
                                this@MainActivity,
                                UserListActivity::class.java
                            )
                            startActivity(intent)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenerateUserScreen(
    viewModel: GenerateUserViewModel = koinViewModel(),
    onNavigateToList: () -> Unit,
) {
    val state by viewModel.uiState.collectAsState()

    val genders = listOf(
        "any",
        "male",
        "female"
    )
    val countries = listOf(
        "any", "AU", "BR", "CA", "CH", "DE", "DK", "ES", "FI", "FR",
        "GB", "IE", "IN", "MX", "NL", "NO", "NZ", "TR", "UA", "US"
    )

    var selectedGender by remember { mutableStateOf("any") }
    var selectedCountry by remember { mutableStateOf("any") }
    var genderExpanded by remember { mutableStateOf(false) }
    var countryExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            "Generate User",
            style = MaterialTheme.typography.headlineMedium
        )

        ExposedDropdownMenuBox(
            expanded = genderExpanded,
            onExpandedChange = { genderExpanded = it })
        {
            OutlinedTextField(
                value = selectedGender,
                onValueChange = {},
                readOnly = true,
                label = { Text("Gender") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = genderExpanded)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
            )
            ExposedDropdownMenu(expanded = genderExpanded, onDismissRequest = {
                genderExpanded = false
            }) {
                genders.forEach { gender ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                gender.replaceFirstChar {
                                    if (it.isLowerCase()) it.titlecase(
                                        getDefault()
                                    ) else it.toString()
                                }) },
                        onClick = {
                            selectedGender = gender
                            genderExpanded = false
                        }
                    )
                }
            }
        }

        ExposedDropdownMenuBox(
            expanded = countryExpanded,
            onExpandedChange = { countryExpanded = it })
        {
            OutlinedTextField(
                value = selectedCountry,
                onValueChange = {},
                readOnly = true,
                label = {
                    Text("Nationality")
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = countryExpanded)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
            )
            ExposedDropdownMenu(
                expanded = countryExpanded,
                onDismissRequest = {
                    countryExpanded = false
                })
            {
                countries.forEach { country ->
                    DropdownMenuItem(
                        text = {
                            Text(if (country == "any") "Any" else country)
                        },
                        onClick = {
                            selectedCountry = country
                            countryExpanded = false
                        }
                    )
                }
            }
        }

        Button(
            onClick = {
                val gender =
                    if (selectedGender == "any")
                        null
                    else
                        selectedGender
                val nat =
                    if (selectedCountry == "any")
                        null
                    else
                        selectedCountry
                viewModel.generateUser(gender, nat)
            },
            enabled = !state.isLoading,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text("Generate User")
        }

        Button (
            onClick = {
                onNavigateToList()
            },
            Modifier
                .fillMaxWidth()
        ) {
            Text (
                "Open List"
            )
        }

        if (state.isLoading) {
            CircularProgressIndicator()
        }

        state.error?.let {
            Text(
                it,
                color = MaterialTheme.colorScheme.error
            )
        }

        state.generatedUser?.let { user ->
            Text(
                "Success: ${user.fullName}",
                style = MaterialTheme.typography.titleMedium
            )
            LaunchedEffect(user) { onNavigateToList() }
        }
    }
}