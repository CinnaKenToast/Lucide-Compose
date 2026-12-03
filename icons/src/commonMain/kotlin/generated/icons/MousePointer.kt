package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.MousePointer: ImageVector
    get() {
        val current = _mousePointer
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.MousePointer",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12.79 14.52 a3 3 0 0 1 1.73 -1.73 l4.98 -1.92 a1 1 0 0 0 -.13 -1.8 l-15 -6 a1 1 0 0 0 -1.3 1.3 l6 15 a1 1 0 0 0 1.86 -.01z m.68 -1.05 L21 21
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12.79 14.52
                moveTo(x = 12.79f, y = 14.52f)
                // a 3 3 0 0 1 1.73 -1.73
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.73f,
                    dy1 = -1.73f,
                )
                // l 4.98 -1.92
                lineToRelative(dx = 4.98f, dy = -1.92f)
                // a 1 1 0 0 0 -0.13 -1.8
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -0.13f,
                    dy1 = -1.8f,
                )
                // l -15 -6
                lineToRelative(dx = -15.0f, dy = -6.0f)
                // a 1 1 0 0 0 -1.3 1.3
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.3f,
                    dy1 = 1.3f,
                )
                // l 6 15
                lineToRelative(dx = 6.0f, dy = 15.0f)
                // a 1 1 0 0 0 1.86 -0.01z
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.86f,
                    dy1 = -0.01f,
                )
                close()
                // m 0.68 -1.05
                moveToRelative(dx = 0.68f, dy = -1.05f)
                // L 21 21
                lineTo(x = 21.0f, y = 21.0f)
            }
        }.build().also { _mousePointer = it }
    }

@Suppress("ObjectPropertyName")
private var _mousePointer: ImageVector? = null
