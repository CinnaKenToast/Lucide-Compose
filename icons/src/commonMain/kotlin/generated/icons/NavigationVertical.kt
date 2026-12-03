package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.NavigationVertical: ImageVector
    get() {
        val current = _navigationVertical
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.NavigationVertical",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M5.43 20.9 a1 1 0 0 1 -1.36 -1.28 l7 -17 a1 1 0 0 1 1.85 0 l7 17 a1 1 0 0 1 -1.35 1.28 l-5.28 -2.5 a3 3 0 0 0 -2.58 0z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 5.43 20.9
                moveTo(x = 5.43f, y = 20.9f)
                // a 1 1 0 0 1 -1.36 -1.28
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.36f,
                    dy1 = -1.28f,
                )
                // l 7 -17
                lineToRelative(dx = 7.0f, dy = -17.0f)
                // a 1 1 0 0 1 1.85 0
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.85f,
                    dy1 = 0.0f,
                )
                // l 7 17
                lineToRelative(dx = 7.0f, dy = 17.0f)
                // a 1 1 0 0 1 -1.35 1.28
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.35f,
                    dy1 = 1.28f,
                )
                // l -5.28 -2.5
                lineToRelative(dx = -5.28f, dy = -2.5f)
                // a 3 3 0 0 0 -2.58 0z
                arcToRelative(
                    a = 3.0f,
                    b = 3.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -2.58f,
                    dy1 = 0.0f,
                )
                close()
            }
        }.build().also { _navigationVertical = it }
    }

@Suppress("ObjectPropertyName")
private var _navigationVertical: ImageVector? = null
