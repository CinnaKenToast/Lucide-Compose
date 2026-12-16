package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Trowel: ImageVector
    get() {
        val current = _trowel
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Trowel",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M11.61 6.64 A1.41 1.41 0 0 0 11 9 l6 6 a1.41 1.41 0 0 0 2.36 -.61 l2.6 -9.11 a1 1 0 0 0 -1.24 -1.24z M5.63 19.37 a1 1 0 0 1 -3 -3 l2.74 -2.74 a1 1 0 0 1 3 3z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 11.61 6.64
                moveTo(x = 11.61f, y = 6.64f)
                // A 1.41 1.41 0 0 0 11 9
                arcTo(
                    horizontalEllipseRadius = 1.41f,
                    verticalEllipseRadius = 1.41f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 11.0f,
                    y1 = 9.0f,
                )
                // l 6 6
                lineToRelative(dx = 6.0f, dy = 6.0f)
                // a 1.41 1.41 0 0 0 2.36 -0.61
                arcToRelative(
                    a = 1.41f,
                    b = 1.41f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 2.36f,
                    dy1 = -0.61f,
                )
                // l 2.6 -9.11
                lineToRelative(dx = 2.6f, dy = -9.11f)
                // a 1 1 0 0 0 -1.24 -1.24z
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.24f,
                    dy1 = -1.24f,
                )
                close()
                // M 5.63 19.37
                moveTo(x = 5.63f, y = 19.37f)
                // a 1 1 0 0 1 -3 -3
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -3.0f,
                    dy1 = -3.0f,
                )
                // l 2.74 -2.74
                lineToRelative(dx = 2.74f, dy = -2.74f)
                // a 1 1 0 0 1 3 3z
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 3.0f,
                    dy1 = 3.0f,
                )
                close()
            }
            // M8.38 13.62 9 13 a1.4 1.4 0 0 1 2 0 1.4 1.4 0 0 0 2 0 l3 -3
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 8.38 13.62
                moveTo(x = 8.38f, y = 13.62f)
                // L 9 13
                lineTo(x = 9.0f, y = 13.0f)
                // a 1.4 1.4 0 0 1 2 0
                arcToRelative(
                    a = 1.4f,
                    b = 1.4f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 2.0f,
                    dy1 = 0.0f,
                )
                // a 1.4 1.4 0 0 0 2 0
                arcToRelative(
                    a = 1.4f,
                    b = 1.4f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 2.0f,
                    dy1 = 0.0f,
                )
                // l 3 -3
                lineToRelative(dx = 3.0f, dy = -3.0f)
            }
        }.build().also { _trowel = it }
    }

@Suppress("ObjectPropertyName")
private var _trowel: ImageVector? = null
