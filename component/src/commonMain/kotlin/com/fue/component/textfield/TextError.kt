package com.fue.component.textfield

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import com.fue.component.provider.theme
import com.fue.component.spacer.HeightBox

@Composable
fun TextError(
    isError: Boolean,
    textError: String?
) {
    if (isError && textError != null) {
        4.HeightBox()
        Text(
            text = textError,
            style = TextStyle.Default /*TODO:Replace the styling*/,
            color = theme.danger
        )
    }
}