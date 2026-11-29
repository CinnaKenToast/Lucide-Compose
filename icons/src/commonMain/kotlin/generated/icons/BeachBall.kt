package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.BeachBall: ImageVector
    get() {
        val current = _beachBall
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.BeachBall",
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
            // M19.07 4.93 A10 4 135 0 0 4.93 19.07 10 4 135 0 0 19.07 4.93
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 19.07 4.93
                moveTo(x = 19.07f, y = 4.93f)
                // A 10 4 135 0 0 4.93 19.07
                arcTo(
                    horizontalEllipseRadius = 10.0f,
                    verticalEllipseRadius = 4.0f,
                    theta = 135.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 4.93f,
                    y1 = 19.07f,
                )
                // A 10 4 135 0 0 19.07 4.93
                arcTo(
                    horizontalEllipseRadius = 10.0f,
                    verticalEllipseRadius = 4.0f,
                    theta = 135.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 19.07f,
                    y1 = 4.93f,
                )
            }
        }.build().also { _beachBall = it }
    }

@Suppress("ObjectPropertyName")
private var _beachBall: ImageVector? = null
