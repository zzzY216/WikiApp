package com.software.wikiapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.software.wikiapp.di.initKoin
import com.software.wikiapp.log.setupLogging

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "WikiApp",
    ) {
        initKoin()
        setupLogging()
        App()
    }
}