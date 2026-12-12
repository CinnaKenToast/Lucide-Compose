package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.HouseCrackGround: ImageVector
    get() {
        val current = _houseCrackGround
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.HouseCrackGround",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m12 16 -2.77 1.76 a.5 .5 0 0 0 -.06 .8 l1.62 1.46 a.5 .5 0 0 1 -.05 .78 L9 22 m3.96 -5.68 1.22 -4.53 a1 1 0 0 0 -.71 -1.23 l-1.94 -.52 a1 1 0 0 0 -1.23 .7 l-1.15 4.31 m7.93 2.29 a2 2 0 0 1 -1.15 -.03
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 16
                moveTo(x = 12.0f, y = 16.0f)
                // l -2.77 1.76
                lineToRelative(dx = -2.77f, dy = 1.76f)
                // a 0.5 0.5 0 0 0 -0.06 0.8
                arcToRelative(
                    a = 0.5f,
                    b = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -0.06f,
                    dy1 = 0.8f,
                )
                // l 1.62 1.46
                lineToRelative(dx = 1.62f, dy = 1.46f)
                // a 0.5 0.5 0 0 1 -0.05 0.78
                arcToRelative(
                    a = 0.5f,
                    b = 0.5f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -0.05f,
                    dy1 = 0.78f,
                )
                // L 9 22
                lineTo(x = 9.0f, y = 22.0f)
                // m 3.96 -5.68
                moveToRelative(dx = 3.96f, dy = -5.68f)
                // l 1.22 -4.53
                lineToRelative(dx = 1.22f, dy = -4.53f)
                // a 1 1 0 0 0 -0.71 -1.23
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -0.71f,
                    dy1 = -1.23f,
                )
                // l -1.94 -0.52
                lineToRelative(dx = -1.94f, dy = -0.52f)
                // a 1 1 0 0 0 -1.23 0.7
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -1.23f,
                    dy1 = 0.7f,
                )
                // l -1.15 4.31
                lineToRelative(dx = -1.15f, dy = 4.31f)
                // m 7.93 2.29
                moveToRelative(dx = 7.93f, dy = 2.29f)
                // a 2 2 0 0 1 -1.15 -0.03
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = -1.15f,
                    dy1 = -0.03f,
                )
            }
            // m18.21 17.03 1.85 -6.91 a1.6 1.6 0 0 0 -.23 -1.33 l-4.17 -6.11 a1.6 1.6 0 0 0 -2 -.54 l-6.67 3.2 a1.6 1.6 0 0 0 -.87 1.04 L3.82 15
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 18.21 17.03
                moveTo(x = 18.21f, y = 17.03f)
                // l 1.85 -6.91
                lineToRelative(dx = 1.85f, dy = -6.91f)
                // a 1.6 1.6 0 0 0 -0.23 -1.33
                arcToRelative(
                    a = 1.6f,
                    b = 1.6f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -0.23f,
                    dy1 = -1.33f,
                )
                // l -4.17 -6.11
                lineToRelative(dx = -4.17f, dy = -6.11f)
                // a 1.6 1.6 0 0 0 -2 -0.54
                arcToRelative(
                    a = 1.6f,
                    b = 1.6f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -2.0f,
                    dy1 = -0.54f,
                )
                // l -6.67 3.2
                lineToRelative(dx = -6.67f, dy = 3.2f)
                // a 1.6 1.6 0 0 0 -0.87 1.04
                arcToRelative(
                    a = 1.6f,
                    b = 1.6f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = -0.87f,
                    dy1 = 1.04f,
                )
                // L 3.82 15
                lineTo(x = 3.82f, y = 15.0f)
            }
            // M2 15 h6.84 a1 1 0 0 1 .31 .05 l6.78 2.26 a2 2 0 0 0 1.15 .03 L22 16
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 2 15
                moveTo(x = 2.0f, y = 15.0f)
                // h 6.84
                horizontalLineToRelative(dx = 6.84f)
                // a 1 1 0 0 1 0.31 0.05
                arcToRelative(
                    a = 1.0f,
                    b = 1.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 0.31f,
                    dy1 = 0.05f,
                )
                // l 6.78 2.26
                lineToRelative(dx = 6.78f, dy = 2.26f)
                // a 2 2 0 0 0 1.15 0.03
                arcToRelative(
                    a = 2.0f,
                    b = 2.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = false,
                    dx1 = 1.15f,
                    dy1 = 0.03f,
                )
                // L 22 16
                lineTo(x = 22.0f, y = 16.0f)
            }
        }.build().also { _houseCrackGround = it }
    }

@Suppress("ObjectPropertyName")
private var _houseCrackGround: ImageVector? = null
