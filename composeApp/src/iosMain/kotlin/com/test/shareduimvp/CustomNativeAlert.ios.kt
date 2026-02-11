package com.test.shareduimvp

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun showCustomAlert(modifier: Modifier, onDismiss: () -> Unit) {

    UIKitAlertDialog(modifier, onDismiss)

}