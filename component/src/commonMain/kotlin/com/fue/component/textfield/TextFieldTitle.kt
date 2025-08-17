package com.fue.component.textfield

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.fue.component.provider.theme
import com.fue.component.spacer.HeightBox
import com.fue.component.spacer.WidthBox

@Composable
fun TextFieldTitle(
    title: String,
    titleStyle: TextStyle,
    isRequired: Boolean,
    color: Color = theme.bodyText,
    content: @Composable () -> Unit = {}
) {
    Column {
        Row {
            Text(
                text = title,
                style = titleStyle,
                color = color,
            )
            4.WidthBox()
            if(isRequired){
                Text(
                    text = "*",
                    style = titleStyle, /*TODO: Change this*/
                    color = theme.danger
                )
            }
        }
        4.HeightBox()
        content()
    }
}