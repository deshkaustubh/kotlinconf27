package tech.kaustubhdeshpande.ganesh.presentation.screens.today

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodayViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TodayUiState())
    val uiState: StateFlow<TodayUiState> = _uiState.asStateFlow()

    fun onUiEvent(event: TodayUiEvent) {
        when (event) {
            TodayUiEvent.StartPooja,
            TodayUiEvent.OpenAarti,
            -> Unit
        }
    }
}
