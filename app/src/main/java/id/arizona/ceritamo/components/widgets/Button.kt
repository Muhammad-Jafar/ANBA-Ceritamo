package id.arizona.ceritamo.components.widgets

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.ButtonDefaultSize
import id.arizona.ceritamo.components.units.SSpace
import id.arizona.ceritamo.components.units.SSpacer
import id.arizona.ceritamo.components.units.XlSpace

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun CLoadingButton(
    modifier: Modifier = Modifier,
    @StringRes title: Int,
    animateLoading: Boolean = false,
    isEnable: Boolean = false,
    onClick: () -> Unit = {}
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    Button(
        modifier = Modifier
            .bounceClick()
            .fillMaxWidth()
            .padding(top = SSpace)
            .height(ButtonDefaultSize)
            .then(modifier),
        onClick = {
            keyboardController?.hide()
            onClick.invoke()
        },
        enabled = isEnable
    ) {
        when (animateLoading) {
            true ->
                CircularProgressIndicator(
                    modifier = Modifier.size(XlSpace),
                    color = MaterialTheme.colorScheme.onPrimary
                )

            else ->
                Text(
                    text = stringResource(id = title),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )
        }
    }
}

@Composable
fun CFilledButton(
    modifier: Modifier = Modifier,
    @StringRes title: Int,
    @DrawableRes icon: Int? = null,
    isErroButton: Boolean = false,
    isEnable: Boolean = true,
    onClick: () -> Unit = {}
) {
    Button(
        modifier = Modifier
            .bounceClick()
            .fillMaxWidth()
            .height(ButtonDefaultSize)
            .then(modifier),
        onClick = { onClick.invoke() },
        colors = when (isErroButton) {
            true ->
                ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError
                )

            else -> ButtonDefaults.buttonColors()
        },
        enabled = isEnable
    ) {
        when (icon) {
            null ->
                Text(
                    text = stringResource(id = title),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )

            else -> {
                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = null
                )
                SSpacer()
                Text(
                    text = stringResource(id = title),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun COutlineButton(
    modifier: Modifier = Modifier,
    @StringRes title: Int,
    onClick: () -> Unit = {}
) {
    OutlinedButton(
        modifier = Modifier
            .bounceClick()
            .fillMaxWidth()
            .height(ButtonDefaultSize)
            .then(modifier),
        onClick = { onClick.invoke() }
    ) {
        Text(
            text = stringResource(id = title),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun CIconButton(
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int = CIcons.close,
    onClick: () -> Unit = {}
) {
    IconButton(
        modifier = Modifier.then(modifier),
        onClick = onClick
    ) {
        Icon(
            modifier = Modifier.size(XlSpace),
            painter = painterResource(id = icon),
            tint = MaterialTheme.colorScheme.onSurface,
            contentDescription = null
        )
    }
}
