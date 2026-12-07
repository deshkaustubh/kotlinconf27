package tech.kaustubhdeshpande.ganesh.presentation.screens.aartilibrary

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AartiLibraryViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(AartiLibraryUiState())
    val uiState: StateFlow<AartiLibraryUiState> = _uiState.asStateFlow()

    fun onUiEvent(event: AartiLibraryUiEvent) {
        when (event) {
            is AartiLibraryUiEvent.Search -> {
                _uiState.value = _uiState.value.copy(query = event.query)
            }

            is AartiLibraryUiEvent.ToggleFavorite -> {
                val state = _uiState.value
                _uiState.value = state.copy(
                    items = state.items.map {
                        if (it.id == event.id) it.copy(isFavorite = !it.isFavorite) else it
                    },
                )
            }
        }
    }
}
