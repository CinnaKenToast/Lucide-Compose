package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.NavigationOff: ImageVector
    get() {
        val current = _navigationOff
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.NavigationOff",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m11.9 6.25 7.72 -3.18 a1 1 0 0 1 1.3 1.31 l-3.17 7.71 M16.1 16.1 l-2.17 5.28 a1 1 0 0 1 -1.87 -.04 l-2.03 -5.58 a3 3 0 0 0 -1.8 -1.8 l-5.71 -2.08 a1 1 0 0 1 .1 -1.8 L7.9 7.9 M2 2 l20 20
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 11.9 6.25
                moveTo(x = 11.9f, y = 6.25f)
                // l 7.72 -3.18
                lineToRelative(dx = 7.72f, dy = -3.18f)
                // a 1 1 0 0 1 1.3 1.31
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.3f,
                    dy1 = 1.31f,
                )
                // l -3.17 7.71
                lineToRelative(dx = -3.17f, dy = 7.71f)
                // M 16.1 16.1
                moveTo(x = 16.1f, y = 16.1f)
                // l -2.17 5.28
                lineToRelative(dx = -2.17f, dy = 5.28f)
                // a 1 1 0 0 1 -1.87 -0.04
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.87f,
                    dy1 = -0.04f,
                )
                // l -2.03 -5.58
                lineToRelative(dx = -2.03f, dy = -5.58f)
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
                // L 7.9 7.9
                lineTo(x = 7.9f, y = 7.9f)
                // M 2 2
                moveTo(x = 2.0f, y = 2.0f)
                // l 20 20
                lineToRelative(dx = 20.0f, dy = 20.0f)
            }
        }.build().also { _navigationOff = it }
    }

@Suppress("ObjectPropertyName")
private var _navigationOff: ImageVector? = null
