package ua.edu.chnu.labo13

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import ua.edu.chnu.labo13.di.initKoin
import ua.edu.chnu.labo13.ui.root.AppScaffold

fun main() {
    // Desktop/JVM entry point: start Koin before the UI is created.
    initKoin()

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "labo13 Cross Platform",
        ) {
            AppScaffold()
        }
    }
}
