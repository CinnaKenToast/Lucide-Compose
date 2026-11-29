package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.IceSkate: ImageVector
    get() {
        val current = _iceSkate
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.IceSkate",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12 3 6.45 4.59 A2 2 0 0 0 5 6.5 V16 a2 2 0 0 0 2 2 h10 a2 2 0 0 0 2 -2 3 3 0 0 0 -1.8 -2.8 L12 11 l-3 1 m3 -10 v9 m0 -4 L9 8 m7 10 v4 M3 22 h14 c2.1 0 3.9 -1.1 5 -2.7 M8 18 v4
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 3
                moveTo(x = 12.0f, y = 3.0f)
                // L 6.45 4.59
                lineTo(x = 6.45f, y = 4.59f)
                // A 2 2 0 0 0 5 6.5
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 5.0f,
                    y1 = 6.5f,
                )
                // V 16
                verticalLineTo(y = 16.0f)
                // a 2 2 0 0 0 2 2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 2.0f,
                    dy1 = 2.0f,
                )
                // h 10
                horizontalLineToRelative(dx = 10.0f)
                // a 2 2 0 0 0 2 -2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 2.0f,
                    dy1 = -2.0f,
                )
                // a 3 3 0 0 0 -1.8 -2.8
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.8f,
                    dy1 = -2.8f,
                )
                // L 12 11
                lineTo(x = 12.0f, y = 11.0f)
                // l -3 1
                lineToRelative(dx = -3.0f, dy = 1.0f)
                // m 3 -10
                moveToRelative(dx = 3.0f, dy = -10.0f)
                // v 9
                verticalLineToRelative(dy = 9.0f)
                // m 0 -4
                moveToRelative(dx = 0.0f, dy = -4.0f)
                // L 9 8
                lineTo(x = 9.0f, y = 8.0f)
                // m 7 10
                moveToRelative(dx = 7.0f, dy = 10.0f)
                // v 4
                verticalLineToRelative(dy = 4.0f)
                // M 3 22
                moveTo(x = 3.0f, y = 22.0f)
                // h 14
                horizontalLineToRelative(dx = 14.0f)
                // c 2.1 0 3.9 -1.1 5 -2.7
                curveToRelative(
                    dx1 = 2.1f,
                    dy1 = 0.0f,
                    dx2 = 3.9f,
                    dy2 = -1.1f,
                    dx3 = 5.0f,
                    dy3 = -2.7f,
                )
                // M 8 18
                moveTo(x = 8.0f, y = 18.0f)
                // v 4
                verticalLineToRelative(dy = 4.0f)
            }
        }.build().also { _iceSkate = it }
    }

@Suppress("ObjectPropertyName")
private var _iceSkate: ImageVector? = null
