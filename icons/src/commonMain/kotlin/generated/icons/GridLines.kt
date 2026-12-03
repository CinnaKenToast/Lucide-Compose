package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.GridLines: ImageVector
    get() {
        val current = _gridLines
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.GridLines",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M3 9 h18 M3 15 h18 M9 3 v18 m6 -18 v18
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 3 9
                moveTo(x = 3.0f, y = 9.0f)
                // h 18
                horizontalLineToRelative(dx = 18.0f)
                // M 3 15
                moveTo(x = 3.0f, y = 15.0f)
                // h 18
                horizontalLineToRelative(dx = 18.0f)
                // M 9 3
                moveTo(x = 9.0f, y = 3.0f)
                // v 18
                verticalLineToRelative(dy = 18.0f)
                // m 6 -18
                moveToRelative(dx = 6.0f, dy = -18.0f)
                // v 18
                verticalLineToRelative(dy = 18.0f)
            }
        }.build().also { _gridLines = it }
    }

@Suppress("ObjectPropertyName")
private var _gridLines: ImageVector? = null
