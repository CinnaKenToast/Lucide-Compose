package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.MousePointer2Off: ImageVector
    get() {
        val current = _mousePointer2Off
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.MousePointer2Off",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12.1 6.25 4.38 3.07 a1 1 0 0 0 -1.3 1.31 l3.17 7.71 M22 2 2 22 m5.9 -5.9 2.17 5.28 a1 1 0 0 0 1.87 -.04 l2.03 -5.58 a3 3 0 0 1 1.8 -1.8 l5.71 -2.08 a1 1 0 0 0 -.1 -1.8 L16.1 7.9
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12.1 6.25
                moveTo(x = 12.1f, y = 6.25f)
                // L 4.38 3.07
                lineTo(x = 4.38f, y = 3.07f)
                // a 1 1 0 0 0 -1.3 1.31
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.3f,
                    dy1 = 1.31f,
                )
                // l 3.17 7.71
                lineToRelative(dx = 3.17f, dy = 7.71f)
                // M 22 2
                moveTo(x = 22.0f, y = 2.0f)
                // L 2 22
                lineTo(x = 2.0f, y = 22.0f)
                // m 5.9 -5.9
                moveToRelative(dx = 5.9f, dy = -5.9f)
                // l 2.17 5.28
                lineToRelative(dx = 2.17f, dy = 5.28f)
                // a 1 1 0 0 0 1.87 -0.04
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.87f,
                    dy1 = -0.04f,
                )
                // l 2.03 -5.58
                lineToRelative(dx = 2.03f, dy = -5.58f)
                // a 3 3 0 0 1 1.8 -1.8
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.8f,
                    dy1 = -1.8f,
                )
                // l 5.71 -2.08
                lineToRelative(dx = 5.71f, dy = -2.08f)
                // a 1 1 0 0 0 -0.1 -1.8
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -0.1f,
                    dy1 = -1.8f,
                )
                // L 16.1 7.9
                lineTo(x = 16.1f, y = 7.9f)
            }
        }.build().also { _mousePointer2Off = it }
    }

@Suppress("ObjectPropertyName")
private var _mousePointer2Off: ImageVector? = null
