package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.LeatherOff: ImageVector
    get() {
        val current = _leatherOff
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.LeatherOff",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M18.01 12.36 a5 5 0 0 1 1.91 -4.3 c.44 -.34 .64 -.93 .4 -1.43 l-.63 -1.26 c-.3 -.6 -1.13 -.73 -1.77 -.52 a3 3 0 0 1 -3.75 -1.87 C13.99 2.46 13.55 2 13 2 h-2 C10.45 2 10 2.46 9.83 2.98 a3 3 0 0 1 -.4 .79 M2 2 l20 20 M4.9 4.86 A1 1 0 0 0 4.3 5.37 L3.68 6.64 c-.24 .5 -.04 1.1 .4 1.43 a5 5 0 0 1 0 7.88 c-.44 .34 -.64 .93 -.4 1.42 l.8 1.6 c.31 .62 1.15 .74 1.78 .44 a4 4 0 0 1 5.58 2.48 .17 .17 0 0 0 .32 0 4 4 0 0 1 5.59 -2.48 c.5 .24 1.13 .21 1.52 -.12
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 18.01 12.36
                moveTo(x = 18.01f, y = 12.36f)
                // a 5 5 0 0 1 1.91 -4.3
                arcToRelative(
                    a = 5.0f,
                    b = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.91f,
                    dy1 = -4.3f,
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
                // c -0.3 -0.6 -1.13 -0.73 -1.77 -0.52
                curveToRelative(
                    dx1 = -0.3f,
                    dy1 = -0.6f,
                    dx2 = -1.13f,
                    dy2 = -0.73f,
                    dx3 = -1.77f,
                    dy3 = -0.52f,
                )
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
                // a 3 3 0 0 1 -0.4 0.79
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -0.4f,
                    dy1 = 0.79f,
                )
                // M 2 2
                moveTo(x = 2.0f, y = 2.0f)
                // l 20 20
                lineToRelative(dx = 20.0f, dy = 20.0f)
                // M 4.9 4.86
                moveTo(x = 4.9f, y = 4.86f)
                // A 1 1 0 0 0 4.3 5.37
                arcTo(
                    horizontalEllipseRadius = 1.0f,
                    verticalEllipseRadius = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 4.3f,
                    y1 = 5.37f,
                )
                // L 3.68 6.64
                lineTo(x = 3.68f, y = 6.64f)
                // c -0.24 0.5 -0.04 1.1 0.4 1.43
                curveToRelative(
                    dx1 = -0.24f,
                    dy1 = 0.5f,
                    dx2 = -0.04f,
                    dy2 = 1.1f,
                    dx3 = 0.4f,
                    dy3 = 1.43f,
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
                // c -0.44 0.34 -0.64 0.93 -0.4 1.42
                curveToRelative(
                    dx1 = -0.44f,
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
                // c 0.5 0.24 1.13 0.21 1.52 -0.12
                curveToRelative(
                    dx1 = 0.5f,
                    dy1 = 0.24f,
                    dx2 = 1.13f,
                    dy2 = 0.21f,
                    dx3 = 1.52f,
                    dy3 = -0.12f,
                )
            }
        }.build().also { _leatherOff = it }
    }

@Suppress("ObjectPropertyName")
private var _leatherOff: ImageVector? = null
