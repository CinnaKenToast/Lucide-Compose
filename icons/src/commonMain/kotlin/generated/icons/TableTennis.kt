package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.TableTennis: ImageVector
    get() {
        val current = _tableTennis
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.TableTennis",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M20.93 15.27 A9 9 0 0 0 6.63 4.64 L4.79 6.5 a6 6 0 0 0 0 8.48 l.26 .27 a.5 .5 0 0 1 0 .7 l-2.41 2.42 a1 1 0 1 0 3 3 l2.42 -2.42 a.5 .5 0 0 1 .7 0 l.27 .27 a6 6 0 0 0 6.03 1.49 M3.8 7.78 14 18
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 20.93 15.27
                moveTo(x = 20.93f, y = 15.27f)
                // A 9 9 0 0 0 6.63 4.64
                arcTo(
                    horizontalEllipseRadius = 9.0f,
                    verticalEllipseRadius = 9.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    x1 = 6.63f,
                    y1 = 4.64f,
                )
                // L 4.79 6.5
                lineTo(x = 4.79f, y = 6.5f)
                // a 6 6 0 0 0 0 8.48
                arcToRelative(
                    a = 6.0f,
                    b = 6.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 0.0f,
                    dy1 = 8.48f,
                )
                // l 0.26 0.27
                lineToRelative(dx = 0.26f, dy = 0.27f)
                // a 0.5 0.5 0 0 1 0 0.7
                arcToRelative(
                    a = 0.5f,
                    b = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.0f,
                    dy1 = 0.7f,
                )
                // l -2.41 2.42
                lineToRelative(dx = -2.41f, dy = 2.42f)
                // a 1 1 0 1 0 3 3
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = false,
                    dx1 = 3.0f,
                    dy1 = 3.0f,
                )
                // l 2.42 -2.42
                lineToRelative(dx = 2.42f, dy = -2.42f)
                // a 0.5 0.5 0 0 1 0.7 0
                arcToRelative(
                    a = 0.5f,
                    b = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.7f,
                    dy1 = 0.0f,
                )
                // l 0.27 0.27
                lineToRelative(dx = 0.27f, dy = 0.27f)
                // a 6 6 0 0 0 6.03 1.49
                arcToRelative(
                    a = 6.0f,
                    b = 6.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 6.03f,
                    dy1 = 1.49f,
                )
                // M 3.8 7.78
                moveTo(x = 3.8f, y = 7.78f)
                // L 14 18
                lineTo(x = 14.0f, y = 18.0f)
            }
            // <circle cx="18.0" cy="18.0" radius="4.0" fill="none" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 18 18
                moveTo(x = 18.0f, y = 18.0f)
                // m -4 0
                moveToRelative(dx = -4.0f, dy = 0.0f)
                // a 4 4 0 1 1 8 0
                arcToRelative(
                    a = 4.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 8.0f,
                    dy1 = 0.0f,
                )
                // a 4 4 0 1 1 -8 0z
                arcToRelative(
                    a = 4.0f,
                    b = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -8.0f,
                    dy1 = 0.0f,
                )
                close()
            }
        }.build().also { _tableTennis = it }
    }

@Suppress("ObjectPropertyName")
private var _tableTennis: ImageVector? = null
