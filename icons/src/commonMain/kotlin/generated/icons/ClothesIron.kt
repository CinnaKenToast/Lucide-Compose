package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.ClothesIron: ImageVector
    get() {
        val current = _clothesIron
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.ClothesIron",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M10 10z M10 14z M14 16 a2 2 0 0 1 -2 2 H4 a2 2 0 0 1 -2 -2 v-5 c0 -6 5 -9 6 -9 s6 3 6 9z m8 1 V8 a2 2 0 0 0 -4 0 v10 a2 2 0 0 1 -2 2 h-3 M3 18 v3 a1 1 0 0 0 1 1 h8 a1 1 0 0 0 1 -1 v-3 m-7 -8z M6 14z M8 7z
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 10 10z
                moveTo(x = 10.0f, y = 10.0f)
                close()
                // M 10 14z
                moveTo(x = 10.0f, y = 14.0f)
                close()
                // M 14 16
                moveTo(x = 14.0f, y = 16.0f)
                // a 2 2 0 0 1 -2 2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -2.0f,
                    dy1 = 2.0f,
                )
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
                // v -5
                verticalLineToRelative(dy = -5.0f)
                // c 0 -6 5 -9 6 -9
                curveToRelative(
                    dx1 = 0.0f,
                    dy1 = -6.0f,
                    dx2 = 5.0f,
                    dy2 = -9.0f,
                    dx3 = 6.0f,
                    dy3 = -9.0f,
                )
                // s 6 3 6 9z
                reflectiveCurveToRelative(
                    dx1 = 6.0f,
                    dy1 = 3.0f,
                    dx2 = 6.0f,
                    dy2 = 9.0f,
                )
                close()
                // m 8 1
                moveToRelative(dx = 8.0f, dy = 1.0f)
                // V 8
                verticalLineTo(y = 8.0f)
                // a 2 2 0 0 0 -4 0
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -4.0f,
                    dy1 = 0.0f,
                )
                // v 10
                verticalLineToRelative(dy = 10.0f)
                // a 2 2 0 0 1 -2 2
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -2.0f,
                    dy1 = 2.0f,
                )
                // h -3
                horizontalLineToRelative(dx = -3.0f)
                // M 3 18
                moveTo(x = 3.0f, y = 18.0f)
                // v 3
                verticalLineToRelative(dy = 3.0f)
                // a 1 1 0 0 0 1 1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.0f,
                    dy1 = 1.0f,
                )
                // h 8
                horizontalLineToRelative(dx = 8.0f)
                // a 1 1 0 0 0 1 -1
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.0f,
                    dy1 = -1.0f,
                )
                // v -3
                verticalLineToRelative(dy = -3.0f)
                // m -7 -8z
                moveToRelative(dx = -7.0f, dy = -8.0f)
                close()
                // M 6 14z
                moveTo(x = 6.0f, y = 14.0f)
                close()
                // M 8 7z
                moveTo(x = 8.0f, y = 7.0f)
                close()
            }
        }.build().also { _clothesIron = it }
    }

@Suppress("ObjectPropertyName")
private var _clothesIron: ImageVector? = null
