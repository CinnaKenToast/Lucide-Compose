package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.PersonWalkingStick: ImageVector
    get() {
        val current = _personWalkingStick
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.PersonWalkingStick",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m15 21 -1.77 -4.12 a2 2 0 0 0 -.7 -.85 l-2.27 -1.58 a2 2 0 0 1 -.74 -2.32 L11 8 m8 13 v-9 M4 21 l2.43 -1.62 a2 2 0 0 0 .79 -1.03 l.44 -1.33
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 15 21
                moveTo(x = 15.0f, y = 21.0f)
                // l -1.77 -4.12
                lineToRelative(dx = -1.77f, dy = -4.12f)
                // a 2 2 0 0 0 -0.7 -0.85
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -0.7f,
                    dy1 = -0.85f,
                )
                // l -2.27 -1.58
                lineToRelative(dx = -2.27f, dy = -1.58f)
                // a 2 2 0 0 1 -0.74 -2.32
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -0.74f,
                    dy1 = -2.32f,
                )
                // L 11 8
                lineTo(x = 11.0f, y = 8.0f)
                // m 8 13
                moveToRelative(dx = 8.0f, dy = 13.0f)
                // v -9
                verticalLineToRelative(dy = -9.0f)
                // M 4 21
                moveTo(x = 4.0f, y = 21.0f)
                // l 2.43 -1.62
                lineToRelative(dx = 2.43f, dy = -1.62f)
                // a 2 2 0 0 0 0.79 -1.03
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.79f,
                    dy1 = -1.03f,
                )
                // l 0.44 -1.33
                lineToRelative(dx = 0.44f, dy = -1.33f)
            }
            // m5 12 1.16 -2.32 a2 2 0 0 1 1.05 -.96 l1.43 -.58 A2 2 0 0 1 9.38 8 h2.38 a2 2 0 0 1 1.8 1.1 l1.03 2.08 a2 2 0 0 0 1.3 1.04 L19 13
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 5 12
                moveTo(x = 5.0f, y = 12.0f)
                // l 1.16 -2.32
                lineToRelative(dx = 1.16f, dy = -2.32f)
                // a 2 2 0 0 1 1.05 -0.96
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.05f,
                    dy1 = -0.96f,
                )
                // l 1.43 -0.58
                lineToRelative(dx = 1.43f, dy = -0.58f)
                // A 2 2 0 0 1 9.38 8
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 9.38f,
                    y1 = 8.0f,
                )
                // h 2.38
                horizontalLineToRelative(dx = 2.38f)
                // a 2 2 0 0 1 1.8 1.1
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.8f,
                    dy1 = 1.1f,
                )
                // l 1.03 2.08
                lineToRelative(dx = 1.03f, dy = 2.08f)
                // a 2 2 0 0 0 1.3 1.04
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.3f,
                    dy1 = 1.04f,
                )
                // L 19 13
                lineTo(x = 19.0f, y = 13.0f)
            }
            // <circle cx="12.0" cy="4.0" radius="1.0" fill="#000" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                fill = SolidColor(Color(0xFF000000)),
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 4
                moveTo(x = 12.0f, y = 4.0f)
                // m -1 0
                moveToRelative(dx = -1.0f, dy = 0.0f)
                // a 1 1 0 1 1 2 0
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 2.0f,
                    dy1 = 0.0f,
                )
                // a 1 1 0 1 1 -2 0z
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -2.0f,
                    dy1 = 0.0f,
                )
                close()
            }
        }.build().also { _personWalkingStick = it }
    }

@Suppress("ObjectPropertyName")
private var _personWalkingStick: ImageVector? = null
