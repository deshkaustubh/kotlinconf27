package tech.kaustubhdeshpande.ganesh.presentation.screens.today

data class TodayUiState(
    val greeting: String = "Good morning",
    val poojaProgress: Int = 1,
    val poojaTotal: Int = 5,
    val isPoojaComplete: Boolean = false,
)

sealed interface TodayUiEvent {
    data object StartPooja : TodayUiEvent
    data object OpenAarti : TodayUiEvent
}
