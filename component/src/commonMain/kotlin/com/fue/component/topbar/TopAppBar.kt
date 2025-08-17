@file:OptIn(ExperimentalMaterial3Api::class)

package com.fue.component.topbar

//import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEach
import com.fue.component.component.generated.resources.Res
import com.fue.component.component.generated.resources.icon_search_line_24
import com.fue.component.model.Menu
import com.fue.component.provider.isCompact
import com.fue.component.provider.theme
import com.fue.component.spacer.HeightBox
import com.fue.component.spacer.WidthBox
import com.fue.component.textfield.SearchTextField
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
fun SearchTopBar(
    onSearch: (String) -> Unit,
    onNavigateUp: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    containerColor: Color = theme.primary500,
    scrollBehavior: TopAppBarScrollBehavior? = null,
) {
    val topAppBarColors = TopAppBarColors(
        containerColor = containerColor,
        scrolledContainerColor = theme.primary500.copy(alpha = 0.2f),
        navigationIconContentColor = theme.white,
        titleContentColor = theme.white,
        actionIconContentColor = theme.white
    )
    val scrollBehavior = scrollBehavior ?: TopAppBarDefaults.pinnedScrollBehavior()

    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        searchQuery = ""
    }
    val navigateUp = {
        onNavigateUp?.invoke()
        searchQuery = ""
    }

    BackHandler {
        navigateUp()
    }

    TopAppBar(
        actions = {
            4.WidthBox()
            TopAppBarMenu(
                menu = Menu.NAVIGATE_UP,
                onClickMenu = { navigateUp() }
            )

            Box(
                modifier = Modifier.weight(1f)
            ) {
                TopBarSearchField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    onSearch = onSearch,
                    enabled = true,
                )
            }
        },
        navigationIcon = {},
        title = {},
        modifier = modifier,
        colors = topAppBarColors,
        scrollBehavior = scrollBehavior
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        enabled = enabled,
        readOnly = !enabled,
        textStyle = TextStyle(
            color = theme.bodyText
        ),
