package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.MaterialRollOff: ImageVector
    get() {
        val current = _materialRollOff
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.MaterialRollOff",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M16.07 16.07 A6 6 0 0 0 16 17 v2 a1 1 0 0 1 -1 1 H3 a1 1 0 0 1 -1 -1 v-2 c0 -2.8 1.8 -5 4 -5 a2 4 0 0 1 -1.2 -7.2 M17.66 12 H20 a2 4 0 0 1 -2 -4 2 4 0 0 1 2 -4 2 4 0 0 1 2 4 2 4 0 0 1 -2 4 3.4 3.4 0 0 0 -1.8 .53 M2 2 l20 20 M20 4 H9.66 M6 12 h6
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 16.07 16.07
                moveTo(x = 16.07f, y = 16.07f)
                // A 6 6 0 0 0 16 17
                arcTo(
                    horizontalEllipseRadius = 6.0f,
                    verticalEllipseRadius = 6.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 16.0f,
                    y1 = 17.0f,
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
                // c 0 -2.8 1.8 -5 4 -5
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = -2.8f,
                    dx2 = 1.8f,
                    dy2 = -5.0f,
                    dx3 = 4.0f,
                    dy3 = -5.0f,
                )
                // a 2 4 0 0 1 -1.2 -7.2
                arcToRelative(
                    a = 2.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.2f,
                    dy1 = -7.2f,
                )
                // M 17.66 12
                moveTo(x = 17.66f, y = 12.0f)
                // H 20
                horizontalLineTo(x = 20.0f)
                // a 2 4 0 0 1 -2 -4
                arcToRelative(
                    a = 2.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -2.0f,
                    dy1 = -4.0f,
                )
                // a 2 4 0 0 1 2 -4
                arcToRelative(
                    a = 2.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 2.0f,
                    dy1 = -4.0f,
                )
                // a 2 4 0 0 1 2 4
                arcToRelative(
                    a = 2.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 2.0f,
                    dy1 = 4.0f,
                )
                // a 2 4 0 0 1 -2 4
                arcToRelative(
                    a = 2.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -2.0f,
                    dy1 = 4.0f,
                )
                // a 3.4 3.4 0 0 0 -1.8 0.53
                arcToRelative(
                    a = 3.4f,
                    b = 3.4f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.8f,
                    dy1 = 0.53f,
                )
                // M 2 2
                moveTo(x = 2.0f, y = 2.0f)
                // l 20 20
                lineToRelative(dx = 20.0f, dy = 20.0f)
                // M 20 4
                moveTo(x = 20.0f, y = 4.0f)
                // H 9.66
                horizontalLineTo(x = 9.66f)
                // M 6 12
                moveTo(x = 6.0f, y = 12.0f)
                // h 6
                horizontalLineToRelative(dx = 6.0f)
            }
        }.build().also { _materialRollOff = it }
    }

@Suppress("ObjectPropertyName")
private var _materialRollOff: ImageVector? = null
