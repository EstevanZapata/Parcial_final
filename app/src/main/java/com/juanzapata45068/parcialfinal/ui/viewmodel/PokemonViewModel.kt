package com.juanzapata45068.parcialfinal.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juanzapata45068.parcialfinal.data.model.PokemonListResponse
import com.juanzapata45068.parcialfinal.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PokemonViewModel : ViewModel() {

    private val repository = PokemonRepository()

    private val _pokemonList = MutableStateFlow<UiState<PokemonListResponse>>(UiState.Loading)
    val pokemonList: StateFlow<UiState<PokemonListResponse>> = _pokemonList

    init {
        fetchPokemonList()
    }

    fun fetchPokemonList() {
        viewModelScope.launch {
            _pokemonList.value = UiState.Loading

            val result = repository.getPokemonList(limit = 20)

            _pokemonList.value = if (result.isSuccess) {
                UiState.Success(result.getOrNull()!!)
            } else {
                UiState.Error(result.exceptionOrNull()?.message ?: "Error desconocido")
            }
        }
    }
}
