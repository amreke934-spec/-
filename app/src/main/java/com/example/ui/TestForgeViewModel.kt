package com.example.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TestForgeUiState(
  val counter: Int = 0,
  val lastConfirmedValue: Int? = null,
)

class TestForgeViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(TestForgeUiState())
  val uiState: StateFlow<TestForgeUiState> = _uiState.asStateFlow()

  fun incrementCounter() {
    _uiState.update { state -> state.copy(counter = state.counter + 1) }
  }

  fun resetCounter() {
    _uiState.update { state -> state.copy(counter = 0) }
  }

  fun markConfirmed() {
    _uiState.update { state -> state.copy(lastConfirmedValue = state.counter) }
  }
}
