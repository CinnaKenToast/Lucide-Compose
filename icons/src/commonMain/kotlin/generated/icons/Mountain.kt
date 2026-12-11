package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Mountain: ImageVector
    get() {
        val current = _mountain
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Mountain",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M9.9 2.55 a1 1 0 0 0 -1.78 -.02 L8.06 2.67 l-6 17 A1 1 0 0 0 3 21 h18 a1 1 0 0 0 .94 -1.34 l-5 -14 a1 1 0 0 0 -1.72 -.3 l-1.2 2 a1 1 0 0 1 -1.75 -.07z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 9.9 2.55
                moveTo(x = 9.9f, y = 2.55f)
                // a 1 1 0 0 0 -1.78 -0.02
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.78f,
                    dy1 = -0.02f,
                )
                // L 8.06 2.67
                lineTo(x = 8.06f, y = 2.67f)
                // l -6 17
                lineToRelative(dx = -6.0f, dy = 17.0f)
                // A 1 1 0 0 0 3 21
                arcTo(
                    horizontalEllipseRadius = 1.0f,
                    verticalEllipseRadius = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 3.0f,
                    y1 = 21.0f,
                )
                // h 18
                horizontalLineToRelative(dx = 18.0f)
                // a 1 1 0 0 0 0.94 -1.34
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.94f,
                    dy1 = -1.34f,
                )
                // l -5 -14
                lineToRelative(dx = -5.0f, dy = -14.0f)
                // a 1 1 0 0 0 -1.72 -0.3
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.72f,
                    dy1 = -0.3f,
                )
                // l -1.2 2
                lineToRelative(dx = -1.2f, dy = 2.0f)
                // a 1 1 0 0 1 -1.75 -0.07z
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.75f,
                    dy1 = -0.07f,
                )
                close()
            }
        }.build().also { _mountain = it }
    }

@Suppress("ObjectPropertyName")
private var _mountain: ImageVector? = null
