package com.example.breedsmvvmcleanarchitectureprojectapp.domain.usecase

import com.example.breedsmvvmcleanarchitectureprojectapp.domain.repository.MessageRepository

class GetBreedsUseCase(private val messageRepository: MessageRepository) {
    suspend operator fun invoke() = messageRepository.getAllBreeds()
}