package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.LinkBroken: ImageVector
    get() {
        val current = _linkBroken
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.LinkBroken",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m11 6 1.5 -1.5 a5 5 0 0 1 8.41 3.51 5 5 0 0 1 -1.41 3.49 L18 13 m-5 5 -1.5 1.5 a5 5 0 0 1 -8.41 -3.51 A5 5 0 0 1 4.5 12.5 L6 11 m11 9 v2 M2 7 h2 m16 10 h2 M7 2 v2
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 11 6
                moveTo(x = 11.0f, y = 6.0f)
                // l 1.5 -1.5
                lineToRelative(dx = 1.5f, dy = -1.5f)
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
                // L 18 13
                lineTo(x = 18.0f, y = 13.0f)
                // m -5 5
                moveToRelative(dx = -5.0f, dy = 5.0f)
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
                // m 11 9
                moveToRelative(dx = 11.0f, dy = 9.0f)
                // v 2
                verticalLineToRelative(dy = 2.0f)
                // M 2 7
                moveTo(x = 2.0f, y = 7.0f)
                // h 2
                horizontalLineToRelative(dx = 2.0f)
                // m 16 10
                moveToRelative(dx = 16.0f, dy = 10.0f)
                // h 2
                horizontalLineToRelative(dx = 2.0f)
                // M 7 2
                moveTo(x = 7.0f, y = 2.0f)
                // v 2
                verticalLineToRelative(dy = 2.0f)
            }
        }.build().also { _linkBroken = it }
    }

@Suppress("ObjectPropertyName")
private var _linkBroken: ImageVector? = null
