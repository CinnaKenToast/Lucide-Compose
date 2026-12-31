package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.MaterialRoll: ImageVector
    get() {
        val current = _materialRoll
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.MaterialRoll",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M20 12 c-2.2 0 -4 2.2 -4 5 v2 a1 1 0 0 1 -1 1 H3 a1 1 0 0 1 -1 -1 v-2 c0 -2.8 1.8 -5 4 -5z m0 -8 H6 a2 4 0 0 0 0 8
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 20 12
                moveTo(x = 20.0f, y = 12.0f)
                // c -2.2 0 -4 2.2 -4 5
                curveToRelative(
                    dx1 = -2.2f,
                    dy1 = 0.0f,
                    dx2 = -4.0f,
                    dy2 = 2.2f,
                    dx3 = -4.0f,
                    dy3 = 5.0f,
                )
                // v 2
                verticalLineToRelative(dy = 2.0f)
                // a 1 1 0 0 1 -1 1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.0f,
                    dy1 = 1.0f,
                )
                // H 3
                horizontalLineTo(x = 3.0f)
                // a 1 1 0 0 1 -1 -1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.0f,
                    dy1 = -1.0f,
                )
                // v -2
                verticalLineToRelative(dy = -2.0f)
                // c 0 -2.8 1.8 -5 4 -5z
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = -2.8f,
                    dx2 = 1.8f,
                    dy2 = -5.0f,
                    dx3 = 4.0f,
                    dy3 = -5.0f,
                )
                close()
                // m 0 -8
                moveToRelative(dx = 0.0f, dy = -8.0f)
                // H 6
                horizontalLineTo(x = 6.0f)
                // a 2 4 0 0 0 0 8
                arcToRelative(
                    a = 2.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.0f,
                    dy1 = 8.0f,
                )
            }
            // <ellipse cx="20.0" cy="8.0" rx="2.0" ry="4.0" fill="none" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 20 4
                moveTo(x = 20.0f, y = 4.0f)
                // A 2 4 0 1 0 20 12
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = false,
                    x1 = 20.0f,
                    y1 = 12.0f,
                )
                // A 2 4 0 1 0 20 4z
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = false,
                    x1 = 20.0f,
                    y1 = 4.0f,
                )
                close()
            }
        }.build().also { _materialRoll = it }
    }

@Suppress("ObjectPropertyName")
private var _materialRoll: ImageVector? = null
