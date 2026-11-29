package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Baseball: ImageVector
    get() {
        val current = _baseball
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Baseball",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // <circle cx="12.0" cy="12.0" radius="10.0" fill="none" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 12
                moveTo(x = 12.0f, y = 12.0f)
                // m -10 0
                moveToRelative(dx = -10.0f, dy = 0.0f)
                // a 10 10 0 1 1 20 0
                arcToRelative(
                    a = 10.0f,
                    b = 10.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 20.0f,
                    dy1 = 0.0f,
                )
                // a 10 10 0 1 1 -20 0z
                arcToRelative(
                    a = 10.0f,
                    b = 10.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -20.0f,
                    dy1 = 0.0f,
                )
                close()
            }
            // M2 12 A10 10 0 0 0 12 2 m10 10 a10 10 0 0 0 -10 10 M11.5 8.5 l-2 -2 m5 11 -2 -2 m5 -1 -2 -2 m-7 -1 -2 -2
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 2 12
                moveTo(x = 2.0f, y = 12.0f)
                // A 10 10 0 0 0 12 2
                arcTo(
                    horizontalEllipseRadius = 10.0f,
                    verticalEllipseRadius = 10.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 12.0f,
                    y1 = 2.0f,
                )
                // m 10 10
                moveToRelative(dx = 10.0f, dy = 10.0f)
                // a 10 10 0 0 0 -10 10
                arcToRelative(
                    a = 10.0f,
                    b = 10.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -10.0f,
                    dy1 = 10.0f,
                )
                // M 11.5 8.5
                moveTo(x = 11.5f, y = 8.5f)
                // l -2 -2
                lineToRelative(dx = -2.0f, dy = -2.0f)
                // m 5 11
                moveToRelative(dx = 5.0f, dy = 11.0f)
                // l -2 -2
                lineToRelative(dx = -2.0f, dy = -2.0f)
                // m 5 -1
                moveToRelative(dx = 5.0f, dy = -1.0f)
                // l -2 -2
                lineToRelative(dx = -2.0f, dy = -2.0f)
                // m -7 -1
                moveToRelative(dx = -7.0f, dy = -1.0f)
                // l -2 -2
                lineToRelative(dx = -2.0f, dy = -2.0f)
            }
        }.build().also { _baseball = it }
    }

@Suppress("ObjectPropertyName")
private var _baseball: ImageVector? = null
