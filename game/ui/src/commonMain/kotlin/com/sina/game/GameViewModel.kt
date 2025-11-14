package com.sina.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sina.game.domain.model.Game
import com.sina.game.domain.usecase.GetGameUsecCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart

class GameViewModel(
    private val gameUseCase: GetGameUsecCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(GameScreen.UiState())
    val uiState: StateFlow<GameScreen.UiState> = _uiState.asStateFlow()


    init {
        getGames()
    }


    fun getGames() = gameUseCase.invoke()
        .onStart { _uiState.value = GameScreen.UiState(isLoading = true) }
        .onEach { result ->
            result.onSuccess { games ->
                _uiState.value = GameScreen.UiState(data = games)
            }.onFailure { throwable ->
                _uiState.value = GameScreen.UiState(error = throwable.message ?: "")
            }
        }.launchIn(viewModelScope)
}

object GameScreen {
    data class UiState(
        val isLoading: Boolean = false,
        val error: String = "",
        val data: List<Game>? = null
    )
}