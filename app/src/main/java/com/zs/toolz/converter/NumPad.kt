package com.zs.toolz.converter

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.style.styleable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.zs.compose.foundation.Slot
import com.zs.compose.foundation.decorator.decorator
import com.zs.compose.foundation.style.styleable
import com.zs.compose.foundation.textResource
import com.zs.compose.theme.AppTheme
import com.zs.compose.theme.Button
import com.zs.compose.theme.ContentAlpha
import com.zs.compose.theme.Icon
import com.zs.compose.theme.text.Label
import com.zs.toolz.common.Res
import com.zs.toolz.common.vectorResource

private val SquareModifier = Modifier.aspectRatio(1.0f)

@Composable
private fun NumButton(
    label: CharSequence,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Slot(
        content = {
            Label(label, style = AppTheme.typography.headline1)
        },
        modifier = modifier
            .styleable(
                backgroundColor = Color.White.copy(if (AppTheme.colors.isLight) 0.3f else 0.03f),
                noiseAlpha = 0.1f,
            )
            .clickable(onClick = onClick)
            .then(SquareModifier)
    )
}

@Composable
fun NumPad(
    onKeyPress: (key: Key) -> Unit,
    modifier: Modifier = Modifier
) {
    Grid(
        modifier = modifier,
        config = {
            gap(2.dp)
            repeat(4) {
                column(0.25f)
            }
        },
        content = {
            // 1
            NumButton(
                label = textResource(Res.string.digit_1),
                onClick = { onKeyPress(Key.NumPad1) },
            )

            // 2
            NumButton(
                label = textResource(Res.string.digit_2),
                onClick = { onKeyPress(Key.NumPad2) },
            )

            // 3
            NumButton(
                label = textResource(Res.string.digit_3),
                onClick = { onKeyPress(Key.NumPad3) },
            )

            // 4
            NumButton(
                label = textResource(Res.string.digit_4),
                onClick = { onKeyPress(Key.NumPad4) },
            )

            // 5
            NumButton(
                label = textResource(Res.string.digit_5),
                onClick = { onKeyPress(Key.NumPad5) },
            )

            // 6
            NumButton(
                label = textResource(Res.string.digit_6),
                onClick = { onKeyPress(Key.NumPad6) },
            )

            // 7
            NumButton(
                label = textResource(Res.string.digit_7),
                onClick = { onKeyPress(Key.NumPad7) },
            )

            // 8
            NumButton(
                label = textResource(Res.string.digit_8),
                onClick = { onKeyPress(Key.NumPad8) },
            )

            // 9
            NumButton(
                label = textResource(Res.string.digit_9),
                onClick = { onKeyPress(Key.NumPad9) },
            )

            // .
            NumButton(
                label = ".",
                onClick = { onKeyPress(Key.NumPadDot) },
            )

            //  0
            NumButton(
                label = textResource(Res.string.digit_0),
                onClick = { onKeyPress(Key.NumPad0) },
            )

            // backspace
            Button(
                onClick = { onKeyPress(Key.Backspace) },
                shape = Res.shape.rectangle,
                modifier = SquareModifier,
                content = {
                    Icon(
                        vectorResource(Res.drawable.ic_backspace_outline),
                        contentDescription = null,
                        modifier = Modifier.size(32.dp)
                    )
                }
            )
        }
    )
}