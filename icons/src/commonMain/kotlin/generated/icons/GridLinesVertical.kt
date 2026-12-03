package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.GridLinesVertical: ImageVector
    get() {
        val current = _gridLinesVertical
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.GridLinesVertical",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M9 3 v18 m6 -18 v18
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 9 3
                moveTo(x = 9.0f, y = 3.0f)
                // v 18
                verticalLineToRelative(dy = 18.0f)
                // m 6 -18
                moveToRelative(dx = 6.0f, dy = -18.0f)
                // v 18
                verticalLineToRelative(dy = 18.0f)
            }
        }.build().also { _gridLinesVertical = it }
    }

@Suppress("ObjectPropertyName")
private var _gridLinesVertical: ImageVector? = null
