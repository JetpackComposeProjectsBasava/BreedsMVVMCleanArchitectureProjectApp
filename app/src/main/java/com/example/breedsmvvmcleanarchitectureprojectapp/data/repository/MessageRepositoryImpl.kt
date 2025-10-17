package com.example.breedsmvvmcleanarchitectureprojectapp.data.repository

import com.example.breedsmvvmcleanarchitectureprojectapp.data.remote.MessageRemoteDataSource
import com.example.breedsmvvmcleanarchitectureprojectapp.domain.model.Breed
import com.example.breedsmvvmcleanarchitectureprojectapp.domain.repository.MessageRepository

class MessageRepositoryImpl(
    private val messageRemoteDataSource: MessageRemoteDataSource
) : MessageRepository {
    override suspend fun getAllBreeds(): List<Breed> {
        val response = messageRemoteDataSource.fetchBreeds()
        try {
            if (response?.isSuccessful == true) {
                val messageApiJsonData = response.body()
                messageApiJsonData?.let { apiData ->
                    return apiData.message.map { (breed, subBreeds) ->
                        Breed(breed, subBreeds)
                    }
                }
                return emptyList()
            } else {
                return emptyList()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            return emptyList()
        }
    }
}