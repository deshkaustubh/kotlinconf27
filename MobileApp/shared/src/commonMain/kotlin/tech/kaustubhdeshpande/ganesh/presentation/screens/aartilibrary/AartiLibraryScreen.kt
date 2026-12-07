package tech.kaustubhdeshpande.ganesh.presentation.screens.aartilibrary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.painterResource
import tech.kaustubhdeshpande.ganesh.designsystem.components.AppCardContainer
import tech.kaustubhdeshpande.ganesh.designsystem.components.ScreenWithToolbar
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.UiRes
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.ic_pooja
import tech.kaustubhdeshpande.ganesh.designsystem.theme.AppTheme

@Composable
fun AartiLibraryScreen(
    modifier: Modifier = Modifier,
    viewModel: AartiLibraryViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AartiLibraryScreen(
        modifier = modifier.fillMaxSize(),
        uiState = uiState,
        onUiEvent = viewModel::onUiEvent,
    )
}

@Composable
fun AartiLibraryScreen(
    modifier: Modifier = Modifier,
    uiState: AartiLibraryUiState,
    onUiEvent: (AartiLibraryUiEvent) -> Unit,
) {
    ScreenWithToolbar(
        modifier = modifier,
        isScrollableContent = false,
        title = "Aartis",
        includeBottomInsets = false,
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sectionSpacing),
        ) {
            OutlinedTextField(
                value = uiState.query,
                onValueChange = { onUiEvent(AartiLibraryUiEvent.Search(it)) },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Search prayers")
                },
                leadingIcon = {
                    Icon(
                        painter = painterResource(UiRes.drawable.ic_pooja),
                        contentDescription = null,
                        tint = AppTheme.colors.primary,
                    )
                },
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppTheme.colors.primary,
                    unfocusedBorderColor = AppTheme.colors.outline,
                    focusedContainerColor = AppTheme.colors.primary.copy(alpha = 0.05f),
                    focusedLabelColor = AppTheme.colors.primary,
                    focusedLeadingIconColor = AppTheme.colors.primary,
                    unfocusedLeadingIconColor = AppTheme.colors.primary,
                    cursorColor = AppTheme.colors.primary,
                )
            )

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.verticalListItemSpacingSmall),
            ) {
                items(uiState.filteredItems, key = { it.id }) { item ->
                    AppCardContainer(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { onUiEvent(AartiLibraryUiEvent.ToggleFavorite(item.id)) },
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                            Text(
                                item.title,
                                style = AppTheme.typography.h6,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center
                            )
                            Text(
                                item.category,
                                style = AppTheme.typography.bodySmall,
                                color = AppTheme.colors.primary,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                item.text,
                                style = AppTheme.typography.bodyLarge,
                                textAlign = TextAlign.Center,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun AartiLibraryScreenPreview() {
    AppTheme {
        AartiLibraryScreen(uiState = AartiLibraryUiState(), onUiEvent = {})
    }
}