//        textStyle = , TODO: Add TextStyling on Theme or smtg
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Search,
            showKeyboardOnFocus = true,
        ),
        keyboardActions = KeyboardActions(
            onSearch = { onSearch(value) },
            onDone = { onSearch(value) }
        ),
        singleLine = true,
        maxLines = 120,
        interactionSource = interactionSource,
        cursorBrush = SolidColor(theme.lineStroke),
    ) { textFieldValue ->
        Row(
            modifier = modifier
                .padding(vertical = 8.dp, horizontal = 12.dp)
                .height(TextFieldDefaults.MinHeight)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f),
            ) {
                DecorationBox(
                    value = value,
                    innerTextField = {
                        textFieldValue()
                    },
                    enabled = enabled,
                    singleLine = true,
                    placeholder = {
                        Text(
                            text = "Search",
                            color = theme.bodyText
                        )
                    },
                    contentPadding = PaddingValues(
                        vertical = 8.dp,
                        horizontal = 8.dp
                    ),
                    container = {},
                    visualTransformation = VisualTransformation.None,
                    interactionSource = interactionSource
                )
                1.HeightBox()
                HorizontalDivider(
                    thickness = 1.dp,
                    color = theme.lineStroke
                )
            }
            4.WidthBox()
            Icon(
                painter = painterResource(Res.drawable.icon_search_line_24),
                tint = theme.lineStroke,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun TopAppBar2(
    listMenu: List<Menu>,
    onClickAction: (Menu) -> Unit,
    showSearch: Boolean,
    showNavigateUp: Boolean,
    onSearch: (String) -> Unit,
    onNavigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    containerColor: Color = theme.primary,
    scrollBehavior: TopAppBarScrollBehavior? = null,
    customSearchBar: @Composable (() -> Unit)? = null,
) {
    var searchQuery by remember { mutableStateOf("") }
    var showSearchBar by remember { mutableStateOf(false) }

    val listMenu = if (showSearch && isCompact) listMenu.take(4) + Menu.SEARCH else listMenu

    val searchBar = if (customSearchBar != null) {
        customSearchBar
    } else {
        {
            SearchTextField(
                value = searchQuery,
                height = 42.dp,
                onValueChange = { searchQuery = it },
                modifier = Modifier.padding(8.dp),
                onSearch = onSearch,
                enabled = true,
                showSearchButton = false,
                cornerRad = 12.dp,
            )
        }
    }


    if (showSearchBar) {
        SearchTopBar(
            onSearch = onSearch,
            onNavigateUp = { showSearchBar = false },
            containerColor = containerColor,
            scrollBehavior = scrollBehavior,
        )
    } else {
        BasicTopBar(
            listMenu = listMenu,
            title = title,
            onClickAction = { menu ->
                if (menu == Menu.SEARCH) {
                    showSearchBar = true
                } else {
                    onClickAction(menu)
                }
            },
            showNavigateUp = showNavigateUp,
            onNavigateUp = onNavigateUp,
            modifier = modifier,
            customContent = {
                if (!isCompact) {
                    searchBar()
                }
            },
            containerColor = containerColor,
            scrollBehavior = scrollBehavior
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BasicTopBar(
    listMenu: List<Menu>,
    title: String? = null,
    onClickAction: (Menu) -> Unit,
    showNavigateUp: Boolean = true,
    onNavigateUp: () -> Unit = {},
    modifier: Modifier = Modifier,
    customContent: @Composable () -> Unit = {},
    expandedHeight: Dp = TopAppBarDefaults.TopAppBarExpandedHeight,
    windowInsets: WindowInsets = TopAppBarDefaults.windowInsets,
    containerColor: Color = theme.primary,
    scrollBehavior: TopAppBarScrollBehavior? = null,
) {
    val topAppBarColors = TopAppBarColors(
        containerColor = containerColor,
        scrolledContainerColor = theme.primary500.copy(alpha = 0.2f),
        navigationIconContentColor = theme.white,
        titleContentColor = theme.white,
        actionIconContentColor = theme.white
    )

    TopAppBar(
        title = {},
        modifier = modifier,
        navigationIcon = {},
        actions = {
            TopBarContent(
                showNavigateUp = showNavigateUp,
                title = title,
                onNavigateUp = onNavigateUp,
                listMenu = listMenu,
                onClickMenu = onClickAction,
                customContent = customContent
            )
        },
        expandedHeight = expandedHeight,
        windowInsets = windowInsets,
        colors = topAppBarColors,
        scrollBehavior = scrollBehavior
    )

}

@Composable
private fun TopBarContent(
    showNavigateUp: Boolean,
    title: String?,
    onNavigateUp: () -> Unit,
    listMenu: List<Menu>,
    onClickMenu: (Menu) -> Unit,
    customContent: @Composable () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (showNavigateUp) {
            TopAppBarMenu(
                menu = Menu.NAVIGATE_UP,
                onClickMenu = { onNavigateUp() }
            )
        }
        if (!title.isNullOrBlank()) {
            Text(
                text = title,
                style = theme.titleStyle,
                color = theme.white,
//                modifier = Modifier.weight(1f)
            )
        }
        Box(
            modifier = Modifier.weight(1f)
        ) {
            customContent()
        }
        listMenu.take(5).fastForEach { menu ->
            TopAppBarMenu(
                menu = menu,
                onClickMenu = onClickMenu
            )
        }
    }
}

@Composable
private fun TopAppBarMenu(
    menu: Menu,
    onClickMenu: (Menu) -> Unit
) {
    Box(
        modifier = Modifier
            .clickable {
                onClickMenu(menu)
            }
            .padding(4.dp)
    ) {
        Icon(
            painter = painterResource(menu.icon),
            tint = theme.white,
            contentDescription = null,
            modifier = Modifier.size(28.dp)
        )
    }
}

