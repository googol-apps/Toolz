package com.zs.toolz.common.compose

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.zs.compose.foundation.background
import com.zs.compose.foundation.decorator.decorator
import com.zs.compose.theme.AppTheme
import com.zs.compose.theme.Colors
import com.zs.compose.theme.appbar.AppBarDefaults
import com.zs.toolz.common.Res
import com.zs.toolz.common.shape.EndConcaveShape
import com.zs.toolz.common.shape.TopConcaveShape

private val SideBarBorder = BorderStroke(
    1.dp,
    Brush.horizontalGradient(
        listOf(
            Color.Transparent,
            Color.Transparent,
            Color.Gray.copy(0.24f),
            Color.Transparent,
        )
    )
)
private val BottomBarBorder =  BorderStroke(
    1.dp,
    Brush.verticalGradient(
        listOf(
            Color.Gray.copy(0.24f),
            Color.Transparent,
            Color.Transparent,
            Color.Transparent,
        )
    )
)

val Colors.shine
    get() = BorderStroke(
        0.5.dp,
        Brush.verticalGradient(
            listOf(
                if (isLight) background else Color.Gray.copy(0.24f),
                if (isLight) background.copy(0.3f) else Color.Gray.copy(0.075f),
            )
        )
    )

@Composable
fun NavigationBar(
    vertical: Boolean,
    modifier: Modifier = Modifier,
    insets: WindowInsets = if (vertical) AppBarDefaults.sideBarWindowInsets else AppBarDefaults.bottomAppBarWindowInsets,
    content: @Composable () -> Unit
) {
    val colors = AppTheme.colors
    Box(contentAlignment = Alignment.CenterEnd, modifier = modifier.padding(end = Res.space.large)){
        Row(
            content = { content() }, modifier = Modifier
                .pointerInput(Unit, {})
                .windowInsetsPadding(insets)
                .wrapContentSize()
                .padding(bottom = Res.space.x_small)
                .decorator(
                    Color.Transparent,
                    elevation = 12.dp,
                    shape = AppTheme.shapes.xLarge,
                    noiseAlpha = 0.4f,
                    border = colors.shine
                )
                .background(remember(colors){colors.dynamicBackground})
                .padding(vertical = Res.space.x_small, horizontal = Res.space.large),
//            .wrapContentHeight()
//            .defaultMinSize(Dp.Infinity, 0.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom
        )
    }
}