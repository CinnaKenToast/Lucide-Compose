package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.PersonWalkingCane: ImageVector
    get() {
        val current = _personWalkingCane
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.PersonWalkingCane",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m12 21 -1.8 -5.07 A2 2 0 0 0 9.51 15 l-1.56 -1.16 a1 1 0 0 1 -.4 -.89 L8 8
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 21
                moveTo(x = 12.0f, y = 21.0f)
                // l -1.8 -5.07
                lineToRelative(dx = -1.8f, dy = -5.07f)
                // A 2 2 0 0 0 9.51 15
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 9.51f,
                    y1 = 15.0f,
                )
                // l -1.56 -1.16
                lineToRelative(dx = -1.56f, dy = -1.16f)
                // a 1 1 0 0 1 -0.4 -0.89
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -0.4f,
                    dy1 = -0.89f,
                )
                // L 8 8
                lineTo(x = 8.0f, y = 8.0f)
            }
            // m21 21 -6 -9 h-1.4 a2 2 0 0 1 -1.69 -.94 L10.6 8.94 A2 2 0 0 0 8.89 8 H7.4 a2 2 0 0 0 -.75 .14 L5.21 8.72 a2 2 0 0 0 -1.05 .96 L3 12 m0 9 2.04 -1.64 a2 2 0 0 0 .7 -1.13 L6.1 16.5
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 21 21
                moveTo(x = 21.0f, y = 21.0f)
                // l -6 -9
                lineToRelative(dx = -6.0f, dy = -9.0f)
                // h -1.4
                horizontalLineToRelative(dx = -1.4f)
                // a 2 2 0 0 1 -1.69 -0.94
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.69f,
                    dy1 = -0.94f,
                )
                // L 10.6 8.94
                lineTo(x = 10.6f, y = 8.94f)
                // A 2 2 0 0 0 8.89 8
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 8.89f,
                    y1 = 8.0f,
                )
                // H 7.4
                horizontalLineTo(x = 7.4f)
                // a 2 2 0 0 0 -0.75 0.14
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -0.75f,
                    dy1 = 0.14f,
                )
                // L 5.21 8.72
                lineTo(x = 5.21f, y = 8.72f)
                // a 2 2 0 0 0 -1.05 0.96
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.05f,
                    dy1 = 0.96f,
                )
                // L 3 12
                lineTo(x = 3.0f, y = 12.0f)
                // m 0 9
                moveToRelative(dx = 0.0f, dy = 9.0f)
                // l 2.04 -1.64
                lineToRelative(dx = 2.04f, dy = -1.64f)
                // a 2 2 0 0 0 0.7 -1.13
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.7f,
                    dy1 = -1.13f,
                )
                // L 6.1 16.5
                lineTo(x = 6.1f, y = 16.5f)
            }
            // <circle cx="9.0" cy="4.0" radius="1.0" fill="#000" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                fill = SolidColor(Color(0xFF000000)),
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 9 4
                moveTo(x = 9.0f, y = 4.0f)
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
        }.build().also { _personWalkingCane = it }
    }

@Suppress("ObjectPropertyName")
private var _personWalkingCane: ImageVector? = null
