package com.juanzapata45068.parcialfinal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.juanzapata45068.parcialfinal.ui.components.DogCard
import com.juanzapata45068.parcialfinal.ui.viewmodel.DogViewModel
import com.juanzapata45068.parcialfinal.ui.viewmodel.UiState

@Composable
fun DogScreen(
    viewModel: DogViewModel = viewModel()
) {
    val uiState by viewModel.dogImage.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🐶 Random Dogs",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        when (val state = uiState) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is UiState.Success -> {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    DogCard(dogResponse = state.data)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { viewModel.fetchRandomDog() }) {
                        Text("Next Dog! 🐶")
                    }
                }
            }
            is UiState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "😵 Error: ${state.message}",
                            color = Color.Red
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { viewModel.fetchRandomDog() }) {
                            Text("Reintentar")
                        }
                    }
                }
            }
        }
    }
}
