package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.Football: ImageVector
    get() {
        val current = _football
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.Football",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // m12 7.06 -4.7 3.41 -2.9 -.94 M15.64 21.3 l1.05 -2.84 L14.9 16 l1.8 -5.53 L12 7.06 V4 m4.7 14.47 3.03 -.12 m-3.03 -7.88 2.9 -.94 .83 -2.92 M19.6 9.53 l2.38 1.88 M3.57 6.6 4.4 9.53 2.02 11.4
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 7.06
                moveTo(x = 12.0f, y = 7.06f)
                // l -4.7 3.41
                lineToRelative(dx = -4.7f, dy = 3.41f)
                // l -2.9 -0.94
                lineToRelative(dx = -2.9f, dy = -0.94f)
                // M 15.64 21.3
                moveTo(x = 15.64f, y = 21.3f)
                // l 1.05 -2.84
                lineToRelative(dx = 1.05f, dy = -2.84f)
                // L 14.9 16
                lineTo(x = 14.9f, y = 16.0f)
                // l 1.8 -5.53
                lineToRelative(dx = 1.8f, dy = -5.53f)
                // L 12 7.06
                lineTo(x = 12.0f, y = 7.06f)
                // V 4
                verticalLineTo(y = 4.0f)
                // m 4.7 14.47
                moveToRelative(dx = 4.7f, dy = 14.47f)
                // l 3.03 -0.12
                lineToRelative(dx = 3.03f, dy = -0.12f)
                // m -3.03 -7.88
                moveToRelative(dx = -3.03f, dy = -7.88f)
                // l 2.9 -0.94
                lineToRelative(dx = 2.9f, dy = -0.94f)
                // l 0.83 -2.92
                lineToRelative(dx = 0.83f, dy = -2.92f)
                // M 19.6 9.53
                moveTo(x = 19.6f, y = 9.53f)
                // l 2.38 1.88
                lineToRelative(dx = 2.38f, dy = 1.88f)
                // M 3.57 6.6
                moveTo(x = 3.57f, y = 6.6f)
                // L 4.4 9.53
                lineTo(x = 4.4f, y = 9.53f)
                // L 2.02 11.4
                lineTo(x = 2.02f, y = 11.4f)
            }
            // M7.3 10.47 9.1 16 h5.8 m-6.55 5.31 L7.3 18.47 l-3.03 -.12 M9.1 16 l-1.8 2.47 M9.49 2.32 12 4 l2.52 -1.68
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 7.3 10.47
                moveTo(x = 7.3f, y = 10.47f)
                // L 9.1 16
                lineTo(x = 9.1f, y = 16.0f)
                // h 5.8
                horizontalLineToRelative(dx = 5.8f)
                // m -6.55 5.31
                moveToRelative(dx = -6.55f, dy = 5.31f)
                // L 7.3 18.47
                lineTo(x = 7.3f, y = 18.47f)
                // l -3.03 -0.12
                lineToRelative(dx = -3.03f, dy = -0.12f)
                // M 9.1 16
                moveTo(x = 9.1f, y = 16.0f)
                // l -1.8 2.47
                lineToRelative(dx = -1.8f, dy = 2.47f)
                // M 9.49 2.32
                moveTo(x = 9.49f, y = 2.32f)
                // L 12 4
                lineTo(x = 12.0f, y = 4.0f)
                // l 2.52 -1.68
                lineToRelative(dx = 2.52f, dy = -1.68f)
            }
            // <circle cx="12.0" cy="12.0" radius="10.0" fill="none" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12 12
                moveTo(x = 12.0f, y = 12.0f)
                // m -10 0
                moveToRelative(dx = -10.0f, dy = 0.0f)
                // a 10 10 0 1 1 20 0
                arcToRelative(
                    a = 10.0f,
                    b = 10.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 20.0f,
                    dy1 = 0.0f,
                )
                // a 10 10 0 1 1 -20 0z
                arcToRelative(
                    a = 10.0f,
                    b = 10.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -20.0f,
                    dy1 = 0.0f,
                )
                close()
            }
        }.build().also { _football = it }
    }

@Suppress("ObjectPropertyName")
private var _football: ImageVector? = null
