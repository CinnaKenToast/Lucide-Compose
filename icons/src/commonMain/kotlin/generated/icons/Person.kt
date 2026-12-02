package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Person: ImageVector
    get() {
        val current = _person
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Person",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12 8 v6 m3 7 -.58 -1.73 A27 27 0 0 0 12 14 a27 27 0 0 0 -2.42 5.27 L9 21 m-2 -8 s2.42 -5 5 -5 5 5 5 5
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
                // m 3 7
                moveToRelative(dx = 3.0f, dy = 7.0f)
                // l -0.58 -1.73
                lineToRelative(dx = -0.58f, dy = -1.73f)
                // A 27 27 0 0 0 12 14
                arcTo(
                    horizontalEllipseRadius = 27.0f,
                    verticalEllipseRadius = 27.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 12.0f,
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
                // L 9 21
                lineTo(x = 9.0f, y = 21.0f)
                // m -2 -8
                moveToRelative(dx = -2.0f, dy = -8.0f)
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
        }.build().also { _person = it }
    }

@Suppress("ObjectPropertyName")
private var _person: ImageVector? = null
