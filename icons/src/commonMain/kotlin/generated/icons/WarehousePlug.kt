package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.WarehousePlug: ImageVector
    get() {
        val current = _warehousePlug
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.WarehousePlug",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M13.36 9 H7 a1 1 0 0 0 -1 1 v11 m10 -6 v-3 m2 8 v2 m2 -7 v-3 m0 8 a2 2 0 0 0 2 -2 v-2 a1 1 0 0 0 -1 -1 h-6 a1 1 0 0 0 -1 1 v2 a2 2 0 0 0 2 2z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 13.36 9
                moveTo(x = 13.36f, y = 9.0f)
                // H 7
                horizontalLineTo(x = 7.0f)
                // a 1 1 0 0 0 -1 1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.0f,
                    dy1 = 1.0f,
                )
                // v 11
                verticalLineToRelative(dy = 11.0f)
                // m 10 -6
                moveToRelative(dx = 10.0f, dy = -6.0f)
                // v -3
                verticalLineToRelative(dy = -3.0f)
                // m 2 8
                moveToRelative(dx = 2.0f, dy = 8.0f)
                // v 2
                verticalLineToRelative(dy = 2.0f)
                // m 2 -7
                moveToRelative(dx = 2.0f, dy = -7.0f)
                // v -3
                verticalLineToRelative(dy = -3.0f)
                // m 0 8
                moveToRelative(dx = 0.0f, dy = 8.0f)
                // a 2 2 0 0 0 2 -2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 2.0f,
                    dy1 = -2.0f,
                )
                // v -2
                verticalLineToRelative(dy = -2.0f)
                // a 1 1 0 0 0 -1 -1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.0f,
                    dy1 = -1.0f,
                )
                // h -6
                horizontalLineToRelative(dx = -6.0f)
                // a 1 1 0 0 0 -1 1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.0f,
                    dy1 = 1.0f,
                )
                // v 2
                verticalLineToRelative(dy = 2.0f)
                // a 2 2 0 0 0 2 2z
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 2.0f,
                    dy1 = 2.0f,
                )
                close()
            }
            // M22 8.54 V8 a2 2 0 0 0 -1.13 -1.8 l-7.95 -3.98 a2 2 0 0 0 -1.84 0 L3.13 6.2 A2 2 0 0 0 2 8 v11 a2 2 0 0 0 2 2 h6.8 M6 13 h5 m-5 4 h4
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 22 8.54
                moveTo(x = 22.0f, y = 8.54f)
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
                // h 6.8
                horizontalLineToRelative(dx = 6.8f)
                // M 6 13
                moveTo(x = 6.0f, y = 13.0f)
                // h 5
                horizontalLineToRelative(dx = 5.0f)
                // m -5 4
                moveToRelative(dx = -5.0f, dy = 4.0f)
                // h 4
                horizontalLineToRelative(dx = 4.0f)
            }
        }.build().also { _warehousePlug = it }
    }

@Suppress("ObjectPropertyName")
private var _warehousePlug: ImageVector? = null
