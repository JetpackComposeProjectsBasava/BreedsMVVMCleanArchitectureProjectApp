package com.example.breedsmvvmcleanarchitectureprojectapp.data.model

data class MessageApiJsonData(
    val status: String,
    val message: Map<String, List<String>>
)