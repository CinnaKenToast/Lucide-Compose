package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Volcano: ImageVector
    get() {
        val current = _volcano
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Volcano",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12 5 V2 m7 1 a3 3 0 0 0 -2.83 2 M2 22 a32 32 0 0 0 4.55 -7 25 25 0 0 0 1.8 -5.32 .86 .86 0 0 1 1.26 -.56 l.88 .47 a3 3 0 0 0 3.03 0 l.87 -.47 a.86 .86 0 0 1 1.26 .56 25 25 0 0 0 2.3 6.32 A34 34 0 0 0 22 22 M5 3 a3 3 0 0 1 2.83 2
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 5
                moveTo(x = 12.0f, y = 5.0f)
                // V 2
                verticalLineTo(y = 2.0f)
                // m 7 1
                moveToRelative(dx = 7.0f, dy = 1.0f)
                // a 3 3 0 0 0 -2.83 2
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -2.83f,
                    dy1 = 2.0f,
                )
                // M 2 22
                moveTo(x = 2.0f, y = 22.0f)
                // a 32 32 0 0 0 4.55 -7
                arcToRelative(
                    a = 32.0f,
                    b = 32.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 4.55f,
                    dy1 = -7.0f,
                )
                // a 25 25 0 0 0 1.8 -5.32
                arcToRelative(
                    a = 25.0f,
                    b = 25.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.8f,
                    dy1 = -5.32f,
                )
                // a 0.86 0.86 0 0 1 1.26 -0.56
                arcToRelative(
                    a = 0.86f,
                    b = 0.86f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.26f,
                    dy1 = -0.56f,
                )
                // l 0.88 0.47
                lineToRelative(dx = 0.88f, dy = 0.47f)
                // a 3 3 0 0 0 3.03 0
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 3.03f,
                    dy1 = 0.0f,
                )
                // l 0.87 -0.47
                lineToRelative(dx = 0.87f, dy = -0.47f)
                // a 0.86 0.86 0 0 1 1.26 0.56
                arcToRelative(
                    a = 0.86f,
                    b = 0.86f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.26f,
                    dy1 = 0.56f,
                )
                // a 25 25 0 0 0 2.3 6.32
                arcToRelative(
                    a = 25.0f,
                    b = 25.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 2.3f,
                    dy1 = 6.32f,
                )
                // A 34 34 0 0 0 22 22
                arcTo(
                    horizontalEllipseRadius = 34.0f,
                    verticalEllipseRadius = 34.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 22.0f,
                    y1 = 22.0f,
                )
                // M 5 3
                moveTo(x = 5.0f, y = 3.0f)
                // a 3 3 0 0 1 2.83 2
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 2.83f,
                    dy1 = 2.0f,
                )
            }
            // M6.55 15 H9 a2 2 0 0 1 2 2 v1 a2 2 0 0 0 4 0 v-1 a1 1 0 0 1 1 -1 h1.94
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 6.55 15
                moveTo(x = 6.55f, y = 15.0f)
                // H 9
                horizontalLineTo(x = 9.0f)
                // a 2 2 0 0 1 2 2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 2.0f,
                    dy1 = 2.0f,
                )
                // v 1
                verticalLineToRelative(dy = 1.0f)
                // a 2 2 0 0 0 4 0
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 4.0f,
                    dy1 = 0.0f,
                )
                // v -1
                verticalLineToRelative(dy = -1.0f)
                // a 1 1 0 0 1 1 -1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.0f,
                    dy1 = -1.0f,
                )
                // h 1.94
                horizontalLineToRelative(dx = 1.94f)
            }
        }.build().also { _volcano = it }
    }

@Suppress("ObjectPropertyName")
private var _volcano: ImageVector? = null
