package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.ArrowsOutVerticalInHorizontal: ImageVector
    get() {
        val current = _arrowsOutVerticalInHorizontal
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.ArrowsOutVerticalInHorizontal",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M2 12 h6 m14 0 h-6 m-4 -4 V2 m0 14 v6 m7 -13 -3 3 3 3 M5 15 l3 -3 -3 -3 m4 -4 3 -3 3 3 m0 14 -3 3 -3 -3
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 2 12
                moveTo(x = 2.0f, y = 12.0f)
                // h 6
                horizontalLineToRelative(dx = 6.0f)
                // m 14 0
                moveToRelative(dx = 14.0f, dy = 0.0f)
                // h -6
                horizontalLineToRelative(dx = -6.0f)
                // m -4 -4
                moveToRelative(dx = -4.0f, dy = -4.0f)
                // V 2
                verticalLineTo(y = 2.0f)
                // m 0 14
                moveToRelative(dx = 0.0f, dy = 14.0f)
                // v 6
                verticalLineToRelative(dy = 6.0f)
                // m 7 -13
                moveToRelative(dx = 7.0f, dy = -13.0f)
                // l -3 3
                lineToRelative(dx = -3.0f, dy = 3.0f)
                // l 3 3
                lineToRelative(dx = 3.0f, dy = 3.0f)
                // M 5 15
                moveTo(x = 5.0f, y = 15.0f)
                // l 3 -3
                lineToRelative(dx = 3.0f, dy = -3.0f)
                // l -3 -3
                lineToRelative(dx = -3.0f, dy = -3.0f)
                // m 4 -4
                moveToRelative(dx = 4.0f, dy = -4.0f)
                // l 3 -3
                lineToRelative(dx = 3.0f, dy = -3.0f)
                // l 3 3
                lineToRelative(dx = 3.0f, dy = 3.0f)
                // m 0 14
                moveToRelative(dx = 0.0f, dy = 14.0f)
                // l -3 3
                lineToRelative(dx = -3.0f, dy = 3.0f)
                // l -3 -3
                lineToRelative(dx = -3.0f, dy = -3.0f)
            }
        }.build().also { _arrowsOutVerticalInHorizontal = it }
    }

@Suppress("ObjectPropertyName")
private var _arrowsOutVerticalInHorizontal: ImageVector? = null
