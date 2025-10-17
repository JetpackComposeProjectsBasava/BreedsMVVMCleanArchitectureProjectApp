package com.example.breedsmvvmcleanarchitectureprojectapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.breedsmvvmcleanarchitectureprojectapp.domain.model.Breed
import com.example.breedsmvvmcleanarchitectureprojectapp.domain.usecase.GetBreedsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class UiState {
    object Loading : UiState()
    data class Success(val data: List<Breed>) : UiState()
    data class Error(val message: String) : UiState()
}

@HiltViewModel
class MessageViewModel @Inject constructor(private val getBreedsUseCase: GetBreedsUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    init {
        fetchBeeds()
    }
    fun fetchBeeds() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val breeds = getBreedsUseCase()
                _uiState.value = UiState.Success(breeds)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}