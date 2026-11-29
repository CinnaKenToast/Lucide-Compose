package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Bowling: ImageVector
    get() {
        val current = _bowling
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Bowling",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M10 14z m1.08 -7.93 a8 8 0 1 0 .32 15.81 M15 5 c0 1.5 1 2 1 4 s-2 4 -2 7 a9.6 9.6 0 0 0 1.63 5.67 .9 .9 0 0 0 .7 .33 h3.26 a.9 .9 0 0 0 .68 -.31 A9.3 9.3 0 0 0 22 16 c0 -3 -2 -5 -2 -7 s1 -2.5 1 -4 a3 3 0 0 0 -6 0 m1 4 h4 M6 13z M9 10z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 10 14z
                moveTo(x = 10.0f, y = 14.0f)
                close()
                // m 1.08 -7.93
                moveToRelative(dx = 1.08f, dy = -7.93f)
                // a 8 8 0 1 0 0.32 15.81
                arcToRelative(
                    a = 8.0f,
                    b = 8.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = false,
                    dx1 = 0.32f,
                    dy1 = 15.81f,
                )
                // M 15 5
                moveTo(x = 15.0f, y = 5.0f)
                // c 0 1.5 1 2 1 4
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = 1.5f,
                    dx2 = 1.0f,
                    dy2 = 2.0f,
                    dx3 = 1.0f,
                    dy3 = 4.0f,
                )
                // s -2 4 -2 7
                reflectiveCurveToRelative(
                    dx1 = -2.0f,
                    dy1 = 4.0f,
                    dx2 = -2.0f,
                    dy2 = 7.0f,
                )
                // a 9.6 9.6 0 0 0 1.63 5.67
                arcToRelative(
                    a = 9.6f,
                    b = 9.6f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.63f,
                    dy1 = 5.67f,
                )
                // a 0.9 0.9 0 0 0 0.7 0.33
                arcToRelative(
                    a = 0.9f,
                    b = 0.9f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.7f,
                    dy1 = 0.33f,
                )
                // h 3.26
                horizontalLineToRelative(dx = 3.26f)
                // a 0.9 0.9 0 0 0 0.68 -0.31
                arcToRelative(
                    a = 0.9f,
                    b = 0.9f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.68f,
                    dy1 = -0.31f,
                )
                // A 9.3 9.3 0 0 0 22 16
                arcTo(
                    horizontalEllipseRadius = 9.3f,
                    verticalEllipseRadius = 9.3f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 22.0f,
                    y1 = 16.0f,
                )
                // c 0 -3 -2 -5 -2 -7
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = -3.0f,
                    dx2 = -2.0f,
                    dy2 = -5.0f,
                    dx3 = -2.0f,
                    dy3 = -7.0f,
                )
                // s 1 -2.5 1 -4
                reflectiveCurveToRelative(
                    dx1 = 1.0f,
                    dy1 = -2.5f,
                    dx2 = 1.0f,
                    dy2 = -4.0f,
                )
                // a 3 3 0 0 0 -6 0
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -6.0f,
                    dy1 = 0.0f,
                )
                // m 1 4
                moveToRelative(dx = 1.0f, dy = 4.0f)
                // h 4
                horizontalLineToRelative(dx = 4.0f)
                // M 6 13z
                moveTo(x = 6.0f, y = 13.0f)
                close()
                // M 9 10z
                moveTo(x = 9.0f, y = 10.0f)
                close()
            }
        }.build().also { _bowling = it }
    }

@Suppress("ObjectPropertyName")
private var _bowling: ImageVector? = null
