package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Superscript: ImageVector
    get() {
        val current = _superscript
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Superscript",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M13 17 3 7 m18 3 h-3.5 A.5 .5 0 0 1 17 9.5 c0 -2.68 4 -2.93 4 -5.5 a2 2 0 0 0 -2 -2 2.5 2.5 0 0 0 -2 1 M3 17 13 7
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 13 17
                moveTo(x = 13.0f, y = 17.0f)
                // L 3 7
                lineTo(x = 3.0f, y = 7.0f)
                // m 18 3
                moveToRelative(dx = 18.0f, dy = 3.0f)
                // h -3.5
                horizontalLineToRelative(dx = -3.5f)
                // A 0.5 0.5 0 0 1 17 9.5
                arcTo(
                    horizontalEllipseRadius = 0.5f,
                    verticalEllipseRadius = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 17.0f,
                    y1 = 9.5f,
                )
                // c 0 -2.68 4 -2.93 4 -5.5
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = -2.68f,
                    dx2 = 4.0f,
                    dy2 = -2.93f,
                    dx3 = 4.0f,
                    dy3 = -5.5f,
                )
                // a 2 2 0 0 0 -2 -2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -2.0f,
                    dy1 = -2.0f,
                )
                // a 2.5 2.5 0 0 0 -2 1
                arcToRelative(
                    a = 2.5f,
                    b = 2.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -2.0f,
                    dy1 = 1.0f,
                )
                // M 3 17
                moveTo(x = 3.0f, y = 17.0f)
                // L 13 7
                lineTo(x = 13.0f, y = 7.0f)
            }
        }.build().also { _superscript = it }
    }

@Suppress("ObjectPropertyName")
private var _superscript: ImageVector? = null
