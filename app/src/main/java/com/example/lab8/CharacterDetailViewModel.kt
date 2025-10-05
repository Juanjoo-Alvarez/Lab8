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

data class CharacterDetailState(
    val isLoading: Boolean = true,
    val data: Character? = null,
    val hasError: Boolean = false
)

class CharacterDetailViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val _uiState = MutableStateFlow(CharacterDetailState())
    val uiState: StateFlow<CharacterDetailState> = _uiState.asStateFlow()

    private val characterId: Int = savedStateHandle.get<String>("characterId")?.toIntOrNull() ?: 1

    init {
        loadCharacter()
    }

    fun loadCharacter() {
        viewModelScope.launch {
            _uiState.value = CharacterDetailState(isLoading = true)

            // Simular llamada a internet - 2 segundos
            delay(2000)

            // Generar número aleatorio 1-10
            val randomNumber = Random.nextInt(1, 11)

            if (randomNumber % 2 == 0) {
                // Número par - mostrar datos
                _uiState.value = CharacterDetailState(
                    isLoading = false,
                    data = CharacterDb.getCharacterById(characterId),
                    hasError = false
                )
            } else {
                // Número impar - mostrar error
                _uiState.value = CharacterDetailState(
                    isLoading = false,
                    data = null,
                    hasError = true
                )
            }
        }
    }
}