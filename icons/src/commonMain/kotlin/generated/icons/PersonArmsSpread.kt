package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.PersonArmsSpread: ImageVector
    get() {
        val current = _personArmsSpread
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.PersonArmsSpread",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12 8 v6 m4 7 -.59 -1.27 A33 33 0 0 0 12 14 a33 33 0 0 0 -3.41 5.73 L8 21 M5 6 s3.5 2 7 2 7 -2 7 -2
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 8
                moveTo(x = 12.0f, y = 8.0f)
                // v 6
                verticalLineToRelative(dy = 6.0f)
                // m 4 7
                moveToRelative(dx = 4.0f, dy = 7.0f)
                // l -0.59 -1.27
                lineToRelative(dx = -0.59f, dy = -1.27f)
                // A 33 33 0 0 0 12 14
                arcTo(
                    horizontalEllipseRadius = 33.0f,
                    verticalEllipseRadius = 33.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 12.0f,
                    y1 = 14.0f,
                )
                // a 33 33 0 0 0 -3.41 5.73
                arcToRelative(
                    a = 33.0f,
                    b = 33.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -3.41f,
                    dy1 = 5.73f,
                )
                // L 8 21
                lineTo(x = 8.0f, y = 21.0f)
                // M 5 6
                moveTo(x = 5.0f, y = 6.0f)
                // s 3.5 2 7 2
                reflectiveCurveToRelative(
                    dx1 = 3.5f,
                    dy1 = 2.0f,
                    dx2 = 7.0f,
                    dy2 = 2.0f,
                )
                // s 7 -2 7 -2
                reflectiveCurveToRelative(
                    dx1 = 7.0f,
                    dy1 = -2.0f,
                    dx2 = 7.0f,
                    dy2 = -2.0f,
                )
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
        }.build().also { _personArmsSpread = it }
    }

@Suppress("ObjectPropertyName")
private var _personArmsSpread: ImageVector? = null
