package com.example.clickcounter

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.update

data class ClickUiState(
    val count: Int = 0)class ClickViewModel: ViewModel()
{
    // Expose screen UI state
    private val _uiState = MutableStateFlow(ClickUiState())
    val uiState: StateFlow<ClickUiState> = _uiState.asStateFlow()

    fun click() {
        _uiState.update { currentState ->
            currentState.copy(
                count = currentState.count + 1,
            )
        }
    }
}
}