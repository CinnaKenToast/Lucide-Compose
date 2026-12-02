package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.DisplayPort: ImageVector
    get() {
        val current = _displayPort
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.DisplayPort",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M2 12.17 a2 2 0 0 0 .59 1.42 m.12 .12 1.59 1.58 m.11 .12 A2 2 0 0 0 5.83 16 M6 16 h15 a1 1 0 0 0 1 -1 V9 a1 1 0 0 0 -1 -1 H3 a1 1 0 0 0 -1 1 v3 m5 0 h10
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 2 12.17
                moveTo(x = 2.0f, y = 12.17f)
                // a 2 2 0 0 0 0.59 1.42
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.59f,
                    dy1 = 1.42f,
                )
                // m 0.12 0.12
                moveToRelative(dx = 0.12f, dy = 0.12f)
                // l 1.59 1.58
                lineToRelative(dx = 1.59f, dy = 1.58f)
                // m 0.11 0.12
                moveToRelative(dx = 0.11f, dy = 0.12f)
                // A 2 2 0 0 0 5.83 16
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 5.83f,
                    y1 = 16.0f,
                )
                // M 6 16
                moveTo(x = 6.0f, y = 16.0f)
                // h 15
                horizontalLineToRelative(dx = 15.0f)
                // a 1 1 0 0 0 1 -1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.0f,
                    dy1 = -1.0f,
                )
                // V 9
                verticalLineTo(y = 9.0f)
                // a 1 1 0 0 0 -1 -1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.0f,
                    dy1 = -1.0f,
                )
                // H 3
                horizontalLineTo(x = 3.0f)
                // a 1 1 0 0 0 -1 1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.0f,
                    dy1 = 1.0f,
                )
                // v 3
                verticalLineToRelative(dy = 3.0f)
                // m 5 0
                moveToRelative(dx = 5.0f, dy = 0.0f)
                // h 10
                horizontalLineToRelative(dx = 10.0f)
            }
        }.build().also { _displayPort = it }
    }

@Suppress("ObjectPropertyName")
private var _displayPort: ImageVector? = null
