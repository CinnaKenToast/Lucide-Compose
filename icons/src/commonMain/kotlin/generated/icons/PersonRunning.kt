package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.PersonRunning: ImageVector
    get() {
        val current = _personRunning
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.PersonRunning",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M14 21 v-3.6 a2 2 0 0 0 -.86 -1.64 l-1.88 -1.31 a2 2 0 0 1 -.74 -2.32 L12 8
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 14 21
                moveTo(x = 14.0f, y = 21.0f)
                // v -3.6
                verticalLineToRelative(dy = -3.6f)
                // a 2 2 0 0 0 -0.86 -1.64
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -0.86f,
                    dy1 = -1.64f,
                )
                // l -1.88 -1.31
                lineToRelative(dx = -1.88f, dy = -1.31f)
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
                // L 12 8
                lineTo(x = 12.0f, y = 8.0f)
            }
            // M19 11 h-2.17 a1 1 0 0 1 -.84 -.45 L14.9 8.9 A2 2 0 0 0 13.23 8 H9.6 A2 2 0 0 0 8.1 8.66 L6 11 m-2 8 h2.35 a2 2 0 0 0 1.73 -.99 l.58 -.99
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 19 11
                moveTo(x = 19.0f, y = 11.0f)
                // h -2.17
                horizontalLineToRelative(dx = -2.17f)
                // a 1 1 0 0 1 -0.84 -0.45
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -0.84f,
                    dy1 = -0.45f,
                )
                // L 14.9 8.9
                lineTo(x = 14.9f, y = 8.9f)
                // A 2 2 0 0 0 13.23 8
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 13.23f,
                    y1 = 8.0f,
                )
                // H 9.6
                horizontalLineTo(x = 9.6f)
                // A 2 2 0 0 0 8.1 8.66
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 8.1f,
                    y1 = 8.66f,
                )
                // L 6 11
                lineTo(x = 6.0f, y = 11.0f)
                // m -2 8
                moveToRelative(dx = -2.0f, dy = 8.0f)
                // h 2.35
                horizontalLineToRelative(dx = 2.35f)
                // a 2 2 0 0 0 1.73 -0.99
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.73f,
                    dy1 = -0.99f,
                )
                // l 0.58 -0.99
                lineToRelative(dx = 0.58f, dy = -0.99f)
            }
            // <circle cx="13.0" cy="4.0" radius="1.0" fill="#000" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                fill = SolidColor(Color(0xFF000000)),
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 13 4
                moveTo(x = 13.0f, y = 4.0f)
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
        }.build().also { _personRunning = it }
    }

@Suppress("ObjectPropertyName")
private var _personRunning: ImageVector? = null
