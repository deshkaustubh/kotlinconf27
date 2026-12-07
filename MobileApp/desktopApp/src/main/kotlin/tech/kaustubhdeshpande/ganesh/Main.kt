package tech.kaustubhdeshpande.ganesh

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import tech.kaustubhdeshpande.ganesh.root.App
import tech.kaustubhdeshpande.ganesh.root.AppInitializer

fun main() {
    System.setProperty("java.util.logging.SimpleFormatter.format", $$"%5$s%6$s%n")

    application {
        AppInitializer.initialize {}
        Window(
            onCloseRequest = ::exitApplication,
            title = "Ganesh",
        ) {
            App()
        }
    }
}
