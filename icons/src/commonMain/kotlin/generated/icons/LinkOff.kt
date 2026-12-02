package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.LinkOff: ImageVector
    get() {
        val current = _linkOff
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.LinkOff",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M11.33 5.67 12.5 4.5 a5 5 0 0 1 8.41 3.51 5 5 0 0 1 -1.41 3.49 l-1.17 1.17 M13 18 l-1.5 1.5 a5 5 0 0 1 -8.41 -3.51 A5 5 0 0 1 4.5 12.5 L6 11 m8.83 -1.83 L15 9 M2 2 l20 20 M9 15 l3 -3
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 11.33 5.67
                moveTo(x = 11.33f, y = 5.67f)
                // L 12.5 4.5
                lineTo(x = 12.5f, y = 4.5f)
                // a 5 5 0 0 1 8.41 3.51
                arcToRelative(
                    a = 5.0f,
                    b = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 8.41f,
                    dy1 = 3.51f,
                )
                // a 5 5 0 0 1 -1.41 3.49
                arcToRelative(
                    a = 5.0f,
                    b = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.41f,
                    dy1 = 3.49f,
                )
                // l -1.17 1.17
                lineToRelative(dx = -1.17f, dy = 1.17f)
                // M 13 18
                moveTo(x = 13.0f, y = 18.0f)
                // l -1.5 1.5
                lineToRelative(dx = -1.5f, dy = 1.5f)
                // a 5 5 0 0 1 -8.41 -3.51
                arcToRelative(
                    a = 5.0f,
                    b = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -8.41f,
                    dy1 = -3.51f,
                )
                // A 5 5 0 0 1 4.5 12.5
                arcTo(
                    horizontalEllipseRadius = 5.0f,
                    verticalEllipseRadius = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 4.5f,
                    y1 = 12.5f,
                )
                // L 6 11
                lineTo(x = 6.0f, y = 11.0f)
                // m 8.83 -1.83
                moveToRelative(dx = 8.83f, dy = -1.83f)
                // L 15 9
                lineTo(x = 15.0f, y = 9.0f)
                // M 2 2
                moveTo(x = 2.0f, y = 2.0f)
                // l 20 20
                lineToRelative(dx = 20.0f, dy = 20.0f)
                // M 9 15
                moveTo(x = 9.0f, y = 15.0f)
                // l 3 -3
                lineToRelative(dx = 3.0f, dy = -3.0f)
            }
        }.build().also { _linkOff = it }
    }

@Suppress("ObjectPropertyName")
private var _linkOff: ImageVector? = null
