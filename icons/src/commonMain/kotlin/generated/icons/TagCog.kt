package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.TagCog: ImageVector
    get() {
        val current = _tagCog
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.TagCog",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m15.23 11.85 -.93 -.38 m.93 2.67 -.93 .39 m1.2 -9.03 -2.91 -2.91 A2 2 0 0 0 11.17 2 H4 a2 2 0 0 0 -2 2 v7.17 a2 2 0 0 0 .59 1.42 l8.7 8.7 a2.43 2.43 0 0 0 3.42 0 l.79 -.79 m.97 -11.2 .38 .92 m0 5.55 -.38 .92 m2.68 -6.47 .38 -.92 m0 7.4 -.38 -.93 m1.62 -3.92 .93 -.38 m-.93 2.67 .93 .39
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 15.23 11.85
                moveTo(x = 15.23f, y = 11.85f)
                // l -0.93 -0.38
                lineToRelative(dx = -0.93f, dy = -0.38f)
                // m 0.93 2.67
                moveToRelative(dx = 0.93f, dy = 2.67f)
                // l -0.93 0.39
                lineToRelative(dx = -0.93f, dy = 0.39f)
                // m 1.2 -9.03
                moveToRelative(dx = 1.2f, dy = -9.03f)
                // l -2.91 -2.91
                lineToRelative(dx = -2.91f, dy = -2.91f)
                // A 2 2 0 0 0 11.17 2
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 11.17f,
                    y1 = 2.0f,
                )
                // H 4
                horizontalLineTo(x = 4.0f)
                // a 2 2 0 0 0 -2 2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -2.0f,
                    dy1 = 2.0f,
                )
                // v 7.17
                verticalLineToRelative(dy = 7.17f)
                // a 2 2 0 0 0 0.59 1.42
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.59f,
                    dy1 = 1.42f,
                )
                // l 8.7 8.7
                lineToRelative(dx = 8.7f, dy = 8.7f)
                // a 2.43 2.43 0 0 0 3.42 0
                arcToRelative(
                    a = 2.43f,
                    b = 2.43f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 3.42f,
                    dy1 = 0.0f,
                )
                // l 0.79 -0.79
                lineToRelative(dx = 0.79f, dy = -0.79f)
                // m 0.97 -11.2
                moveToRelative(dx = 0.97f, dy = -11.2f)
                // l 0.38 0.92
                lineToRelative(dx = 0.38f, dy = 0.92f)
                // m 0 5.55
                moveToRelative(dx = 0.0f, dy = 5.55f)
                // l -0.38 0.92
                lineToRelative(dx = -0.38f, dy = 0.92f)
                // m 2.68 -6.47
                moveToRelative(dx = 2.68f, dy = -6.47f)
                // l 0.38 -0.92
                lineToRelative(dx = 0.38f, dy = -0.92f)
                // m 0 7.4
                moveToRelative(dx = 0.0f, dy = 7.4f)
                // l -0.38 -0.93
                lineToRelative(dx = -0.38f, dy = -0.93f)
                // m 1.62 -3.92
                moveToRelative(dx = 1.62f, dy = -3.92f)
                // l 0.93 -0.38
                lineToRelative(dx = 0.93f, dy = -0.38f)
                // m -0.93 2.67
                moveToRelative(dx = -0.93f, dy = 2.67f)
                // l 0.93 0.39
                lineToRelative(dx = 0.93f, dy = 0.39f)
            }
            // <circle cx="17.998" cy="12.996" radius="3.0" fill="none" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 17.998 12.996
                moveTo(x = 17.998f, y = 12.996f)
                // m -3 0
                moveToRelative(dx = -3.0f, dy = 0.0f)
                // a 3 3 0 1 1 6 0
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 6.0f,
                    dy1 = 0.0f,
                )
                // a 3 3 0 1 1 -6 0z
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -6.0f,
                    dy1 = 0.0f,
                )
                close()
            }
            // <circle cx="7.5" cy="7.5" radius="0.5" fill="#000" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                fill = SolidColor(Color(0xFF000000)),
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 7.5 7.5
                moveTo(x = 7.5f, y = 7.5f)
                // m -0.5 0
                moveToRelative(dx = -0.5f, dy = 0.0f)
                // a 0.5 0.5 0 1 1 1 0
                arcToRelative(
                    a = 0.5f,
                    b = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 1.0f,
                    dy1 = 0.0f,
                )
                // a 0.5 0.5 0 1 1 -1 0z
                arcToRelative(
                    a = 0.5f,
                    b = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -1.0f,
                    dy1 = 0.0f,
                )
                close()
            }
        }.build().also { _tagCog = it }
    }

@Suppress("ObjectPropertyName")
private var _tagCog: ImageVector? = null
