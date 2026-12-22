package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Parallelogram: ImageVector
    get() {
        val current = _parallelogram
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Parallelogram",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M21 3 a1 1 0 0 1 .95 1.31 L16.9 19.63 A2 2 0 0 1 15 21 H3 a1 1 0 0 1 -.95 -1.31 L7.1 4.37 A2 2 0 0 1 9 3z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 21 3
                moveTo(x = 21.0f, y = 3.0f)
                // a 1 1 0 0 1 0.95 1.31
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.95f,
                    dy1 = 1.31f,
                )
                // L 16.9 19.63
                lineTo(x = 16.9f, y = 19.63f)
                // A 2 2 0 0 1 15 21
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 15.0f,
                    y1 = 21.0f,
                )
                // H 3
                horizontalLineTo(x = 3.0f)
                // a 1 1 0 0 1 -0.95 -1.31
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -0.95f,
                    dy1 = -1.31f,
                )
                // L 7.1 4.37
                lineTo(x = 7.1f, y = 4.37f)
                // A 2 2 0 0 1 9 3z
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 9.0f,
                    y1 = 3.0f,
                )
                close()
            }
        }.build().also { _parallelogram = it }
    }

@Suppress("ObjectPropertyName")
private var _parallelogram: ImageVector? = null
