package com.zs.toolz.common.compose

import android.R
import androidx.compose.runtime.annotation.RememberInComposition
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.MeshGradientPainter
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import com.zs.compose.foundation.backdrop.Backdrop
import com.zs.compose.foundation.backdrop.haze.legacyHazeEffect
import com.zs.compose.theme.Colors

fun Modifier.compactHazeEffect(
    backdrop: Backdrop,
    surface: Color
) =
    legacyHazeEffect(
        backdrop = backdrop,
        surface = surface
    )


val Colors.dynamicBackground
    @RememberInComposition
    get() = when{
        isLight -> MeshGradientPainter(3, 3) {
            val colors = this@dynamicBackground
            setVertex(0, 0, Offset(0f, 0f), colors.background(10.dp))
            setVertex(0, 1, Offset(.33f, 0f), colors.background(5.dp))
            setVertex(0, 2, Offset(.66f, 0f), colors.background(5.dp))
            setVertex(0, 3, Offset(1f, 0f), colors.background(10.dp))

            setVertex(1, 0, Offset(0f, .33f), colors.background(5.dp))
            setVertex(1, 1, Offset(.33f, .33f), colors.background)
            setVertex(1, 2, Offset(.66f, .33f), colors.background)
            setVertex(1, 3, Offset(1f, .33f), colors.background(5.dp))

            setVertex(2, 0, Offset(0f, .66f), colors.background(5.dp))
            setVertex(2, 1, Offset(.33f, .66f), colors.background)
            setVertex(2, 2, Offset(.66f, .66f), colors.background)
            setVertex(2, 3, Offset(1f, .66f), colors.background(5.dp))

            setVertex(3, 0, Offset(0f, 1f), colors.background(10.dp))
            setVertex(3, 1, Offset(.33f, 1f), colors.background(5.dp))
            setVertex(3, 2, Offset(.66f, 1f), colors.background(5.dp))
            setVertex(3, 3, Offset(1f, 1f), colors.background(10.dp))
        }
        else -> MeshGradientPainter(3, 3) {
            val colors = this@dynamicBackground
            setVertex(0, 0, Offset(0f, 0f), colors.background(2.dp))
            setVertex(0, 1, Offset(.33f, 0f), colors.background(1.dp))
            setVertex(0, 2, Offset(.66f, 0f), colors.background(1.dp))
            setVertex(0, 3, Offset(1f, 0f), colors.background(2.dp))

            setVertex(1, 0, Offset(0f, .33f), colors.background(1.dp))
            setVertex(1, 1, Offset(.33f, .33f), colors.background)
            setVertex(1, 2, Offset(.66f, .33f), colors.background)
            setVertex(1, 3, Offset(1f, .33f), colors.background(1.dp))

            setVertex(2, 0, Offset(0f, .66f), colors.background(1.dp))
            setVertex(2, 1, Offset(.33f, .66f), colors.background)
            setVertex(2, 2, Offset(.66f, .66f), colors.background)
            setVertex(2, 3, Offset(1f, .66f), colors.background(1.dp))

            setVertex(3, 0, Offset(0f, 1f), colors.background(2.dp))
            setVertex(3, 1, Offset(.33f, 1f), colors.background(1.dp))
            setVertex(3, 2, Offset(.66f, 1f), colors.background(1.dp))
            setVertex(3, 3, Offset(1f, 1f), colors.background(2.dp))
        }
    }

