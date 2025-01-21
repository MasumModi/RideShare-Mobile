package org.rideshare

import androidx.compose.ui.window.ComposeUIViewController
import org.rideshare.app.App
import org.rideshare.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}