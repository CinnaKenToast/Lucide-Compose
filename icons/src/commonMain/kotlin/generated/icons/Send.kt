package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Send: ImageVector
    get() {
        val current = _send
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Send",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M10.03 15.76 a3 3 0 0 0 -1.8 -1.8 l-5.71 -2.08 a1 1 0 0 1 .1 -1.8 l17 -7 a1 1 0 0 1 1.3 1.3 l-7 17 a1 1 0 0 1 -1.86 -.04z M20.7 3.3 9.34 14.66
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 10.03 15.76
                moveTo(x = 10.03f, y = 15.76f)
                // a 3 3 0 0 0 -1.8 -1.8
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.8f,
                    dy1 = -1.8f,
                )
                // l -5.71 -2.08
                lineToRelative(dx = -5.71f, dy = -2.08f)
                // a 1 1 0 0 1 0.1 -1.8
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.1f,
                    dy1 = -1.8f,
                )
                // l 17 -7
                lineToRelative(dx = 17.0f, dy = -7.0f)
                // a 1 1 0 0 1 1.3 1.3
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.3f,
                    dy1 = 1.3f,
                )
                // l -7 17
                lineToRelative(dx = -7.0f, dy = 17.0f)
                // a 1 1 0 0 1 -1.86 -0.04z
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.86f,
                    dy1 = -0.04f,
                )
                close()
                // M 20.7 3.3
                moveTo(x = 20.7f, y = 3.3f)
                // L 9.34 14.66
                lineTo(x = 9.34f, y = 14.66f)
            }
        }.build().also { _send = it }
    }

@Suppress("ObjectPropertyName")
private var _send: ImageVector? = null
