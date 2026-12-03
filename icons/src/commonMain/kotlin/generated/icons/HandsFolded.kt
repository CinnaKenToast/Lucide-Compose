package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.HandsFolded: ImageVector
    get() {
        val current = _handsFolded
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.HandsFolded",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12 14 V4 a2 2 0 0 0 -4 0 v3 c0 1.5 -1 3 -1 4 v1 c0 1 -.67 1.67 -1 2 l-3.5 3.5 M12 4 a2 2 0 0 1 4 0 v3 c0 1.5 1 3 1 4 v1 c0 1 .67 1.67 1 2 l3.5 3.5 m-4 4 -4.33 -4.33 A4 4 0 0 1 12 14.34 a4 4 0 0 1 -1.17 2.83 L6.5 21.5 M2 17 l5 5 m15 -5 -5 5
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 14
                moveTo(x = 12.0f, y = 14.0f)
                // V 4
                verticalLineTo(y = 4.0f)
                // a 2 2 0 0 0 -4 0
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -4.0f,
                    dy1 = 0.0f,
                )
                // v 3
                verticalLineToRelative(dy = 3.0f)
                // c 0 1.5 -1 3 -1 4
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = 1.5f,
                    dx2 = -1.0f,
                    dy2 = 3.0f,
                    dx3 = -1.0f,
                    dy3 = 4.0f,
                )
                // v 1
                verticalLineToRelative(dy = 1.0f)
                // c 0 1 -0.67 1.67 -1 2
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = 1.0f,
                    dx2 = -0.67f,
                    dy2 = 1.67f,
                    dx3 = -1.0f,
                    dy3 = 2.0f,
                )
                // l -3.5 3.5
                lineToRelative(dx = -3.5f, dy = 3.5f)
                // M 12 4
                moveTo(x = 12.0f, y = 4.0f)
                // a 2 2 0 0 1 4 0
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 4.0f,
                    dy1 = 0.0f,
                )
                // v 3
                verticalLineToRelative(dy = 3.0f)
                // c 0 1.5 1 3 1 4
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = 1.5f,
                    dx2 = 1.0f,
                    dy2 = 3.0f,
                    dx3 = 1.0f,
                    dy3 = 4.0f,
                )
                // v 1
                verticalLineToRelative(dy = 1.0f)
                // c 0 1 0.67 1.67 1 2
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = 1.0f,
                    dx2 = 0.67f,
                    dy2 = 1.67f,
                    dx3 = 1.0f,
                    dy3 = 2.0f,
                )
                // l 3.5 3.5
                lineToRelative(dx = 3.5f, dy = 3.5f)
                // m -4 4
                moveToRelative(dx = -4.0f, dy = 4.0f)
                // l -4.33 -4.33
                lineToRelative(dx = -4.33f, dy = -4.33f)
                // A 4 4 0 0 1 12 14.34
                arcTo(
                    horizontalEllipseRadius = 4.0f,
                    verticalEllipseRadius = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 12.0f,
                    y1 = 14.34f,
                )
                // a 4 4 0 0 1 -1.17 2.83
                arcToRelative(
                    a = 4.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.17f,
                    dy1 = 2.83f,
                )
                // L 6.5 21.5
                lineTo(x = 6.5f, y = 21.5f)
                // M 2 17
                moveTo(x = 2.0f, y = 17.0f)
                // l 5 5
                lineToRelative(dx = 5.0f, dy = 5.0f)
                // m 15 -5
                moveToRelative(dx = 15.0f, dy = -5.0f)
                // l -5 5
                lineToRelative(dx = -5.0f, dy = 5.0f)
            }
        }.build().also { _handsFolded = it }
    }

@Suppress("ObjectPropertyName")
private var _handsFolded: ImageVector? = null
