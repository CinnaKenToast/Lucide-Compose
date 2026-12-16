package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.CircleDollarSignOff: ImageVector
    get() {
        val current = _circleDollarSignOff
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.CircleDollarSignOff",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12 18 v-2 m0 -9.66 V6 m3.41 9.41 A2 2 0 0 1 14 16 H8 m8 -8 h-2.34
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 18
                moveTo(x = 12.0f, y = 18.0f)
                // v -2
                verticalLineToRelative(dy = -2.0f)
                // m 0 -9.66
                moveToRelative(dx = 0.0f, dy = -9.66f)
                // V 6
                verticalLineTo(y = 6.0f)
                // m 3.41 9.41
                moveToRelative(dx = 3.41f, dy = 9.41f)
                // A 2 2 0 0 1 14 16
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 14.0f,
                    y1 = 16.0f,
                )
                // H 8
                horizontalLineTo(x = 8.0f)
                // m 8 -8
                moveToRelative(dx = 8.0f, dy = -8.0f)
                // h -2.34
                horizontalLineToRelative(dx = -2.34f)
            }
            // M19.07 19.07 A1 1 0 0 1 4.93 4.93 M2 2 l20 20 M8.36 2.69 A10 10 0 0 1 21.3 15.64
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 19.07 19.07
                moveTo(x = 19.07f, y = 19.07f)
                // A 1 1 0 0 1 4.93 4.93
                arcTo(
                    horizontalEllipseRadius = 1.0f,
                    verticalEllipseRadius = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 4.93f,
                    y1 = 4.93f,
                )
                // M 2 2
                moveTo(x = 2.0f, y = 2.0f)
                // l 20 20
                lineToRelative(dx = 20.0f, dy = 20.0f)
                // M 8.36 2.69
                moveTo(x = 8.36f, y = 2.69f)
                // A 10 10 0 0 1 21.3 15.64
                arcTo(
                    horizontalEllipseRadius = 10.0f,
                    verticalEllipseRadius = 10.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    x1 = 21.3f,
                    y1 = 15.64f,
                )
            }
            // M8.59 8.59 A2 2 0 0 0 10 12 h2
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 8.59 8.59
                moveTo(x = 8.59f, y = 8.59f)
                // A 2 2 0 0 0 10 12
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 10.0f,
                    y1 = 12.0f,
                )
                // h 2
                horizontalLineToRelative(dx = 2.0f)
            }
        }.build().also { _circleDollarSignOff = it }
    }

@Suppress("ObjectPropertyName")
private var _circleDollarSignOff: ImageVector? = null
