package com.test.shareduimvp

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import platform.UIKit.UIAlertAction
import platform.UIKit.UIAlertActionStyleDefault
import platform.UIKit.UIAlertController
import platform.UIKit.UIAlertControllerStyleAlert
import platform.UIKit.UIApplication

@Composable
fun UIKitAlertDialog(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit
) {
    UIKitView(
        factory = {

            val rootViewController = UIApplication.sharedApplication.keyWindow?.rootViewController

            val alert = UIAlertController.alertControllerWithTitle(
                title = "UI Kit Alert Dialog",
                message = "I am native alert dialog for IOS",
                preferredStyle = UIAlertControllerStyleAlert
            )

            val action = UIAlertAction.actionWithTitle(
                "Ok", UIAlertActionStyleDefault,
                handler = {
                    alert.dismissViewControllerAnimated(flag = true, completion = null)
                    onDismiss()
                })

            val cancelAction = UIAlertAction.actionWithTitle(
                "Cancel", UIAlertActionStyleDefault,
                handler = {
                    alert.dismissViewControllerAnimated(flag = true, completion = null)
                    onDismiss()
                })

            alert.addAction(action)
            alert.addAction(cancelAction)

            rootViewController?.presentViewController(alert, animated = true, completion = null)
            alert.view
        },
        update = {},
        modifier = modifier
    )
}