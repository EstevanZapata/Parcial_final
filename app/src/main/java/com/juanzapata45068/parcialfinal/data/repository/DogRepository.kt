package com.juanzapata45068.parcialfinal.data.repository

import com.juanzapata45068.parcialfinal.data.model.DogBreedsResponse
import com.juanzapata45068.parcialfinal.data.model.DogResponse
import com.juanzapata45068.parcialfinal.data.remote.RetrofitInstance

class DogRepository {

    private val api = RetrofitInstance.dogApi

    suspend fun getRandomDog(): Result<DogResponse> {
        return try {
            Result.success(api.getRandomDog())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getRandomDogByBreed(breed: String): Result<DogResponse> {
        return try {
            Result.success(api.getRandomDogByBreed(breed))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getAllBreeds(): Result<DogBreedsResponse> {
        return try {
            Result.success(api.getAllBreeds())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
