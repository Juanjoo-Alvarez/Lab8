package com.example.lab8

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

data class LocationDetailState(
    val isLoading: Boolean = true,
    val data: Location? = null,
    val hasError: Boolean = false
)

class LocationDetailViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val _uiState = MutableStateFlow(LocationDetailState())
    val uiState: StateFlow<LocationDetailState> = _uiState.asStateFlow()

    private val locationId: Int = savedStateHandle.get<String>("locationId")?.toIntOrNull() ?: 1

    init {
        loadLocation()
    }

    fun loadLocation() {
        viewModelScope.launch {
            _uiState.value = LocationDetailState(isLoading = true)

            // Simular llamada a internet - 2 segundos
            delay(2000)

            // Generar número aleatorio 1-10
            val randomNumber = Random.nextInt(1, 11)

            if (randomNumber % 2 == 0) {
                // Número par - mostrar datos
                _uiState.value = LocationDetailState(
                    isLoading = false,
                    data = LocationDb.getLocationById(locationId),
                    hasError = false
                )
            } else {
                // Número impar - mostrar error
                _uiState.value = LocationDetailState(
                    isLoading = false,
                    data = null,
                    hasError = true
                )
            }
        }
    }
}