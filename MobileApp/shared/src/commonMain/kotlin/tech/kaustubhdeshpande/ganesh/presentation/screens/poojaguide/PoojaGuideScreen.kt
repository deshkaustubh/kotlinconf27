package tech.kaustubhdeshpande.ganesh.presentation.screens.poojaguide

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.painterResource
import tech.kaustubhdeshpande.ganesh.designsystem.components.AppButton
import tech.kaustubhdeshpande.ganesh.designsystem.components.AppCardContainer
import tech.kaustubhdeshpande.ganesh.designsystem.components.ScreenWithToolbar
import tech.kaustubhdeshpande.ganesh.designsystem.theme.AppTheme

@Composable
fun PoojaGuideScreen(
    modifier: Modifier = Modifier,
    viewModel: PoojaGuideViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PoojaGuideScreen(
        modifier = modifier.fillMaxSize(),
        uiState = uiState,
        onUiEvent = viewModel::onUiEvent,
    )
}

@Composable
fun PoojaGuideScreen(
    modifier: Modifier = Modifier,
    uiState: PoojaGuideUiState,
    onUiEvent: (PoojaGuideUiEvent) -> Unit,
) {
    ScreenWithToolbar(
        modifier = modifier,
        isScrollableContent = true,
        title = "Pooja",
        includeBottomInsets = false,
    ) {
        if (uiState.isComplete) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sectionSpacing),
            ) {
                Text("Pooja complete", style = AppTheme.typography.h3, color = AppTheme.colors.primary)
                Text("May your practice bring peace and clarity.", style = AppTheme.typography.bodyLarge)
                AppButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Practice again",
                    onClick = { onUiEvent(PoojaGuideUiEvent.Restart) },
                )
            }
        } else {
            val step = uiState.steps[uiState.currentStep]
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sectionSpacing),
            ) {
                Image(
                    painter = painterResource(uiState.steps[uiState.currentStep].imageRes),
                    contentDescription = step.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
                Text(
                    "Step ${uiState.currentStep + 1} of ${uiState.steps.size}",
                    style = AppTheme.typography.bodySmall,
                    color = AppTheme.colors.primary,
                )
                AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                    Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                        Text(step.title, style = AppTheme.typography.h5)
                        Text(step.instruction, style = AppTheme.typography.bodyLarge)
                    }
                }
                AppButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = if (uiState.currentStep == uiState.steps.lastIndex) "Complete pooja" else "Next step",
                    onClick = { onUiEvent(PoojaGuideUiEvent.NextStep) },
                )
                if (uiState.currentStep > 0) {
                    AppButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Previous",
                        style = tech.kaustubhdeshpande.ganesh.designsystem.components.ButtonStyle.ALTERNATIVE,
                        onClick = { onUiEvent(PoojaGuideUiEvent.PreviousStep) },
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun PoojaGuideScreenPreview() {
    AppTheme {
        PoojaGuideScreen(uiState = PoojaGuideUiState(), onUiEvent = {})
    }
}
