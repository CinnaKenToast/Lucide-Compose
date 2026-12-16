package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.HammerBallPeen: ImageVector
    get() {
        val current = _hammerBallPeen
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.HammerBallPeen",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m13 14 -3 -3 m8 4 4 -4 m-.5 .5 -2.2 -2.2 A1 1 0 0 1 19 8.58 V8 a4 4 0 0 0 -4 -4 h-.59 a1 1 0 0 1 -.7 -.3 l-1.09 -1.08 a1 1 0 1 0 -3 3 l1.09 1.09 A1 1 0 0 1 11 7.4 V9.6 a1 1 0 0 1 -.3 .7 l-8.08 8.09 a1 1 0 0 0 3 3 l9.03 -9.03 a1.2 1.2 0 0 1 1.7 0 l2.15 2.15
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 13 14
                moveTo(x = 13.0f, y = 14.0f)
                // l -3 -3
                lineToRelative(dx = -3.0f, dy = -3.0f)
                // m 8 4
                moveToRelative(dx = 8.0f, dy = 4.0f)
                // l 4 -4
                lineToRelative(dx = 4.0f, dy = -4.0f)
                // m -0.5 0.5
                moveToRelative(dx = -0.5f, dy = 0.5f)
                // l -2.2 -2.2
                lineToRelative(dx = -2.2f, dy = -2.2f)
                // A 1 1 0 0 1 19 8.58
                arcTo(
                    horizontalEllipseRadius = 1.0f,
                    verticalEllipseRadius = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 19.0f,
                    y1 = 8.58f,
                )
                // V 8
                verticalLineTo(y = 8.0f)
                // a 4 4 0 0 0 -4 -4
                arcToRelative(
                    a = 4.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -4.0f,
                    dy1 = -4.0f,
                )
                // h -0.59
                horizontalLineToRelative(dx = -0.59f)
                // a 1 1 0 0 1 -0.7 -0.3
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -0.7f,
                    dy1 = -0.3f,
                )
                // l -1.09 -1.08
                lineToRelative(dx = -1.09f, dy = -1.08f)
                // a 1 1 0 1 0 -3 3
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = false,
                    dx1 = -3.0f,
                    dy1 = 3.0f,
                )
                // l 1.09 1.09
                lineToRelative(dx = 1.09f, dy = 1.09f)
                // A 1 1 0 0 1 11 7.4
                arcTo(
                    horizontalEllipseRadius = 1.0f,
                    verticalEllipseRadius = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 11.0f,
                    y1 = 7.4f,
                )
                // V 9.6
                verticalLineTo(y = 9.6f)
                // a 1 1 0 0 1 -0.3 0.7
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -0.3f,
                    dy1 = 0.7f,
                )
                // l -8.08 8.09
                lineToRelative(dx = -8.08f, dy = 8.09f)
                // a 1 1 0 0 0 3 3
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 3.0f,
                    dy1 = 3.0f,
                )
                // l 9.03 -9.03
                lineToRelative(dx = 9.03f, dy = -9.03f)
                // a 1.2 1.2 0 0 1 1.7 0
                arcToRelative(
                    a = 1.2f,
                    b = 1.2f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.7f,
                    dy1 = 0.0f,
                )
                // l 2.15 2.15
                lineToRelative(dx = 2.15f, dy = 2.15f)
            }
        }.build().also { _hammerBallPeen = it }
    }

@Suppress("ObjectPropertyName")
private var _hammerBallPeen: ImageVector? = null
