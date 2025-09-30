package id.arizona.ceritamo.components.widgets

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.MIconSize
import id.arizona.ceritamo.components.units.SSpace
import id.arizona.ceritamo.components.units.XLSpacer
import id.arizona.ceritamo.components.units.XSSpace

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun CScaffold(
    modifier: Modifier = Modifier,
    isConsumeInsets: Boolean = false,
    isScrollable: Boolean = false,
    content: @Composable ColumnScope.() -> Unit,
) {
    val modifierWithInset =
        if (isConsumeInsets) {
            Modifier
                .background(color = MaterialTheme.colorScheme.surface)
                .statusBarsPadding()
                .then(modifier)

        } else {
            Modifier
                .background(color = MaterialTheme.colorScheme.surface)
                .then(modifier)
        }

    Column(
        modifier = modifierWithInset,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        CompositionLocalProvider(
            LocalDensity provides Density(
                density = LocalDensity.current.density,
                fontScale = LocalDensity.current.fontScale.coerceIn(1F, 1.25F),
            )
        ) {
            if (isScrollable) {
                LazyColumn {
                    item {
                        content()
                        XLSpacer()
                    }
                }
            } else {
                content()
                XLSpacer()
            }
        }
    }
}


@Composable
fun CScaffoldScreen(
    modifier: Modifier = Modifier,
    @StringRes title: Int? = null,
    goback: () -> Unit = {},
    @DrawableRes goBackIcon: Int = CIcons.arrowBack,
    haveAction: Boolean = false,
    action: () -> Unit = {},
    @DrawableRes actionIcon: Int = CIcons.moreVert,
    isNeedKeyboard: Boolean = false,
    isScrollable: Boolean = false,
    content: @Composable () -> Unit
) {
    val scrollBehavior =
        pinnedScrollBehavior(
            state = rememberTopAppBarState(),
            canScroll = { false }
        )

    val safeDrawingContent =
        if (isNeedKeyboard) {
            Modifier
                .background(color = MaterialTheme.colorScheme.surface)
                .imePadding()
                .then(modifier)
        } else Modifier
            .background(color = MaterialTheme.colorScheme.surface)
            .then(modifier)

    Scaffold(
        modifier = safeDrawingContent,
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    actionIconContentColor = MaterialTheme.colorScheme.onSurface,
                    navigationIconContentColor = MaterialTheme.colorScheme.onSurface,
                ),
                title = {
                    if (title != null) {
                        Text(
                            text = stringResource(title),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                },
                navigationIcon = {
                    CIconButton(
                        icon = goBackIcon,
                        onClick = { goback() }
                    )
                },
                actions = {
                    if (haveAction) {
                        IconButton(
                            modifier = Modifier
                                .padding(horizontal = SSpace)
                                .bounceClick(),
                            onClick = { action() }
                        ) {
                            Icon(
                                modifier = Modifier
                                    .size(MIconSize)
                                    .background(
                                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                        shape = CircleShape
                                    )
                                    .clip(CircleShape)
                                    .padding(XSSpace),
                                painter = painterResource(actionIcon),
                                contentDescription = null
                            )
                        }
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },
        content = { contentPadding ->
            CompositionLocalProvider(
                LocalDensity provides Density(
                    density = LocalDensity.current.density,
                    fontScale = LocalDensity.current.fontScale.coerceIn(1F, 1.25F),
                )
            ) {
                if (isScrollable) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(contentPadding)
                            .padding(horizontal = LSpace),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        item {
                            content()
                            XLSpacer()
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(contentPadding)
                            .padding(horizontal = LSpace),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        content()
                        XLSpacer()
                    }
                }
            }
        }
    )
}
