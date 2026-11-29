package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Shuttlecock: ImageVector
    get() {
        val current = _shuttlecock
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Shuttlecock",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m12 18 -6 -6 -2.8 2.8 a1 1 0 0 0 6 6z m7 -8 2.32 .77 A1 1 0 0 1 22 11.72 v2.54 a1 1 0 0 1 -.71 .95 L12 18 m-8.8 -3.2 6 6 M6 12 l2.79 -9.29 A1 1 0 0 1 9.74 2 h2.54 a1 1 0 0 1 .95 .68 L14 5
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 18
                moveTo(x = 12.0f, y = 18.0f)
                // l -6 -6
                lineToRelative(dx = -6.0f, dy = -6.0f)
                // l -2.8 2.8
                lineToRelative(dx = -2.8f, dy = 2.8f)
                // a 1 1 0 0 0 6 6z
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 6.0f,
                    dy1 = 6.0f,
                )
                close()
                // m 7 -8
                moveToRelative(dx = 7.0f, dy = -8.0f)
                // l 2.32 0.77
                lineToRelative(dx = 2.32f, dy = 0.77f)
                // A 1 1 0 0 1 22 11.72
                arcTo(
                    horizontalEllipseRadius = 1.0f,
                    verticalEllipseRadius = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 22.0f,
                    y1 = 11.72f,
                )
                // v 2.54
                verticalLineToRelative(dy = 2.54f)
                // a 1 1 0 0 1 -0.71 0.95
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -0.71f,
                    dy1 = 0.95f,
                )
                // L 12 18
                lineTo(x = 12.0f, y = 18.0f)
                // m -8.8 -3.2
                moveToRelative(dx = -8.8f, dy = -3.2f)
                // l 6 6
                lineToRelative(dx = 6.0f, dy = 6.0f)
                // M 6 12
                moveTo(x = 6.0f, y = 12.0f)
                // l 2.79 -9.29
                lineToRelative(dx = 2.79f, dy = -9.29f)
                // A 1 1 0 0 1 9.74 2
                arcTo(
                    horizontalEllipseRadius = 1.0f,
                    verticalEllipseRadius = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 9.74f,
                    y1 = 2.0f,
                )
                // h 2.54
                horizontalLineToRelative(dx = 2.54f)
                // a 1 1 0 0 1 0.95 0.68
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.95f,
                    dy1 = 0.68f,
                )
                // L 14 5
                lineTo(x = 14.0f, y = 5.0f)
            }
            // m8 14 6 -9 h4 a1 1 0 0 1 1 1 v4 l-9 6
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 8 14
                moveTo(x = 8.0f, y = 14.0f)
                // l 6 -9
                lineToRelative(dx = 6.0f, dy = -9.0f)
                // h 4
                horizontalLineToRelative(dx = 4.0f)
                // a 1 1 0 0 1 1 1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.0f,
                    dy1 = 1.0f,
                )
                // v 4
                verticalLineToRelative(dy = 4.0f)
                // l -9 6
                lineToRelative(dx = -9.0f, dy = 6.0f)
            }
        }.build().also { _shuttlecock = it }
    }

@Suppress("ObjectPropertyName")
private var _shuttlecock: ImageVector? = null
