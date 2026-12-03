package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.NavigationVerticalOff: ImageVector
    get() {
        val current = _navigationVerticalOff
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.NavigationVerticalOff",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m10.26 4.6 .81 -1.98 a1 1 0 0 1 1.86 0 l3.25 7.9 M2 2 l20 20 m-2 -2.03 a1 1 0 0 1 -1.43 .93 l-5.28 -2.5 a3 3 0 0 0 -2.58 0 l-5.28 2.5 a1 1 0 0 1 -1.36 -1.28 L8.61 8.61
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 10.26 4.6
                moveTo(x = 10.26f, y = 4.6f)
                // l 0.81 -1.98
                lineToRelative(dx = 0.81f, dy = -1.98f)
                // a 1 1 0 0 1 1.86 0
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.86f,
                    dy1 = 0.0f,
                )
                // l 3.25 7.9
                lineToRelative(dx = 3.25f, dy = 7.9f)
                // M 2 2
                moveTo(x = 2.0f, y = 2.0f)
                // l 20 20
                lineToRelative(dx = 20.0f, dy = 20.0f)
                // m -2 -2.03
                moveToRelative(dx = -2.0f, dy = -2.03f)
                // a 1 1 0 0 1 -1.43 0.93
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.43f,
                    dy1 = 0.93f,
                )
                // l -5.28 -2.5
                lineToRelative(dx = -5.28f, dy = -2.5f)
                // a 3 3 0 0 0 -2.58 0
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -2.58f,
                    dy1 = 0.0f,
                )
                // l -5.28 2.5
                lineToRelative(dx = -5.28f, dy = 2.5f)
                // a 1 1 0 0 1 -1.36 -1.28
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.36f,
                    dy1 = -1.28f,
                )
                // L 8.61 8.61
                lineTo(x = 8.61f, y = 8.61f)
            }
        }.build().also { _navigationVerticalOff = it }
    }

@Suppress("ObjectPropertyName")
private var _navigationVerticalOff: ImageVector? = null
