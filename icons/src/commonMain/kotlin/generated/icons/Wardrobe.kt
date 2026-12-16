package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Wardrobe: ImageVector
    get() {
        val current = _wardrobe
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Wardrobe",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12 2 v14 m4 -7 h.01 M20 16 H4 m16 6 V4 a2 2 0 0 0 -2 -2 H6 a2 2 0 0 0 -2 2 v18 m0 -2 h16 M8 9z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 2
                moveTo(x = 12.0f, y = 2.0f)
                // v 14
                verticalLineToRelative(dy = 14.0f)
                // m 4 -7
                moveToRelative(dx = 4.0f, dy = -7.0f)
                // h 0.01
                horizontalLineToRelative(dx = 0.01f)
                // M 20 16
                moveTo(x = 20.0f, y = 16.0f)
                // H 4
                horizontalLineTo(x = 4.0f)
                // m 16 6
                moveToRelative(dx = 16.0f, dy = 6.0f)
                // V 4
                verticalLineTo(y = 4.0f)
                // a 2 2 0 0 0 -2 -2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -2.0f,
                    dy1 = -2.0f,
                )
                // H 6
                horizontalLineTo(x = 6.0f)
                // a 2 2 0 0 0 -2 2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -2.0f,
                    dy1 = 2.0f,
                )
                // v 18
                verticalLineToRelative(dy = 18.0f)
                // m 0 -2
                moveToRelative(dx = 0.0f, dy = -2.0f)
                // h 16
                horizontalLineToRelative(dx = 16.0f)
                // M 8 9z
                moveTo(x = 8.0f, y = 9.0f)
                close()
            }
        }.build().also { _wardrobe = it }
    }

@Suppress("ObjectPropertyName")
private var _wardrobe: ImageVector? = null
