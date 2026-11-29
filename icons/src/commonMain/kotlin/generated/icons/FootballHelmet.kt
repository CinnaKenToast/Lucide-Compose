package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.FootballHelmet: ImageVector
    get() {
        val current = _footballHelmet
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.FootballHelmet",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M11 13 a3 3 0 0 1 3 -3 h6.58 c.63 0 1.1 -.58 .9 -1.18 A10 10 0 1 0 4.8 18.94 a3.63 3.63 0 0 0 6.2 -2.57z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 11 13
                moveTo(x = 11.0f, y = 13.0f)
                // a 3 3 0 0 1 3 -3
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 3.0f,
                    dy1 = -3.0f,
                )
                // h 6.58
                horizontalLineToRelative(dx = 6.58f)
                // c 0.63 0 1.1 -0.58 0.9 -1.18
                curveToRelative(
                    dx1 = 0.63f,
                    dy1 = 0.0f,
                    dx2 = 1.1f,
                    dy2 = -0.58f,
                    dx3 = 0.9f,
                    dy3 = -1.18f,
                )
                // A 10 10 0 1 0 4.8 18.94
                arcTo(
                    horizontalEllipseRadius = 10.0f,
                    verticalEllipseRadius = 10.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = false,
                    x1 = 4.8f,
                    y1 = 18.94f,
                )
                // a 3.63 3.63 0 0 0 6.2 -2.57z
                arcToRelative(
                    a = 3.63f,
                    b = 3.63f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 6.2f,
                    dy1 = -2.57f,
                )
                close()
            }
            // M11 14 h9 a2 2 0 0 1 2 2 v4 a2 2 0 0 1 -2 2 5 5 0 0 1 -5 -5 v-3 m7 4 H10.7 M7 14z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 11 14
                moveTo(x = 11.0f, y = 14.0f)
                // h 9
                horizontalLineToRelative(dx = 9.0f)
                // a 2 2 0 0 1 2 2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 2.0f,
                    dy1 = 2.0f,
                )
                // v 4
                verticalLineToRelative(dy = 4.0f)
                // a 2 2 0 0 1 -2 2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -2.0f,
                    dy1 = 2.0f,
                )
                // a 5 5 0 0 1 -5 -5
                arcToRelative(
                    a = 5.0f,
                    b = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -5.0f,
                    dy1 = -5.0f,
                )
                // v -3
                verticalLineToRelative(dy = -3.0f)
                // m 7 4
                moveToRelative(dx = 7.0f, dy = 4.0f)
                // H 10.7
                horizontalLineTo(x = 10.7f)
                // M 7 14z
                moveTo(x = 7.0f, y = 14.0f)
                close()
            }
        }.build().also { _footballHelmet = it }
    }

@Suppress("ObjectPropertyName")
private var _footballHelmet: ImageVector? = null
