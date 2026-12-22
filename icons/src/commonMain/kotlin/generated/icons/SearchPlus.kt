package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.SearchPlus: ImageVector
    get() {
        val current = _searchPlus
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.SearchPlus",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M15 6 h6 m-3 -3 v6 m.77 3.93 a8 8 0 1 1 -6.52 -9.83 M21 21 l-4.34 -4.34
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 15 6
                moveTo(x = 15.0f, y = 6.0f)
                // h 6
                horizontalLineToRelative(dx = 6.0f)
                // m -3 -3
                moveToRelative(dx = -3.0f, dy = -3.0f)
                // v 6
                verticalLineToRelative(dy = 6.0f)
                // m 0.77 3.93
                moveToRelative(dx = 0.77f, dy = 3.93f)
                // a 8 8 0 1 1 -6.52 -9.83
                arcToRelative(
                    a = 8.0f,
                    b = 8.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -6.52f,
                    dy1 = -9.83f,
                )
                // M 21 21
                moveTo(x = 21.0f, y = 21.0f)
                // l -4.34 -4.34
                lineToRelative(dx = -4.34f, dy = -4.34f)
            }
        }.build().also { _searchPlus = it }
    }

@Suppress("ObjectPropertyName")
private var _searchPlus: ImageVector? = null
