package com.juanzapata45068.parcialfinal.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juanzapata45068.parcialfinal.data.model.DogResponse
import com.juanzapata45068.parcialfinal.data.repository.DogRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DogViewModel : ViewModel() {

    private val repository = DogRepository()

    private val _dogImage = MutableStateFlow<UiState<DogResponse>>(UiState.Loading)
    val dogImage: StateFlow<UiState<DogResponse>> = _dogImage

    init {
        fetchRandomDog()
    }

    fun fetchRandomDog() {
        viewModelScope.launch {
            _dogImage.value = UiState.Loading
            val result = repository.getRandomDog()
            _dogImage.value = if (result.isSuccess) {
                UiState.Success(result.getOrNull()!!)
            } else {
                UiState.Error(result.exceptionOrNull()?.message ?: "Error")
            }
        }
    }
}
