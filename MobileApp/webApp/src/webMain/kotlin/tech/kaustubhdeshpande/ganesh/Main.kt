package tech.kaustubhdeshpande.ganesh

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import tech.kaustubhdeshpande.ganesh.root.App
import tech.kaustubhdeshpande.ganesh.root.AppInitializer

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    AppInitializer.initialize {}
    ComposeViewport {
        App()
    }
}
