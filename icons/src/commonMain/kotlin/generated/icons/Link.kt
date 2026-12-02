package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Link: ImageVector
    get() {
        val current = _link
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Link",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m11 6 1.5 -1.5 a5 5 0 0 1 8.41 3.51 5 5 0 0 1 -1.41 3.49 L18 13 m-5 5 -1.5 1.5 a5 5 0 0 1 -8.41 -3.51 A5 5 0 0 1 4.5 12.5 L6 11 m3 4 6 -6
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
                // m 3 4
                moveToRelative(dx = 3.0f, dy = 4.0f)
                // l 6 -6
                lineToRelative(dx = 6.0f, dy = -6.0f)
            }
        }.build().also { _link = it }
    }

@Suppress("ObjectPropertyName")
private var _link: ImageVector? = null
