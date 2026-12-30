package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.UsersRoundPlus: ImageVector
    get() {
        val current = _usersRoundPlus
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.UsersRoundPlus",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M12.8 4.6 A4 4 0 1 1 16 11 a6 6 0 0 1 3.34 1.01 M19 16 v6 M2 21 a6 6 0 0 1 10.51 -3.96 M22 19 h-6
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 12.8 4.6
                moveTo(x = 12.8f, y = 4.6f)
                // A 4 4 0 1 1 16 11
                arcTo(
                    horizontalEllipseRadius = 4.0f,
                    verticalEllipseRadius = 4.0f,
                    theta = 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    x1 = 16.0f,
                    y1 = 11.0f,
                )
                // a 6 6 0 0 1 3.34 1.01
                arcToRelative(
                    a = 6.0f,
                    b = 6.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 3.34f,
                    dy1 = 1.01f,
                )
                // M 19 16
                moveTo(x = 19.0f, y = 16.0f)
                // v 6
                verticalLineToRelative(dy = 6.0f)
                // M 2 21
                moveTo(x = 2.0f, y = 21.0f)
                // a 6 6 0 0 1 10.51 -3.96
                arcToRelative(
                    a = 6.0f,
                    b = 6.0f,
                    theta = 0.0f,
                    isMoreThanHalf = false,
                    isPositiveArc = true,
                    dx1 = 10.51f,
                    dy1 = -3.96f,
                )
                // M 22 19
                moveTo(x = 22.0f, y = 19.0f)
                // h -6
                horizontalLineToRelative(dx = -6.0f)
            }
            // <circle cx="8.0" cy="11.0" radius="4.0" fill="none" stroke="#FF000000" stroke-width="2" stroke-line-join="round" stroke-line-cap="round" />
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 8 11
                moveTo(x = 8.0f, y = 11.0f)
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
        }.build().also { _usersRoundPlus = it }
    }

@Suppress("ObjectPropertyName")
private var _usersRoundPlus: ImageVector? = null
