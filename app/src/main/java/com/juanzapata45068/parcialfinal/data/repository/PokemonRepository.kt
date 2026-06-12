package com.juanzapata45068.parcialfinal.data.repository

import com.juanzapata45068.parcialfinal.data.model.PokemonDetail
import com.juanzapata45068.parcialfinal.data.model.PokemonListResponse
import com.juanzapata45068.parcialfinal.data.remote.RetrofitInstance

class PokemonRepository {

    private val api = RetrofitInstance.pokemonApi

    suspend fun getPokemonList(limit: Int = 20): Result<PokemonListResponse> {
        return try {
            val response = api.getPokemonList(limit = limit)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPokemonDetail(name: String): Result<PokemonDetail> {
        return try {
            val response = api.getPokemonDetail(name)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
