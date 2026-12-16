package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Duck: ImageVector
    get() {
        val current = _duck
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Duck",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M14 7.5z M17.74 6 H20 a2 2 0 0 1 0 4 h-2.76
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 14 7.5z
                moveTo(x = 14.0f, y = 7.5f)
                close()
                // M 17.74 6
                moveTo(x = 17.74f, y = 6.0f)
                // H 20
                horizontalLineTo(x = 20.0f)
                // a 2 2 0 0 1 0 4
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.0f,
                    dy1 = 4.0f,
                )
                // h -2.76
                horizontalLineToRelative(dx = -2.76f)
            }
            // M9 18 H7 a5 5 0 0 1 -5 -5 1 1 0 0 1 1 -1 h7.5 a.5 .5 0 0 0 .3 -.9 4.5 4.5 0 1 1 5.12 .2 A4.75 4.75 0 0 1 20 16 a8 6 0 0 1 -15.87 1.1
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 9 18
                moveTo(x = 9.0f, y = 18.0f)
                // H 7
                horizontalLineTo(x = 7.0f)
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
                // a 1 1 0 0 1 1 -1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.0f,
                    dy1 = -1.0f,
                )
                // h 7.5
                horizontalLineToRelative(dx = 7.5f)
                // a 0.5 0.5 0 0 0 0.3 -0.9
                arcToRelative(
                    a = 0.5f,
                    b = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.3f,
                    dy1 = -0.9f,
                )
                // a 4.5 4.5 0 1 1 5.12 0.2
                arcToRelative(
                    a = 4.5f,
                    b = 4.5f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 5.12f,
                    dy1 = 0.2f,
                )
                // A 4.75 4.75 0 0 1 20 16
                arcTo(
                    horizontalEllipseRadius = 4.75f,
                    verticalEllipseRadius = 4.75f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 20.0f,
                    y1 = 16.0f,
                )
                // a 8 6 0 0 1 -15.87 1.1
                arcToRelative(
                    a = 8.0f,
                    b = 6.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -15.87f,
                    dy1 = 1.1f,
                )
            }
        }.build().also { _duck = it }
    }

@Suppress("ObjectPropertyName")
private var _duck: ImageVector? = null
