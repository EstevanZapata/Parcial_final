package com.juanzapata45068.parcialfinal.data.repository

import com.juanzapata45068.parcialfinal.data.model.CharacterResponse
import com.juanzapata45068.parcialfinal.data.remote.RetrofitInstance

class RickMortyRepository {

    private val api = RetrofitInstance.rickMortyApi

    suspend fun getCharacters(): Result<CharacterResponse> {
        return try {
            Result.success(api.getCharacters())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
