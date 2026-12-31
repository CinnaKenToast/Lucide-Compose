package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.WarehouseArrowDown: ImageVector
    get() {
        val current = _warehouseArrowDown
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.WarehouseArrowDown",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m16 18 3 3 3 -3 m-3 -3 v6
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 16 18
                moveTo(x = 16.0f, y = 18.0f)
                // l 3 3
                lineToRelative(dx = 3.0f, dy = 3.0f)
                // l 3 -3
                lineToRelative(dx = 3.0f, dy = -3.0f)
                // m -3 -3
                moveToRelative(dx = -3.0f, dy = -3.0f)
                // v 6
                verticalLineToRelative(dy = 6.0f)
            }
            // M22 12.34 V8 a2 2 0 0 0 -1.13 -1.8 l-7.95 -3.98 a2 2 0 0 0 -1.84 0 L3.13 6.2 A2 2 0 0 0 2 8 v11 a2 2 0 0 0 2 2 h9.36 M6 13 h9.54 M6 17 h6.13
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 22 12.34
                moveTo(x = 22.0f, y = 12.34f)
                // V 8
                verticalLineTo(y = 8.0f)
                // a 2 2 0 0 0 -1.13 -1.8
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.13f,
                    dy1 = -1.8f,
                )
                // l -7.95 -3.98
                lineToRelative(dx = -7.95f, dy = -3.98f)
                // a 2 2 0 0 0 -1.84 0
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.84f,
                    dy1 = 0.0f,
                )
                // L 3.13 6.2
                lineTo(x = 3.13f, y = 6.2f)
                // A 2 2 0 0 0 2 8
                arcTo(
                    horizontalEllipseRadius = 2.0f,
                    verticalEllipseRadius = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 2.0f,
                    y1 = 8.0f,
                )
                // v 11
                verticalLineToRelative(dy = 11.0f)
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
                // h 9.36
                horizontalLineToRelative(dx = 9.36f)
                // M 6 13
                moveTo(x = 6.0f, y = 13.0f)
                // h 9.54
                horizontalLineToRelative(dx = 9.54f)
                // M 6 17
                moveTo(x = 6.0f, y = 17.0f)
                // h 6.13
                horizontalLineToRelative(dx = 6.13f)
            }
            // M6 21 V10 a1 1 0 0 1 1 -1 h10 a1 1 0 0 1 1 1 v1.13
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 6 21
                moveTo(x = 6.0f, y = 21.0f)
                // V 10
                verticalLineTo(y = 10.0f)
                // a 1 1 0 0 1 1 -1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.0f,
                    dy1 = -1.0f,
                )
                // h 10
                horizontalLineToRelative(dx = 10.0f)
                // a 1 1 0 0 1 1 1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 1.0f,
                    dy1 = 1.0f,
                )
                // v 1.13
                verticalLineToRelative(dy = 1.13f)
            }
        }.build().also { _warehouseArrowDown = it }
    }

@Suppress("ObjectPropertyName")
private var _warehouseArrowDown: ImageVector? = null
