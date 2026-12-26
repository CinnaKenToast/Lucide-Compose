package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.CarZap: ImageVector
    get() {
        val current = _carZap
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.CarZap",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m13 2 -3 5 h4 l-3 5 m8 5 h2 a1 1 0 0 0 1 -1 v-3 a2 2 0 0 0 -1.5 -1.9 97 97 0 0 0 -3.74 -.93 M6 7 H5 C4.4 7 3.9 7.4 3.6 7.9 l-1.4 2.9 A4 4 0 0 0 2 12 v4 a1 1 0 0 0 1 1 h2 m4 0 h6
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 13 2
                moveTo(x = 13.0f, y = 2.0f)
                // l -3 5
                lineToRelative(dx = -3.0f, dy = 5.0f)
                // h 4
                horizontalLineToRelative(dx = 4.0f)
                // l -3 5
                lineToRelative(dx = -3.0f, dy = 5.0f)
                // m 8 5
                moveToRelative(dx = 8.0f, dy = 5.0f)
                // h 2
                horizontalLineToRelative(dx = 2.0f)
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
                // v -3
                verticalLineToRelative(dy = -3.0f)
                // a 2 2 0 0 0 -1.5 -1.9
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.5f,
                    dy1 = -1.9f,
                )
                // a 97 97 0 0 0 -3.74 -0.93
                arcToRelative(
                    a = 97.0f,
                    b = 97.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -3.74f,
                    dy1 = -0.93f,
                )
                // M 6 7
                moveTo(x = 6.0f, y = 7.0f)
                // H 5
                horizontalLineTo(x = 5.0f)
                // C 4.4 7 3.9 7.4 3.6 7.9
                curveTo(
                    x1 = 4.4f,
                    y1 = 7.0f,
                    x2 = 3.9f,
                    y2 = 7.4f,
                    x3 = 3.6f,
                    y3 = 7.9f,
                )
                // l -1.4 2.9
                lineToRelative(dx = -1.4f, dy = 2.9f)
                // A 4 4 0 0 0 2 12
                arcTo(
                    horizontalEllipseRadius = 4.0f,
                    verticalEllipseRadius = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 2.0f,
                    y1 = 12.0f,
                )
                // v 4
                verticalLineToRelative(dy = 4.0f)
                // a 1 1 0 0 0 1 1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.0f,
                    dy1 = 1.0f,
                )
                // h 2
                horizontalLineToRelative(dx = 2.0f)
                // m 4 0
                moveToRelative(dx = 4.0f, dy = 0.0f)
                // h 6
                horizontalLineToRelative(dx = 6.0f)
            }
            // <circle cx="17.0" cy="17.0" radius="2.0" fill="none" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 17 17
                moveTo(x = 17.0f, y = 17.0f)
                // m -2 0
                moveToRelative(dx = -2.0f, dy = 0.0f)
                // a 2 2 0 1 1 4 0
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 4.0f,
                    dy1 = 0.0f,
                )
                // a 2 2 0 1 1 -4 0z
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -4.0f,
                    dy1 = 0.0f,
                )
                close()
            }
            // <circle cx="7.0" cy="17.0" radius="2.0" fill="none" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 7 17
                moveTo(x = 7.0f, y = 17.0f)
                // m -2 0
                moveToRelative(dx = -2.0f, dy = 0.0f)
                // a 2 2 0 1 1 4 0
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 4.0f,
                    dy1 = 0.0f,
                )
                // a 2 2 0 1 1 -4 0z
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -4.0f,
                    dy1 = 0.0f,
                )
                close()
            }
        }.build().also { _carZap = it }
    }

@Suppress("ObjectPropertyName")
private var _carZap: ImageVector? = null
