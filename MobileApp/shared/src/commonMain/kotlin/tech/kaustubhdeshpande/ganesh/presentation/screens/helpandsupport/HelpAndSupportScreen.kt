package tech.kaustubhdeshpande.ganesh.presentation.screens.helpandsupport

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import tech.kaustubhdeshpande.ganesh.designsystem.components.ScreenWithToolbar
import tech.kaustubhdeshpande.ganesh.designsystem.components.SettingItemListContainer
import tech.kaustubhdeshpande.ganesh.designsystem.components.SettingsItemUiState
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.UiRes
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.ic_back
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.privacy_policy
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.terms_conditions
import tech.kaustubhdeshpande.ganesh.designsystem.theme.AppTheme
import tech.kaustubhdeshpande.ganesh.generated.resources.Res
import tech.kaustubhdeshpande.ganesh.generated.resources.help_and_support
import tech.kaustubhdeshpande.ganesh.generated.resources.item_contact_support
import tech.kaustubhdeshpande.ganesh.root.AppConfiguration
import tech.kaustubhdeshpande.ganesh.util.AppUtil

@Composable
fun HelpAndSupportScreen(
    modifier: Modifier = Modifier,
    onNavigateBack: () -> Unit,
) {
    val itemList = listOf(
        SettingsItemUiState(textRes = Res.string.item_contact_support),
        SettingsItemUiState(textRes = UiRes.string.privacy_policy),
        SettingsItemUiState(textRes = UiRes.string.terms_conditions),
    )
    val localUriHandler = LocalUriHandler.current
    val appUtil = koinInject<AppUtil>()
    ScreenWithToolbar(
        modifier = modifier.fillMaxSize().background(AppTheme.colors.background),
        title = stringResource(Res.string.help_and_support),
        includeBottomInsets = true,
        isScrollableContent = true,
        onNavigationIconClick = onNavigateBack,
        navigationIcon = UiRes.drawable.ic_back,
    ) {
        SettingItemListContainer(
            itemList = itemList,
            itemTextStyle = AppTheme.typography.h5.copy(fontWeight = FontWeight.SemiBold),
            onClick = {
                when (it.textRes) {
                    Res.string.item_contact_support -> {
                        appUtil.openFeedbackMail()
                    }

                    UiRes.string.privacy_policy -> {
                        localUriHandler.openUri(AppConfiguration.URL_PRIVACY_POLICY)
                    }

                    UiRes.string.terms_conditions -> {
                        localUriHandler.openUri(AppConfiguration.URL_TERMS_CONDITIONS)
                    }
                }
            },
        )
    }
}

@Preview
@Composable
private fun HelpAndSupportScreenPreview() {
    AppTheme {
        HelpAndSupportScreen(onNavigateBack = {})
    }
}
