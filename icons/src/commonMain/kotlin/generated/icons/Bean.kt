package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Bean: ImageVector
    get() {
        val current = _bean
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Bean",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M10.16 6.6 C9.97 7.48 9.65 8.36 9 9 s-1.52 .95 -2.4 1.17 A6 6 0 0 0 8 22 14 14 0 0 0 22 8 a6 6 0 0 0 -11.83 -1.4
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 10.16 6.6
                moveTo(x = 10.16f, y = 6.6f)
                // C 9.97 7.48 9.65 8.36 9 9
                curveTo(
                    x1 = 9.97f,
                    y1 = 7.48f,
                    x2 = 9.65f,
                    y2 = 8.36f,
                    x3 = 9.0f,
                    y3 = 9.0f,
                )
                // s -1.52 0.95 -2.4 1.17
                reflectiveCurveToRelative(
                    dx1 = -1.52f,
                    dy1 = 0.95f,
                    dx2 = -2.4f,
                    dy2 = 1.17f,
                )
                // A 6 6 0 0 0 8 22
                arcTo(
                    horizontalEllipseRadius = 6.0f,
                    verticalEllipseRadius = 6.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 8.0f,
                    y1 = 22.0f,
                )
                // A 14 14 0 0 0 22 8
                arcTo(
                    horizontalEllipseRadius = 14.0f,
                    verticalEllipseRadius = 14.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 22.0f,
                    y1 = 8.0f,
                )
                // a 6 6 0 0 0 -11.83 -1.4
                arcToRelative(
                    a = 6.0f,
                    b = 6.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -11.83f,
                    dy1 = -1.4f,
                )
            }
            // M5.34 10.62 a4 4 0 1 0 5.28 -5.28
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 5.34 10.62
                moveTo(x = 5.34f, y = 10.62f)
                // a 4 4 0 1 0 5.28 -5.28
                arcToRelative(
                    a = 4.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = false,
                    dx1 = 5.28f,
                    dy1 = -5.28f,
                )
            }
        }.build().also { _bean = it }
    }

@Suppress("ObjectPropertyName")
private var _bean: ImageVector? = null
