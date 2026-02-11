package com.test.shareduimvp

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.window.ComposeUIViewController

val LocalNativeViewControllerFactory = compositionLocalOf<NativeViewFactory> {
    error("No factory provided")
}

fun MainViewController(
    nativeViewFactory: NativeViewFactory
) = ComposeUIViewController {
    CompositionLocalProvider(LocalNativeViewControllerFactory provides nativeViewFactory) {
        App()
    }
}