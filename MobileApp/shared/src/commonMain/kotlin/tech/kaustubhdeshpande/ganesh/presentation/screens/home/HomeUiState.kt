package tech.kaustubhdeshpande.ganesh.presentation.screens.home

import io.github.vinceglb.filekit.PlatformFile
import tech.kaustubhdeshpande.ganesh.designsystem.components.addorchosefilecontainer.AddOrChooseFileContainerUiState
import tech.kaustubhdeshpande.ganesh.designsystem.components.addorchosefilecontainer.FileItemUiState
import tech.kaustubhdeshpande.ganesh.designsystem.components.addorchosefilecontainer.FileSelectionMode
import tech.kaustubhdeshpande.ganesh.designsystem.components.addorchosefilecontainer.FileUiType
import tech.kaustubhdeshpande.ganesh.domain.model.generation.GenerationOutput

/**
 * Demo Home screen state — a concrete, hand-written example form (a text prompt plus an
 * optional reference image). Replace these fields with whatever inputs your app needs;
 * this is intentionally plain Compose, not a generic form engine.
 */
data class HomeUiState(
    val prompt: String = "",
    val referenceImage: AddOrChooseFileContainerUiState = AddOrChooseFileContainerUiState(
        mode = FileSelectionMode.Single(FileUiType.IMAGE),
    ),
    val isMoreCreditsRequired: Boolean = false,
    val creditBalance: Int = 0,
    val isPremiumRequired: Boolean = false,
    val isAuthRequired: Boolean = false,
    val isGenerationInProgress: Boolean = false,
    val generatedResult: GenerationOutput? = null,
) {
    val isGenerationButtonEnabled: Boolean
        get() = isGenerationInProgress.not() && prompt.isNotBlank()
}

sealed interface HomeUiEvent {
    data object OnClickGenerate : HomeUiEvent
    data object OnClickToolbarCredits : HomeUiEvent

    data class OnPromptChanged(val value: String) : HomeUiEvent
    data class OnReferenceImageSelected(val file: PlatformFile?) : HomeUiEvent
    data class OnReferenceImageRemoved(val file: FileItemUiState) : HomeUiEvent
}
