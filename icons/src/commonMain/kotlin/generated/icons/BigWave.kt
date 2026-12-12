package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.BigWave: ImageVector
    get() {
        val current = _bigWave
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.BigWave",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M2 14 c.6 .5 1.2 1 2.5 1 .63 0 1.1 -.13 1.5 -.32 M2 20 c.6 .5 1.2 1 2.5 1 2.5 0 2.5 -2 5 -2 2.6 0 2.4 2 5 2 2.5 0 2.5 -2 5 -2 1.3 0 1.9 .5 2.5 1 M2 7.38 C4.58 5.31 6.4 3 10 3 c1.98 0 3.63 1.08 3.95 2.5 C14 5.77 13.78 6 13.5 6 a1 1 0 1 0 0 9 c3 0 3 -2 6 -2 1.3 0 1.9 .5 2.5 1
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 2 14
                moveTo(x = 2.0f, y = 14.0f)
                // c 0.6 0.5 1.2 1 2.5 1
                curveToRelative(
                    dx1 = 0.6f,
                    dy1 = 0.5f,
                    dx2 = 1.2f,
                    dy2 = 1.0f,
                    dx3 = 2.5f,
                    dy3 = 1.0f,
                )
                // c 0.63 0 1.1 -0.13 1.5 -0.32
                curveToRelative(
                    dx1 = 0.63f,
                    dy1 = 0.0f,
                    dx2 = 1.1f,
                    dy2 = -0.13f,
                    dx3 = 1.5f,
                    dy3 = -0.32f,
                )
                // M 2 20
                moveTo(x = 2.0f, y = 20.0f)
                // c 0.6 0.5 1.2 1 2.5 1
                curveToRelative(
                    dx1 = 0.6f,
                    dy1 = 0.5f,
                    dx2 = 1.2f,
                    dy2 = 1.0f,
                    dx3 = 2.5f,
                    dy3 = 1.0f,
                )
                // c 2.5 0 2.5 -2 5 -2
                curveToRelative(
                    dx1 = 2.5f,
                    dy1 = 0.0f,
                    dx2 = 2.5f,
                    dy2 = -2.0f,
                    dx3 = 5.0f,
                    dy3 = -2.0f,
                )
                // c 2.6 0 2.4 2 5 2
                curveToRelative(
                    dx1 = 2.6f,
                    dy1 = 0.0f,
                    dx2 = 2.4f,
                    dy2 = 2.0f,
                    dx3 = 5.0f,
                    dy3 = 2.0f,
                )
                // c 2.5 0 2.5 -2 5 -2
                curveToRelative(
                    dx1 = 2.5f,
                    dy1 = 0.0f,
                    dx2 = 2.5f,
                    dy2 = -2.0f,
                    dx3 = 5.0f,
                    dy3 = -2.0f,
                )
                // c 1.3 0 1.9 0.5 2.5 1
                curveToRelative(
                    dx1 = 1.3f,
                    dy1 = 0.0f,
                    dx2 = 1.9f,
                    dy2 = 0.5f,
                    dx3 = 2.5f,
                    dy3 = 1.0f,
                )
                // M 2 7.38
                moveTo(x = 2.0f, y = 7.38f)
                // C 4.58 5.31 6.4 3 10 3
                curveTo(
                    x1 = 4.58f,
                    y1 = 5.31f,
                    x2 = 6.4f,
                    y2 = 3.0f,
                    x3 = 10.0f,
                    y3 = 3.0f,
                )
                // c 1.98 0 3.63 1.08 3.95 2.5
                curveToRelative(
                    dx1 = 1.98f,
                    dy1 = 0.0f,
                    dx2 = 3.63f,
                    dy2 = 1.08f,
                    dx3 = 3.95f,
                    dy3 = 2.5f,
                )
                // C 14 5.77 13.78 6 13.5 6
                curveTo(
                    x1 = 14.0f,
                    y1 = 5.77f,
                    x2 = 13.78f,
                    y2 = 6.0f,
                    x3 = 13.5f,
                    y3 = 6.0f,
                )
                // a 1 1 0 1 0 0 9
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = false,
                    dx1 = 0.0f,
                    dy1 = 9.0f,
                )
                // c 3 0 3 -2 6 -2
                curveToRelative(
                    dx1 = 3.0f,
                    dy1 = 0.0f,
                    dx2 = 3.0f,
                    dy2 = -2.0f,
                    dx3 = 6.0f,
                    dy3 = -2.0f,
                )
                // c 1.3 0 1.9 0.5 2.5 1
                curveToRelative(
                    dx1 = 1.3f,
                    dy1 = 0.0f,
                    dx2 = 1.9f,
                    dy2 = 0.5f,
                    dx3 = 2.5f,
                    dy3 = 1.0f,
                )
            }
        }.build().also { _bigWave = it }
    }

@Suppress("ObjectPropertyName")
private var _bigWave: ImageVector? = null
