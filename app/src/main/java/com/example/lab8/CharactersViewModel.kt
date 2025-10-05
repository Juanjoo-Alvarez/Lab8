package com.example.lab8

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

data class CharactersState(
    val isLoading: Boolean = true,
    val data: List<Character> = emptyList(),
    val hasError: Boolean = false
)

class CharactersViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CharactersState())
    val uiState: StateFlow<CharactersState> = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        viewModelScope.launch {
            _uiState.value = CharactersState(isLoading = true)

            // Simular llamada a internet - 4 segundos
            delay(4000)

            // Generar número aleatorio 1-10
            val randomNumber = Random.nextInt(1, 11)

            if (randomNumber % 2 == 0) {
                // Número par - mostrar datos
                _uiState.value = CharactersState(
                    isLoading = false,
                    data = CharacterDb.getAllCharacters(),
                    hasError = false
                )
            } else {
                // Número impar - mostrar error
                _uiState.value = CharactersState(
                    isLoading = false,
                    data = emptyList(),
                    hasError = true
                )
            }
        }
    }
}