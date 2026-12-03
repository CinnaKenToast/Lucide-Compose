package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.SearchSparkles: ImageVector
    get() {
        val current = _searchSparkles
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.SearchSparkles",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M14 3 h2 m-1 -1 v2 m3.42 10 A8 8 0 1 1 10 3.06 M19 6 v4 m2 11 -4.34 -4.34 M21 8 h-4
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 14 3
                moveTo(x = 14.0f, y = 3.0f)
                // h 2
                horizontalLineToRelative(dx = 2.0f)
                // m -1 -1
                moveToRelative(dx = -1.0f, dy = -1.0f)
                // v 2
                verticalLineToRelative(dy = 2.0f)
                // m 3.42 10
                moveToRelative(dx = 3.42f, dy = 10.0f)
                // A 8 8 0 1 1 10 3.06
                arcTo(
                    horizontalEllipseRadius = 8.0f,
                    verticalEllipseRadius = 8.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    x1 = 10.0f,
                    y1 = 3.06f,
                )
                // M 19 6
                moveTo(x = 19.0f, y = 6.0f)
                // v 4
                verticalLineToRelative(dy = 4.0f)
                // m 2 11
                moveToRelative(dx = 2.0f, dy = 11.0f)
                // l -4.34 -4.34
                lineToRelative(dx = -4.34f, dy = -4.34f)
                // M 21 8
                moveTo(x = 21.0f, y = 8.0f)
                // h -4
                horizontalLineToRelative(dx = -4.0f)
            }
        }.build().also { _searchSparkles = it }
    }

@Suppress("ObjectPropertyName")
private var _searchSparkles: ImageVector? = null
