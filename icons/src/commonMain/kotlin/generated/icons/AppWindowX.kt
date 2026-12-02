package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.AppWindowX: ImageVector
    get() {
        val current = _appWindowX
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.AppWindowX",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12.5 20 H4 a2 2 0 0 1 -2 -2 V6 a2 2 0 0 1 2 -2 h16 a2 2 0 0 1 2 2 v4.5 M14 4 v4 m2.5 6.5 5 5 M18 4 v4 M2 8 h20 m-.5 6.5 -5 5
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12.5 20
                moveTo(x = 12.5f, y = 20.0f)
                // H 4
                horizontalLineTo(x = 4.0f)
                // a 2 2 0 0 1 -2 -2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -2.0f,
                    dy1 = -2.0f,
                )
                // V 6
                verticalLineTo(y = 6.0f)
                // a 2 2 0 0 1 2 -2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 2.0f,
                    dy1 = -2.0f,
                )
                // h 16
                horizontalLineToRelative(dx = 16.0f)
                // a 2 2 0 0 1 2 2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 2.0f,
                    dy1 = 2.0f,
                )
                // v 4.5
                verticalLineToRelative(dy = 4.5f)
                // M 14 4
                moveTo(x = 14.0f, y = 4.0f)
                // v 4
                verticalLineToRelative(dy = 4.0f)
                // m 2.5 6.5
                moveToRelative(dx = 2.5f, dy = 6.5f)
                // l 5 5
                lineToRelative(dx = 5.0f, dy = 5.0f)
                // M 18 4
                moveTo(x = 18.0f, y = 4.0f)
                // v 4
                verticalLineToRelative(dy = 4.0f)
                // M 2 8
                moveTo(x = 2.0f, y = 8.0f)
                // h 20
                horizontalLineToRelative(dx = 20.0f)
                // m -0.5 6.5
                moveToRelative(dx = -0.5f, dy = 6.5f)
                // l -5 5
                lineToRelative(dx = -5.0f, dy = 5.0f)
            }
        }.build().also { _appWindowX = it }
    }

@Suppress("ObjectPropertyName")
private var _appWindowX: ImageVector? = null
