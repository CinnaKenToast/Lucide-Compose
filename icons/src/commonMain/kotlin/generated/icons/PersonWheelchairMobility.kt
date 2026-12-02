package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.PersonWheelchairMobility: ImageVector
    get() {
        val current = _personWheelchairMobility
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.PersonWheelchairMobility",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M13.76 17.5 a5 5 0 0 0 -6.88 -6
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 13.76 17.5
                moveTo(x = 13.76f, y = 17.5f)
                // a 5 5 0 0 0 -6.88 -6
                arcToRelative(
                    a = 5.0f,
                    b = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -6.88f,
                    dy1 = -6.0f,
                )
            }
            // M18 19 v-5.78 a1 1 0 0 0 -1.2 -.98 L13 13 m-8.76 1.5 a5 5 0 0 0 6.88 6 M5 8 l2.53 -2.53 a1 1 0 0 1 1.09 -.21 l4.8 2 A.5 .5 0 0 1 13.64 8 l-2.5 3.49
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 18 19
                moveTo(x = 18.0f, y = 19.0f)
                // v -5.78
                verticalLineToRelative(dy = -5.78f)
                // a 1 1 0 0 0 -1.2 -0.98
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.2f,
                    dy1 = -0.98f,
                )
                // L 13 13
                lineTo(x = 13.0f, y = 13.0f)
                // m -8.76 1.5
                moveToRelative(dx = -8.76f, dy = 1.5f)
                // a 5 5 0 0 0 6.88 6
                arcToRelative(
                    a = 5.0f,
                    b = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 6.88f,
                    dy1 = 6.0f,
                )
                // M 5 8
                moveTo(x = 5.0f, y = 8.0f)
                // l 2.53 -2.53
                lineToRelative(dx = 2.53f, dy = -2.53f)
                // a 1 1 0 0 1 1.09 -0.21
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.09f,
                    dy1 = -0.21f,
                )
                // l 4.8 2
                lineToRelative(dx = 4.8f, dy = 2.0f)
                // A 0.5 0.5 0 0 1 13.64 8
                arcTo(
                    horizontalEllipseRadius = 0.5f,
                    verticalEllipseRadius = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 13.64f,
                    y1 = 8.0f,
                )
                // l -2.5 3.49
                lineToRelative(dx = -2.5f, dy = 3.49f)
            }
            // <circle cx="16.0" cy="4.0" radius="1.0" fill="#000" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                fill = SolidColor(Color(0xFF000000)),
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 16 4
                moveTo(x = 16.0f, y = 4.0f)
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
        }.build().also { _personWheelchairMobility = it }
    }

@Suppress("ObjectPropertyName")
private var _personWheelchairMobility: ImageVector? = null
