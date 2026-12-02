package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.PersonSwimming: ImageVector
    get() {
        val current = _personSwimming
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.PersonSwimming",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m11 10 -4 5 m-5 0 q2.5 2 5 0 t5 0 5 0 5 0 M2 20 q2.5 2 5 0 t5 0 5 0 5 0
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 11 10
                moveTo(x = 11.0f, y = 10.0f)
                // l -4 5
                lineToRelative(dx = -4.0f, dy = 5.0f)
                // m -5 0
                moveToRelative(dx = -5.0f, dy = 0.0f)
                // q 2.5 2 5 0
                quadToRelative(
                    dx1 = 2.5f,
                    dy1 = 2.0f,
                    dx2 = 5.0f,
                    dy2 = 0.0f,
                )
                // t 5 0
                reflectiveQuadToRelative(
                    dx1 = 5.0f,
                    dy1 = 0.0f,
                )
                // t 5 0
                reflectiveQuadToRelative(
                    dx1 = 5.0f,
                    dy1 = 0.0f,
                )
                // t 5 0
                reflectiveQuadToRelative(
                    dx1 = 5.0f,
                    dy1 = 0.0f,
                )
                // M 2 20
                moveTo(x = 2.0f, y = 20.0f)
                // q 2.5 2 5 0
                quadToRelative(
                    dx1 = 2.5f,
                    dy1 = 2.0f,
                    dx2 = 5.0f,
                    dy2 = 0.0f,
                )
                // t 5 0
                reflectiveQuadToRelative(
                    dx1 = 5.0f,
                    dy1 = 0.0f,
                )
                // t 5 0
                reflectiveQuadToRelative(
                    dx1 = 5.0f,
                    dy1 = 0.0f,
                )
                // t 5 0
                reflectiveQuadToRelative(
                    dx1 = 5.0f,
                    dy1 = 0.0f,
                )
            }
            // M6 4 s.17 4.7 5 6 a13 13 0 0 1 2.75 1 c2.57 1.5 3.25 4 3.25 4
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 6 4
                moveTo(x = 6.0f, y = 4.0f)
                // s 0.17 4.7 5 6
                reflectiveCurveToRelative(
                    dx1 = 0.17f,
                    dy1 = 4.7f,
                    dx2 = 5.0f,
                    dy2 = 6.0f,
                )
                // a 13 13 0 0 1 2.75 1
                arcToRelative(
                    a = 13.0f,
                    b = 13.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 2.75f,
                    dy1 = 1.0f,
                )
                // c 2.57 1.5 3.25 4 3.25 4
                curveToRelative(
                    dx1 = 2.57f,
                    dy1 = 1.5f,
                    dx2 = 3.25f,
                    dy2 = 4.0f,
                    dx3 = 3.25f,
                    dy3 = 4.0f,
                )
            }
            // <circle cx="14.914" cy="6.414" radius="1.0" fill="#000" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                fill = SolidColor(Color(0xFF000000)),
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 14.914 6.414
                moveTo(x = 14.914f, y = 6.414f)
                // m -1 0
                moveToRelative(dx = -1.0f, dy = 0.0f)
                // a 1 1 0 1 1 2 0
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 2.0f,
                    dy1 = 0.0f,
                )
                // a 1 1 0 1 1 -2 0z
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -2.0f,
                    dy1 = 0.0f,
                )
                close()
            }
        }.build().also { _personSwimming = it }
    }

@Suppress("ObjectPropertyName")
private var _personSwimming: ImageVector? = null
