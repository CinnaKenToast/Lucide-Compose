package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Leather: ImageVector
    get() {
        val current = _leather
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Leather",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M17.92 4.85 a3 3 0 0 1 -3.75 -1.87 C13.99 2.46 13.55 2 13 2 h-2 C10.45 2 10 2.46 9.83 2.98 a3 3 0 0 1 -3.75 1.87 C5.44 4.65 4.6 4.77 4.3 5.38 L3.68 6.64 c-.24 .49 -.03 1.08 .4 1.42 a5 5 0 0 1 0 7.88 c-.43 .34 -.64 .93 -.4 1.42 l.8 1.6 c.31 .62 1.15 .74 1.78 .44 a4 4 0 0 1 5.58 2.48 .17 .17 0 0 0 .32 0 4 4 0 0 1 5.59 -2.48 c.62 .3 1.46 .18 1.77 -.44 l.8 -1.6 c.24 -.49 .04 -1.08 -.4 -1.42 a5 5 0 0 1 0 -7.88 c.44 -.34 .64 -.93 .4 -1.43 l-.63 -1.26 c-.3 -.6 -1.12 -.73 -1.77 -.52
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 17.92 4.85
                moveTo(x = 17.92f, y = 4.85f)
                // a 3 3 0 0 1 -3.75 -1.87
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -3.75f,
                    dy1 = -1.87f,
                )
                // C 13.99 2.46 13.55 2 13 2
                curveTo(
                    x1 = 13.99f,
                    y1 = 2.46f,
                    x2 = 13.55f,
                    y2 = 2.0f,
                    x3 = 13.0f,
                    y3 = 2.0f,
                )
                // h -2
                horizontalLineToRelative(dx = -2.0f)
                // C 10.45 2 10 2.46 9.83 2.98
                curveTo(
                    x1 = 10.45f,
                    y1 = 2.0f,
                    x2 = 10.0f,
                    y2 = 2.46f,
                    x3 = 9.83f,
                    y3 = 2.98f,
                )
                // a 3 3 0 0 1 -3.75 1.87
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -3.75f,
                    dy1 = 1.87f,
                )
                // C 5.44 4.65 4.6 4.77 4.3 5.38
                curveTo(
                    x1 = 5.44f,
                    y1 = 4.65f,
                    x2 = 4.6f,
                    y2 = 4.77f,
                    x3 = 4.3f,
                    y3 = 5.38f,
                )
                // L 3.68 6.64
                lineTo(x = 3.68f, y = 6.64f)
                // c -0.24 0.49 -0.03 1.08 0.4 1.42
                curveToRelative(
                    dx1 = -0.24f,
                    dy1 = 0.49f,
                    dx2 = -0.03f,
                    dy2 = 1.08f,
                    dx3 = 0.4f,
                    dy3 = 1.42f,
                )
                // a 5 5 0 0 1 0 7.88
                arcToRelative(
                    a = 5.0f,
                    b = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.0f,
                    dy1 = 7.88f,
                )
                // c -0.43 0.34 -0.64 0.93 -0.4 1.42
                curveToRelative(
                    dx1 = -0.43f,
                    dy1 = 0.34f,
                    dx2 = -0.64f,
                    dy2 = 0.93f,
                    dx3 = -0.4f,
                    dy3 = 1.42f,
                )
                // l 0.8 1.6
                lineToRelative(dx = 0.8f, dy = 1.6f)
                // c 0.31 0.62 1.15 0.74 1.78 0.44
                curveToRelative(
                    dx1 = 0.31f,
                    dy1 = 0.62f,
                    dx2 = 1.15f,
                    dy2 = 0.74f,
                    dx3 = 1.78f,
                    dy3 = 0.44f,
                )
                // a 4 4 0 0 1 5.58 2.48
                arcToRelative(
                    a = 4.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 5.58f,
                    dy1 = 2.48f,
                )
                // a 0.17 0.17 0 0 0 0.32 0
                arcToRelative(
                    a = 0.17f,
                    b = 0.17f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.32f,
                    dy1 = 0.0f,
                )
                // a 4 4 0 0 1 5.59 -2.48
                arcToRelative(
                    a = 4.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 5.59f,
                    dy1 = -2.48f,
                )
                // c 0.62 0.3 1.46 0.18 1.77 -0.44
                curveToRelative(
                    dx1 = 0.62f,
                    dy1 = 0.3f,
                    dx2 = 1.46f,
                    dy2 = 0.18f,
                    dx3 = 1.77f,
                    dy3 = -0.44f,
                )
                // l 0.8 -1.6
                lineToRelative(dx = 0.8f, dy = -1.6f)
                // c 0.24 -0.49 0.04 -1.08 -0.4 -1.42
                curveToRelative(
                    dx1 = 0.24f,
                    dy1 = -0.49f,
                    dx2 = 0.04f,
                    dy2 = -1.08f,
                    dx3 = -0.4f,
                    dy3 = -1.42f,
                )
                // a 5 5 0 0 1 0 -7.88
                arcToRelative(
                    a = 5.0f,
                    b = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.0f,
                    dy1 = -7.88f,
                )
                // c 0.44 -0.34 0.64 -0.93 0.4 -1.43
                curveToRelative(
                    dx1 = 0.44f,
                    dy1 = -0.34f,
                    dx2 = 0.64f,
                    dy2 = -0.93f,
                    dx3 = 0.4f,
                    dy3 = -1.43f,
                )
                // l -0.63 -1.26
                lineToRelative(dx = -0.63f, dy = -1.26f)
                // c -0.3 -0.6 -1.12 -0.73 -1.77 -0.52
                curveToRelative(
                    dx1 = -0.3f,
                    dy1 = -0.6f,
                    dx2 = -1.12f,
                    dy2 = -0.73f,
                    dx3 = -1.77f,
                    dy3 = -0.52f,
                )
            }
        }.build().also { _leather = it }
    }

@Suppress("ObjectPropertyName")
private var _leather: ImageVector? = null
