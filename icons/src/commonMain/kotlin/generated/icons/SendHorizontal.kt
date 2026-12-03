package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.SendHorizontal: ImageVector
    get() {
        val current = _sendHorizontal
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.SendHorizontal",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M22 12 H6 M3.1 5.43 a1 1 0 0 1 1.28 -1.35 l17 7 a1 1 0 0 1 0 1.84 l-17 7 a1 1 0 0 1 -1.28 -1.35 l2.5 -5.28 a3 3 0 0 0 0 -2.58z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 22 12
                moveTo(x = 22.0f, y = 12.0f)
                // H 6
                horizontalLineTo(x = 6.0f)
                // M 3.1 5.43
                moveTo(x = 3.1f, y = 5.43f)
                // a 1 1 0 0 1 1.28 -1.35
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.28f,
                    dy1 = -1.35f,
                )
                // l 17 7
                lineToRelative(dx = 17.0f, dy = 7.0f)
                // a 1 1 0 0 1 0 1.84
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.0f,
                    dy1 = 1.84f,
                )
                // l -17 7
                lineToRelative(dx = -17.0f, dy = 7.0f)
                // a 1 1 0 0 1 -1.28 -1.35
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.28f,
                    dy1 = -1.35f,
                )
                // l 2.5 -5.28
                lineToRelative(dx = 2.5f, dy = -5.28f)
                // a 3 3 0 0 0 0 -2.58z
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.0f,
                    dy1 = -2.58f,
                )
                close()
            }
        }.build().also { _sendHorizontal = it }
    }

@Suppress("ObjectPropertyName")
private var _sendHorizontal: ImageVector? = null
