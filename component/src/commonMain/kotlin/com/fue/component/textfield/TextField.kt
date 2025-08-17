@file:OptIn(ExperimentalMaterial3Api::class)

package com.fue.component.textfield

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fue.component.component.generated.resources.Res
import com.fue.component.component.generated.resources.icon_menu_line_24
import com.fue.component.component.generated.resources.icon_person_line_24
import com.fue.component.component.generated.resources.icon_search_line_24
import com.fue.component.provider.theme
import com.fue.component.spacer.HeightBox
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun DummyBasicTextField(modifier: Modifier = Modifier) {
    /*TODO: Don't forget to remove this*/

    var s by remember { mutableStateOf("") }
    val interactionSource = remember { MutableInteractionSource() }

    12.HeightBox()

    BasicTextField(
        value = s,
        onValueChange = { s = it },
        enabled = true,
        readOnly = false,
        textStyle = TextStyle.Default,
        isError = s == "Error",
        isSingleLine = true,
        maxLines = 120,
        minLines = 1,
        height = 50.dp,
        maxChar = 10,
        keyboardOption = KeyboardOptions.Default,
        keyboardActions = KeyboardActions.Default,
        onFocusChange = { isFocus ->
            s = if (isFocus) {
                "is Focus"
            } else {
                "Not Focus"
            }
        },
        interactionSource = interactionSource,
        trailingContent = {
            Icon(
                painter = painterResource(Res.drawable.icon_menu_line_24),
                tint = theme.lineStroke,
                contentDescription = null
            )
        },
        borderStroke = BorderStroke(
            width = 2.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    theme.primary,
                    theme.danger
                ),
                tileMode = TileMode.Repeated
            )
        ),
        leadingContent = {},
        modifier = Modifier.padding(horizontal = 12.dp),
        placeholder = "Placeholder"
    )

    8.HeightBox()

    var s2 by remember { mutableStateOf("") }

    TextField(
        value = s2,
        onValueChange = { s2 = it },
        placeholder = "Enter your loved one",
        title = "Name",
        enabled = true,
        isRequired = true,
        isError = s2.lowercase() == "nigga",
        errorMsg = "You're a fucking nigger",
        customShape = RoundedCornerShape(28.dp),
        trailingIcon = Res.drawable.icon_menu_line_24,
        leadingIcon = Res.drawable.icon_person_line_24
    )

    8.HeightBox()
    var search by remember { mutableStateOf("") }
    SearchTextField(
        value = search,
        enabled = true,
        onValueChange = {search = it},
        onSearch = { search = search+" searched"},
        customBorderStroke = BorderStroke(
            width = 2.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    theme.primary,
                    theme.danger
                ),
                tileMode = TileMode.Repeated
            )
        ),
        showSearchButton = true,
//        cornerRad =
    )
}

@Composable
fun SearchTextField(
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: (String) -> Unit,
    modifier: Modifier=Modifier,
    placeholder: String? = null,
    enabled: Boolean = true,
    customBorderStroke: BorderStroke? = null,
    showSearchButton: Boolean = false,
    height: Dp = TextFieldDefaults.MinHeight,
    cornerRad: Dp = 8.dp,
    background: Color = theme.textFieldBackground
) {
    val keyboardOption = KeyboardOptions.Default.copy(
        imeAction = ImeAction.Search,
        showKeyboardOnFocus = true,
    )

    val keyboardActions = KeyboardActions(
        onSearch = { onSearch(value) }
    )

    var borderStroke = customBorderStroke ?: BorderStroke(
        width = 1.dp,
        brush = SolidColor(theme.lineStroke)
    )

    if(!enabled){
        borderStroke = borderStroke.copy(
            brush = SolidColor(theme.lineStrokeDisabled)
        )
    }

    val placeholder = placeholder ?: "Search"

    val shape = RoundedCornerShape(cornerRad)

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        enabled = enabled,
        readOnly = false,
        textStyle = TextStyle.Default,
        isError = false,
        isSingleLine = true,
        maxLines = 120,
        minLines = 1,
        modifier = modifier,
        height = height,
        placeholder = placeholder,
        keyboardOption = keyboardOption,
        keyboardActions = keyboardActions,
        onFocusChange = {},
        interactionSource = remember { MutableInteractionSource() },
        leadingContent = {
            if (!showSearchButton) {
                Box(
                    modifier = Modifier
                        .padding(start = 16.dp)
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.icon_search_line_24),
                        tint = theme.textFieldContent,
                        contentDescription = null,
                    )
                }
            }
        },
        trailingContent = {
            if (showSearchButton) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .clickable(enabled) { onSearch(value) }
                        .fillMaxHeight()
                        .clip(
                            shape = RoundedCornerShape(
                                topEnd = cornerRad,
                                bottomEnd = cornerRad
                            ),
                        )
                        .border(border = borderStroke)
                        .background(brush = borderStroke.brush)
                        .padding(start = 16.dp, end = 16.dp)
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.icon_search_line_24),
                        tint = theme.textFieldBackground,
                        contentDescription = null
                    )
                }
            }
        },
        maxChar = Int.MAX_VALUE,
        borderStroke = borderStroke,
        customShape = shape,
        background = background
    )
}


