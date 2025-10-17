package com.example.breedsmvvmcleanarchitectureprojectapp.data.remote

import com.example.breedsmvvmcleanarchitectureprojectapp.data.model.MessageApiJsonData
import retrofit2.Response

class MessageRemoteDataSource(private val retrofitAPI: RetrofitAPI) {
    suspend fun fetchBreeds(): Response<MessageApiJsonData?>? {
        return retrofitAPI.getBreeds()
    }
}