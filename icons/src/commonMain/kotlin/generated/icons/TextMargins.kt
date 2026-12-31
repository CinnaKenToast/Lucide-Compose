package com.shipsco.lucide_compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Lucide.TextMargins: ImageVector
    get() {
        val current = _textMargins
        if (current != null) return current

        return ImageVector.Builder(
            name = "com.shipsco.lucide_compose.Lucide.TextMargins",
            defaultWidth = 24.0.dp,
            defaultHeight = 24.0.dp,
            viewportWidth = 24.0f,
            viewportHeight = 24.0f,
        ).apply {
            // M3 3 v18 M21 3 v18 M7 8 h8 m-8 4 h10 M7 16 h6
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                strokeLineWidth = 2.0f,
            ) {
                // M 3 3
                moveTo(x = 3.0f, y = 3.0f)
                // v 18
                verticalLineToRelative(dy = 18.0f)
                // M 21 3
                moveTo(x = 21.0f, y = 3.0f)
                // v 18
                verticalLineToRelative(dy = 18.0f)
                // M 7 8
                moveTo(x = 7.0f, y = 8.0f)
                // h 8
                horizontalLineToRelative(dx = 8.0f)
                // m -8 4
                moveToRelative(dx = -8.0f, dy = 4.0f)
                // h 10
                horizontalLineToRelative(dx = 10.0f)
                // M 7 16
                moveTo(x = 7.0f, y = 16.0f)
                // h 6
                horizontalLineToRelative(dx = 6.0f)
            }
        }.build().also { _textMargins = it }
    }

@Suppress("ObjectPropertyName")
private var _textMargins: ImageVector? = null
