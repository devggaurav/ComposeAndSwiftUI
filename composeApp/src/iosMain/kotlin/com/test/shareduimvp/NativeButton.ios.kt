package com.test.shareduimvp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.UIKitViewController

@Composable
actual fun NativeButton(modifier: Modifier, onClick: () -> Unit) {
    val factory = LocalNativeViewControllerFactory.current
    UIKitViewController(
        modifier = modifier.height(50.dp).background(color = Color.Transparent),
        factory = {
            factory.createButtonView(
                label = "Native Button Ios",
                onClick = onClick
            )

        }
    )
}