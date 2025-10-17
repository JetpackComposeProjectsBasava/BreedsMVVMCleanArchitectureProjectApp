package com.example.breedsmvvmcleanarchitectureprojectapp.domain.repository

import com.example.breedsmvvmcleanarchitectureprojectapp.domain.model.Breed

interface MessageRepository {
    suspend fun getAllBreeds(): List<Breed>
}