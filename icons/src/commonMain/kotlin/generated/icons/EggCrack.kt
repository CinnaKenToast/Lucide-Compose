package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.EggCrack: ImageVector
    get() {
        val current = _eggCrack
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.EggCrack",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m12 2 -.9 2.7 a.5 .5 0 0 0 .12 .52 l1.93 1.93 a.5 .5 0 0 1 0 .7 l-2.3 2.3 a.5 .5 0 0 0 0 .7 L12 12
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 2
                moveTo(x = 12.0f, y = 2.0f)
                // l -0.9 2.7
                lineToRelative(dx = -0.9f, dy = 2.7f)
                // a 0.5 0.5 0 0 0 0.12 0.52
                arcToRelative(
                    a = 0.5f,
                    b = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.12f,
                    dy1 = 0.52f,
                )
                // l 1.93 1.93
                lineToRelative(dx = 1.93f, dy = 1.93f)
                // a 0.5 0.5 0 0 1 0 0.7
                arcToRelative(
                    a = 0.5f,
                    b = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.0f,
                    dy1 = 0.7f,
                )
                // l -2.3 2.3
                lineToRelative(dx = -2.3f, dy = 2.3f)
                // a 0.5 0.5 0 0 0 0 0.7
                arcToRelative(
                    a = 0.5f,
                    b = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.0f,
                    dy1 = 0.7f,
                )
                // L 12 12
                lineTo(x = 12.0f, y = 12.0f)
            }
            // M12 2 C8 2 4 8 4 14 a8 8 0 0 0 16 0 c0 -6 -4 -12 -8 -12
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 2
                moveTo(x = 12.0f, y = 2.0f)
                // C 8 2 4 8 4 14
                curveTo(
                    x1 = 8.0f,
                    y1 = 2.0f,
                    x2 = 4.0f,
                    y2 = 8.0f,
                    x3 = 4.0f,
                    y3 = 14.0f,
                )
                // a 8 8 0 0 0 16 0
                arcToRelative(
                    a = 8.0f,
                    b = 8.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 16.0f,
                    dy1 = 0.0f,
                )
                // c 0 -6 -4 -12 -8 -12
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = -6.0f,
                    dx2 = -4.0f,
                    dy2 = -12.0f,
                    dx3 = -8.0f,
                    dy3 = -12.0f,
                )
            }
        }.build().also { _eggCrack = it }
    }

@Suppress("ObjectPropertyName")
private var _eggCrack: ImageVector? = null
