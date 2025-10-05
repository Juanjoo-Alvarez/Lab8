package com.example.lab8

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

data class LocationsState(
    val isLoading: Boolean = true,
    val data: List<Location> = emptyList(),
    val hasError: Boolean = false
)

class LocationsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LocationsState())
    val uiState: StateFlow<LocationsState> = _uiState.asStateFlow()

    init {
        loadLocations()
    }

    fun loadLocations() {
        viewModelScope.launch {
            _uiState.value = LocationsState(isLoading = true)

            // Simular llamada a internet - 4 segundos
            delay(4000)

            // Generar número aleatorio 1-10
            val randomNumber = Random.nextInt(1, 11)

            if (randomNumber % 2 == 0) {
                // Número par - mostrar datos
                _uiState.value = LocationsState(
                    isLoading = false,
                    data = LocationDb.getAllLocations(),
                    hasError = false
                )
            } else {
                // Número impar - mostrar error
                _uiState.value = LocationsState(
                    isLoading = false,
                    data = emptyList(),
                    hasError = true
                )
            }
        }
    }
}