package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.PersonHeight: ImageVector
    get() {
        val current = _personHeight
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.PersonHeight",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m11 21 -.58 -1.73 A27 27 0 0 0 8 14 a27 27 0 0 0 -2.42 5.27 L5 21 m16 -9 h-4 m4 4 h-2 m2 4 h-4 m4 -16 h-4 m4 4 h-2 M3 13 s2.42 -5 5 -5 5 5 5 5 M8 8 v6
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 11 21
                moveTo(x = 11.0f, y = 21.0f)
                // l -0.58 -1.73
                lineToRelative(dx = -0.58f, dy = -1.73f)
                // A 27 27 0 0 0 8 14
                arcTo(
                    horizontalEllipseRadius = 27.0f,
                    verticalEllipseRadius = 27.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 8.0f,
                    y1 = 14.0f,
                )
                // a 27 27 0 0 0 -2.42 5.27
                arcToRelative(
                    a = 27.0f,
                    b = 27.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -2.42f,
                    dy1 = 5.27f,
                )
                // L 5 21
                lineTo(x = 5.0f, y = 21.0f)
                // m 16 -9
                moveToRelative(dx = 16.0f, dy = -9.0f)
                // h -4
                horizontalLineToRelative(dx = -4.0f)
                // m 4 4
                moveToRelative(dx = 4.0f, dy = 4.0f)
                // h -2
                horizontalLineToRelative(dx = -2.0f)
                // m 2 4
                moveToRelative(dx = 2.0f, dy = 4.0f)
                // h -4
                horizontalLineToRelative(dx = -4.0f)
                // m 4 -16
                moveToRelative(dx = 4.0f, dy = -16.0f)
                // h -4
                horizontalLineToRelative(dx = -4.0f)
                // m 4 4
                moveToRelative(dx = 4.0f, dy = 4.0f)
                // h -2
                horizontalLineToRelative(dx = -2.0f)
                // M 3 13
                moveTo(x = 3.0f, y = 13.0f)
                // s 2.42 -5 5 -5
                reflectiveCurveToRelative(
                    dx1 = 2.42f,
                    dy1 = -5.0f,
                    dx2 = 5.0f,
                    dy2 = -5.0f,
                )
                // s 5 5 5 5
                reflectiveCurveToRelative(
                    dx1 = 5.0f,
                    dy1 = 5.0f,
                    dx2 = 5.0f,
                    dy2 = 5.0f,
                )
                // M 8 8
                moveTo(x = 8.0f, y = 8.0f)
                // v 6
                verticalLineToRelative(dy = 6.0f)
            }
            // <circle cx="8.0" cy="4.0" radius="1.0" fill="#000" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                fill = SolidColor(Color(0xFF000000)),
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 8 4
                moveTo(x = 8.0f, y = 4.0f)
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
        }.build().also { _personHeight = it }
    }

@Suppress("ObjectPropertyName")
private var _personHeight: ImageVector? = null
