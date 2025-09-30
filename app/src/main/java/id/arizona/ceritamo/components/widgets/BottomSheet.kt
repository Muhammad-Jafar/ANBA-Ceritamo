package id.arizona.ceritamo.components.widgets

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.LSpacer
import id.arizona.ceritamo.components.units.SSpacer
import id.arizona.ceritamo.components.units.XXLSpacer
import kotlinx.coroutines.launch

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun CBottomSheetDialog(
    @StringRes title: Int,
    @StringRes desc: Int? = null,
    @StringRes positiveButtonLabel: Int,
    isSingleButton: Boolean? = true,
    isHaveNegativeButton: Boolean? = false,
    bottomSheetState: SheetState,
    onDissmiss: () -> Unit,
    action: () -> Unit = {}
) {
    val scope = rememberCoroutineScope()

    ModalBottomSheet(
        onDismissRequest = { onDissmiss() },
        sheetState = bottomSheetState,
        dragHandle = { BottomSheetDefaults.DragHandle() }
    ) {
        CompositionLocalProvider(
            value = LocalDensity provides
                    Density(
                        density = LocalDensity.current.density,
                        fontScale = LocalDensity.current.fontScale.coerceIn(1F, 1.11F),
                    )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = LSpace),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(id = title),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold
                )
                SSpacer()

                if (desc != null)
                    Text(
                        modifier = Modifier.fillMaxWidth(),
                        text = stringResource(id = desc),
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                    )

                XXLSpacer()
                when (isSingleButton) {
                    true -> {
                        when (isHaveNegativeButton) {
                            true -> CFilledButton(
                                title = positiveButtonLabel,
                                isErroButton = true,
                                onClick = {
                                    scope.launch { bottomSheetState.hide() }
                                    onDissmiss()
                                    action.invoke()
                                }
                            )

                            else -> CFilledButton(
                                title = positiveButtonLabel,
                                onClick = {
                                    onDissmiss()
                                    scope.launch { bottomSheetState.hide() }
                                    action.invoke()
                                }
                            )
                        }
                    }

                    else -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(LSpace),
                        ) {
                            COutlineButton(
                                modifier = Modifier.weight(1F),
                                title = R.string.dialog_button_cancel,
                                onClick = {
                                    scope.launch { bottomSheetState.hide() }
                                    onDissmiss()
                                }
                            )
                            when (isHaveNegativeButton) {
                                true -> CFilledButton(
                                    modifier = Modifier.weight(1F)
                                        .testTag("logoutButton"),
                                    title = positiveButtonLabel,
                                    isErroButton = true,
                                    onClick = {
                                        scope.launch { bottomSheetState.hide() }
                                        onDissmiss()
                                        action.invoke()
                                    }
                                )

                                else -> CFilledButton(
                                    modifier = Modifier.weight(1F),
                                    title = positiveButtonLabel,
                                    onClick = {
                                        scope.launch { bottomSheetState.hide() }
                                        onDissmiss()
                                        action.invoke()
                                    }
                                )
                            }
                        }
                    }
                }
                LSpacer()
            }
        }
    }
}

@Composable
fun CBaseBottomSheetDialog(
    bottomSheetState: SheetState,
    onDissmiss: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = { onDissmiss() },
        sheetState = bottomSheetState,
        dragHandle = { BottomSheetDefaults.DragHandle() }
    ) {
        CompositionLocalProvider(
            value = LocalDensity provides
                    Density(
                        density = LocalDensity.current.density,
                        fontScale = LocalDensity.current.fontScale.coerceIn(1F, 1.11F),
                    )
        ) {
            content()
        }
    }
}
