package tech.kaustubhdeshpande.ganesh

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import tech.kaustubhdeshpande.ganesh.designsystem.theme.AppTheme
import tech.kaustubhdeshpande.ganesh.presentation.screens.poojaguide.PoojaGuideScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.poojaguide.PoojaGuideUiEvent
import tech.kaustubhdeshpande.ganesh.presentation.screens.poojaguide.PoojaGuideUiState
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class GanpatiMvpUiTest {
    @Test
    fun `pooja guide advances when next step is clicked`() = runComposeUiTest {
        val events = mutableListOf<PoojaGuideUiEvent>()

        setContent {
            AppTheme {
                PoojaGuideScreen(
                    uiState = PoojaGuideUiState(),
                    onUiEvent = { events += it },
                )
            }
        }

        onNodeWithText("Next step").performClick()
        assertTrue(events.any { it is PoojaGuideUiEvent.NextStep })
    }
}