@Composable
fun TextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    title: String,
    textStyle: TextStyle = TextStyle.Default,
    titleStyle: TextStyle = TextStyle.Default,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    isRequired: Boolean = false,
    isSingleLine: Boolean = true,
    height: Dp = TextFieldDefaults.MinHeight,
    maxChar: Int = Int.MAX_VALUE,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    isError: Boolean = false,
    errorMsg: String? = null,
    onFocusChange: (Boolean) -> Unit = {},
    onDone: () -> Unit = {},
    onSearch: () -> Unit = {},
    customShape: Shape? = null,
    trailingIcon: DrawableResource? = null,
    leadingIcon: DrawableResource? = null,
    borderStroke: BorderStroke? = null,
    keyboardOption: KeyboardOptions = KeyboardOptions.Default,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val keyboardActions = KeyboardActions(
        onDone = { onDone() },
        onSearch = { onSearch() }
    )

    val iconColor = when {
        isError -> theme.danger
        !enabled -> theme.lineStroke
        else -> theme.textFieldContent
    }

    TextFieldTitle(
        title = title,
        titleStyle = titleStyle,
        isRequired = isRequired,
    ) {
        Column {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                enabled = enabled,
                readOnly = readOnly,
                textStyle = textStyle,
                isError = isError,
                isSingleLine = isSingleLine,
                maxLines = maxLines,
                minLines = minLines,
                placeholder = placeholder,
                keyboardOption = keyboardOption,
                keyboardActions = keyboardActions,
                onFocusChange = onFocusChange,
                height = height,
                maxChar = maxChar,
                borderStroke = borderStroke,
                interactionSource = interactionSource,
                leadingContent = {
                    leadingIcon?.let {
                        Box(
                            modifier = Modifier
                                .padding(start = 16.dp)
                        ) {
                            Icon(
                                painter = painterResource(it),
                                tint = iconColor,
                                contentDescription = null,
                            )

                        }
                    }
                },
                trailingContent = {
                    trailingIcon?.let {
                        Box(
                            modifier = Modifier
                                .padding(end = 16.dp)
                        ) {
                            Icon(
                                painter = painterResource(it),
                                tint = iconColor,
                                contentDescription = null,
                            )

                        }
                    }
                },
                modifier = modifier,
                contentPadding = TextFieldDefaults.contentPaddingWithoutLabel(),
                customShape = customShape
            )
            TextError(
                isError = isError,
                textError = errorMsg
            )
        }
    }
}

@Composable
internal fun BasicTextField(
    value: String,
    onValueChange: (String) -> Unit,
    enabled: Boolean,
    readOnly: Boolean,
    textStyle: TextStyle,
    isError: Boolean,
    isSingleLine: Boolean,
    maxLines: Int,
    minLines: Int,
    placeholder: String,
    keyboardOption: KeyboardOptions,
    keyboardActions: KeyboardActions,
    onFocusChange: (Boolean) -> Unit,
    height: Dp,
    interactionSource: MutableInteractionSource,
    leadingContent: @Composable RowScope.() -> Unit,
    trailingContent: @Composable RowScope.() -> Unit,
    background:Color =theme.textFieldBackground,
    modifier: Modifier = Modifier,
    maxChar: Int = Int.MAX_VALUE,
    borderStroke: BorderStroke? = null,
    contentPadding: PaddingValues = TextFieldDefaults.contentPaddingWithLabel(),
    customShape: Shape? = null
) {
    val focusRequester = remember { FocusRequester() }

    val lineColor: Color
    val textColor: Color
    val backgroundColor: Color

    when {
        isError -> {
            backgroundColor = background
            lineColor = theme.danger
            textColor = theme.danger
        }

        !enabled -> {
            backgroundColor = theme.textFieldBackgroundDisabled
            textColor = theme.lineStroke
            lineColor = theme.lineStrokeDisabled
        }

        else -> {
            backgroundColor = background
            textColor = theme.textFieldContent
            lineColor = theme.lineStroke
        }
    }

    val borderStroke = borderStroke ?: BorderStroke(
        width = 1.dp,
        brush = SolidColor(
            value = lineColor
        )
    )

    val shape = customShape ?: RoundedCornerShape(8.dp)

    BasicTextField(
        value = value,
        onValueChange = { newValue ->
            if (newValue.length <= maxChar) {
                onValueChange(newValue)
            }
        },
        modifier = modifier
            .onFocusChanged { state -> onFocusChange(state.isFocused) },
//            .focusRequester(focusRequester),
        enabled = enabled,
        readOnly = readOnly,
        textStyle = textStyle.copy(color = textColor),
        keyboardOptions = keyboardOption,
        keyboardActions = keyboardActions,
        singleLine = isSingleLine,
        maxLines = maxLines,
        minLines = minLines,
        interactionSource = interactionSource,
    ) { content ->
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(shape)
                .background(color = backgroundColor)
                .border(
                    shape = shape,
                    border = borderStroke
                )
                .height(height)
                .fillMaxWidth()
        ) {
            leadingContent()
            Box(
                modifier = Modifier.weight(1f)
            ) {
                DecorationBox(
                    value = value,
                    innerTextField = content,
                    placeholder = {
                        Text(
                            text = placeholder,
                            style = textStyle,
                            color = theme.placeholderText
                        )
                    },
                    enabled = enabled,
                    contentPadding = contentPadding,
                    singleLine = isSingleLine,
                    interactionSource = interactionSource,
                    visualTransformation = VisualTransformation.None,
                    container = {}
                )
            }
            trailingContent()
        }
    }
}