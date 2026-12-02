package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.PersonEllipse: ImageVector
    get() {
        val current = _personEllipse
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.PersonEllipse",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12 7 v5.08 M14 18 l-.1 -.68 a14 14 0 0 0 -1.9 -5.24 14 14 0 0 0 -1.9 5.24 L10 18
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 7
                moveTo(x = 12.0f, y = 7.0f)
                // v 5.08
                verticalLineToRelative(dy = 5.08f)
                // M 14 18
                moveTo(x = 14.0f, y = 18.0f)
                // l -0.1 -0.68
                lineToRelative(dx = -0.1f, dy = -0.68f)
                // a 14 14 0 0 0 -1.9 -5.24
                arcToRelative(
                    a = 14.0f,
                    b = 14.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.9f,
                    dy1 = -5.24f,
                )
                // a 14 14 0 0 0 -1.9 5.24
                arcToRelative(
                    a = 14.0f,
                    b = 14.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.9f,
                    dy1 = 5.24f,
                )
                // L 10 18
                lineTo(x = 10.0f, y = 18.0f)
            }
            // M6.43 14.68 C3.76 15.4 2 16.62 2 18 c0 2.21 4.48 4 10 4 s10 -1.79 10 -4 c0 -1.38 -1.76 -2.6 -4.43 -3.32 M8 11 s1.93 -4 4 -4 4 4 4 4
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 6.43 14.68
                moveTo(x = 6.43f, y = 14.68f)
                // C 3.76 15.4 2 16.62 2 18
                curveTo(
                    x1 = 3.76f,
                    y1 = 15.4f,
                    x2 = 2.0f,
                    y2 = 16.62f,
                    x3 = 2.0f,
                    y3 = 18.0f,
                )
                // c 0 2.21 4.48 4 10 4
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = 2.21f,
                    dx2 = 4.48f,
                    dy2 = 4.0f,
                    dx3 = 10.0f,
                    dy3 = 4.0f,
                )
                // s 10 -1.79 10 -4
                reflectiveCurveToRelative(
                    dx1 = 10.0f,
                    dy1 = -1.79f,
                    dx2 = 10.0f,
                    dy2 = -4.0f,
                )
                // c 0 -1.38 -1.76 -2.6 -4.43 -3.32
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = -1.38f,
                    dx2 = -1.76f,
                    dy2 = -2.6f,
                    dx3 = -4.43f,
                    dy3 = -3.32f,
                )
                // M 8 11
                moveTo(x = 8.0f, y = 11.0f)
                // s 1.93 -4 4 -4
                reflectiveCurveToRelative(
                    dx1 = 1.93f,
                    dy1 = -4.0f,
                    dx2 = 4.0f,
                    dy2 = -4.0f,
                )
                // s 4 4 4 4
                reflectiveCurveToRelative(
                    dx1 = 4.0f,
                    dy1 = 4.0f,
                    dx2 = 4.0f,
                    dy2 = 4.0f,
                )
            }
            // <circle cx="12.0" cy="3.0" radius="1.0" fill="#000" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                fill = SolidColor(Color(0xFF000000)),
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 3
                moveTo(x = 12.0f, y = 3.0f)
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
        }.build().also { _personEllipse = it }
    }

@Suppress("ObjectPropertyName")
private var _personEllipse: ImageVector? = null
