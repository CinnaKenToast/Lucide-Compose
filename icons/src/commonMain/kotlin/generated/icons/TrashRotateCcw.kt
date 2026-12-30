package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.TrashRotateCcw: ImageVector
    get() {
        val current = _trashRotateCcw
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.TrashRotateCcw",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M11 12 v4 h4
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 11 12
                moveTo(x = 11.0f, y = 12.0f)
                // v 4
                verticalLineToRelative(dy = 4.0f)
                // h 4
                horizontalLineToRelative(dx = 4.0f)
            }
            // M12 20 a5 5 0 0 0 9 -3 4.5 4.5 0 0 0 -4.5 -4.5 4.8 4.8 0 0 0 -3.41 1.41 L11 16 m8 -10 v3 M3 6 h18 M5 6 v14 a2 2 0 0 0 2 2 h1.5 M8 6 V4 a2 2 0 0 1 2 -2 h4 a2 2 0 0 1 2 2 v2
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 20
                moveTo(x = 12.0f, y = 20.0f)
                // a 5 5 0 0 0 9 -3
                arcToRelative(
                    a = 5.0f,
                    b = 5.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 9.0f,
                    dy1 = -3.0f,
                )
                // a 4.5 4.5 0 0 0 -4.5 -4.5
                arcToRelative(
                    a = 4.5f,
                    b = 4.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -4.5f,
                    dy1 = -4.5f,
                )
                // a 4.8 4.8 0 0 0 -3.41 1.41
                arcToRelative(
                    a = 4.8f,
                    b = 4.8f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -3.41f,
                    dy1 = 1.41f,
                )
                // L 11 16
                lineTo(x = 11.0f, y = 16.0f)
                // m 8 -10
                moveToRelative(dx = 8.0f, dy = -10.0f)
                // v 3
                verticalLineToRelative(dy = 3.0f)
                // M 3 6
                moveTo(x = 3.0f, y = 6.0f)
                // h 18
                horizontalLineToRelative(dx = 18.0f)
                // M 5 6
                moveTo(x = 5.0f, y = 6.0f)
                // v 14
                verticalLineToRelative(dy = 14.0f)
                // a 2 2 0 0 0 2 2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 2.0f,
                    dy1 = 2.0f,
                )
                // h 1.5
                horizontalLineToRelative(dx = 1.5f)
                // M 8 6
                moveTo(x = 8.0f, y = 6.0f)
                // V 4
                verticalLineTo(y = 4.0f)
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
                // h 4
                horizontalLineToRelative(dx = 4.0f)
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
                // v 2
                verticalLineToRelative(dy = 2.0f)
            }
        }.build().also { _trashRotateCcw = it }
    }

@Suppress("ObjectPropertyName")
private var _trashRotateCcw: ImageVector? = null
