package tech.kaustubhdeshpande.ganesh.presentation.screens.poojaguide

import org.jetbrains.compose.resources.DrawableResource
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.UiRes
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.step1
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.step2
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.step3
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.step4
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.step5

data class PoojaStepUiState(
    val title: String,
    val instruction: String,
    val imageRes: DrawableResource
)

data class PoojaGuideUiState(
    val title: String = "Morning Ganpati Pooja",
    val currentStep: Int = 0,
    val steps: List<PoojaStepUiState> = listOf(
        PoojaStepUiState("Prepare", "Clean the pooja space and keep a diya, flowers, incense, and water ready.", UiRes.drawable.step1),
        PoojaStepUiState("Invoke Ganpati", "Light the diya and set a calm intention for the practice.", UiRes.drawable.step2),
        PoojaStepUiState("Offer flowers", "Offer red flowers or durva grass with gratitude.", UiRes.drawable.step3),
        PoojaStepUiState("Chant", "Recite Om Gan Ganapataye Namah at least 11 times.", UiRes.drawable.step4),
        PoojaStepUiState("Aarti", "Close with a short Ganpati Aarti and share the prasad.", UiRes.drawable.step5),
    ),
) {
    val isComplete: Boolean get() = currentStep >= steps.size
}

sealed interface PoojaGuideUiEvent {
    data object NextStep : PoojaGuideUiEvent
    data object PreviousStep : PoojaGuideUiEvent
    data object Restart : PoojaGuideUiEvent
}
