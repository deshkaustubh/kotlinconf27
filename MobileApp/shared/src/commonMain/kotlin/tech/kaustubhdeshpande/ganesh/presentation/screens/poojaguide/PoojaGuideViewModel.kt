package tech.kaustubhdeshpande.ganesh.presentation.screens.poojaguide

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PoojaGuideViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PoojaGuideUiState())
    val uiState: StateFlow<PoojaGuideUiState> = _uiState.asStateFlow()

    fun onUiEvent(event: PoojaGuideUiEvent) {
        when (event) {
            PoojaGuideUiEvent.NextStep -> {
                val state = _uiState.value
                _uiState.value = state.copy(currentStep = (state.currentStep + 1).coerceAtMost(state.steps.size))
            }

            PoojaGuideUiEvent.PreviousStep -> {
                val state = _uiState.value
                _uiState.value = state.copy(currentStep = (state.currentStep - 1).coerceAtLeast(0))
            }

            PoojaGuideUiEvent.Restart -> _uiState.value = PoojaGuideUiState()
        }
    }
}
