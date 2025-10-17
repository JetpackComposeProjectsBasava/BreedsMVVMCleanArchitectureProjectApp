package com.example.breedsmvvmcleanarchitectureprojectapp.presentation.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.breedsmvvmcleanarchitectureprojectapp.domain.model.Breed
import com.example.breedsmvvmcleanarchitectureprojectapp.presentation.viewmodel.MessageViewModel
import com.example.breedsmvvmcleanarchitectureprojectapp.presentation.viewmodel.UiState
import com.example.breedsmvvmcleanarchitectureprojectapp.ui.theme.BreedsMVVMCleanArchitectureProjectAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BreedsMVVMCleanArchitectureProjectAppTheme {
                val viewModel: MessageViewModel = hiltViewModel()
                MessageScreen(viewModel)
                /**
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
                */
            }
        }
    }
}

@Composable
fun MessageScreen(viewModel: MessageViewModel,
                  modifier: Modifier = Modifier) {
    val state = viewModel.uiState.collectAsState()
    when (state.value) {
        is UiState.Loading -> LoadingScreen()
        is UiState.Error -> ErrorScreen(message = (state.value as UiState.Error).toString())
        is UiState.Success -> MainMessageList(breeds = (state.value as UiState.Success).data)
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box (modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorScreen(message: String, modifier: Modifier = Modifier) {
    Box (modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center) {
        Text(text = message)
    }
}

@Composable
fun MainMessageList(breeds: List<Breed>, modifier: Modifier = Modifier) {
    Column (modifier = modifier.fillMaxWidth().padding(20.dp)) {
        Spacer(modifier = Modifier.padding(40.dp))
        Text(text = "MVVM Clean Architecture",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp))
        Text(text = "List of Breeds",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp))
        LazyColumn (contentPadding = PaddingValues(vertical = 8.dp)) {
            items(breeds) { breed ->
                val subBreeds = breed.subBreeds
                Card (modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp, horizontal = 4.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp), // Softer elevation
                        shape = MaterialTheme.shapes.medium) {

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = breed.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (subBreeds.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = subBreeds.joinToString(", "),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BreedsMVVMCleanArchitectureProjectAppTheme {
        Greeting("Android")
    }
}
