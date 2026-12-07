package tech.kaustubhdeshpande.ganesh.presentation.screens.onboarding

import org.jetbrains.compose.resources.StringResource
import tech.kaustubhdeshpande.ganesh.generated.resources.Res
import tech.kaustubhdeshpande.ganesh.generated.resources.desc_onboarding_page_1
import tech.kaustubhdeshpande.ganesh.generated.resources.desc_onboarding_page_2
import tech.kaustubhdeshpande.ganesh.generated.resources.desc_onboarding_page_3
import tech.kaustubhdeshpande.ganesh.generated.resources.title_onboarding_page_1
import tech.kaustubhdeshpande.ganesh.generated.resources.title_onboarding_page_2
import tech.kaustubhdeshpande.ganesh.generated.resources.title_onboarding_page_3

data class OnBoardingScreenData(
    val title: StringResource,
    val description: StringResource,
)

data class OnBoardingUiState(

    val pages: List<OnBoardingScreenData> = listOf(
        OnBoardingScreenData(
            title = Res.string.title_onboarding_page_1,
            description = Res.string.desc_onboarding_page_1,
        ),
        OnBoardingScreenData(
            title = Res.string.title_onboarding_page_2,
            description = Res.string.desc_onboarding_page_2,
        ),
        OnBoardingScreenData(
            title = Res.string.title_onboarding_page_3,
            description = Res.string.desc_onboarding_page_3,
        ),
    ),
    val isOnBoardingFinished: Boolean = false,
    // isNewUser distinguishes a fresh completion from an already-onboarded user
    val isNewUser: Boolean = false,
    val isLoading: Boolean = true,
)

sealed interface OnBoardingUiEvent {
    data object OnClickStart : OnBoardingUiEvent
}
