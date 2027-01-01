package com.example.phoneusagetracker

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// The simple line icons used all over Folio. They are drawn in code, so no extra library is needed.
enum class IconKind {
    HOME, FOLDER, BOOK, CHART, GRID, GEAR, PLUS, BOLT, PHONE, PAUSE,
    TROPHY, CERT, BACK, CHECK, ARROW_UP_RIGHT
}

@Composable
fun FolioIcon(
    kind: IconKind,
    modifier: Modifier = Modifier,
    color: Color = Ink,
    size: Dp = 24.dp,
    strokeWidth: Dp = 2.dp
) {
    Canvas(modifier = modifier.size(size)) {
        // The icons are drawn on a 24 by 24 grid and scaled to fit
        val s = this.size.width / 24f
        val stroke = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        val thick = Stroke(width = strokeWidth.toPx() * 1.5f, cap = StrokeCap.Round, join = StrokeJoin.Round)

        when (kind) {
            IconKind.HOME -> {
                poly(s, color, stroke, false, 3f, 11f, 12f, 3.5f, 21f, 11f)
                poly(s, color, stroke, false, 5.5f, 9.5f, 5.5f, 20f, 18.5f, 20f, 18.5f, 9.5f)
                poly(s, color, stroke, false, 10f, 20f, 10f, 14f, 14f, 14f, 14f, 20f)
            }
            IconKind.FOLDER -> {
                poly(s, color, stroke, true, 3f, 6f, 9.5f, 6f, 11.5f, 8.5f, 21f, 8.5f, 21f, 19f, 3f, 19f)
            }
            IconKind.BOOK -> {
                box(s, color, stroke, 5f, 3f, 14f, 18f, 2f)
                line(s, color, stroke, 9f, 3f, 9f, 21f)
                line(s, color, stroke, 12f, 8f, 16f, 8f)
                line(s, color, stroke, 12f, 12f, 16f, 12f)
            }
            IconKind.CHART -> {
                line(s, color, thick, 6f, 20f, 6f, 13f)
                line(s, color, thick, 12f, 20f, 12f, 5f)
                line(s, color, thick, 18f, 20f, 18f, 10f)
            }
            IconKind.GRID -> {
                box(s, color, stroke, 4f, 4f, 7f, 7f, 2f)
                box(s, color, stroke, 13f, 4f, 7f, 7f, 2f)
                box(s, color, stroke, 4f, 13f, 7f, 7f, 2f)
                box(s, color, stroke, 13f, 13f, 7f, 7f, 2f)
            }
            IconKind.GEAR -> {
                drawCircle(
                    color = color,
                    radius = 3.5f * s,
                    center = Offset(12f * s, 12f * s),
                    style = stroke
                )
                drawCircle(
                    color = color,
                    radius = 7.5f * s,
                    center = Offset(12f * s, 12f * s),
                    style = stroke
                )
                for (k in 0 until 6) {
                    val a = (k * PI / 3).toFloat()
                    line(
                        s, color, stroke,
                        12f + 7.5f * cos(a), 12f + 7.5f * sin(a),
                        12f + 10f * cos(a), 12f + 10f * sin(a)
                    )
                }
            }
            IconKind.PLUS -> {
                line(s, color, stroke, 12f, 5f, 12f, 19f)
                line(s, color, stroke, 5f, 12f, 19f, 12f)
            }
            IconKind.BOLT -> {
                poly(s, color, stroke, true, 13f, 2f, 5f, 13.5f, 11f, 13.5f, 10f, 22f, 19f, 10f, 13f, 10f)
            }
            IconKind.PHONE -> {
                box(s, color, stroke, 7f, 2f, 10f, 20f, 2.5f)
                line(s, color, stroke, 10.5f, 18.5f, 13.5f, 18.5f)
            }
            IconKind.PAUSE -> {
                line(s, color, thick, 9f, 6f, 9f, 18f)
                line(s, color, thick, 15f, 6f, 15f, 18f)
            }
            IconKind.TROPHY -> {
                poly(s, color, stroke, true, 7f, 4f, 17f, 4f, 17f, 9.5f, 14.5f, 13f, 9.5f, 13f, 7f, 9.5f)
                line(s, color, stroke, 12f, 13f, 12f, 18f)
                line(s, color, stroke, 8.5f, 20f, 15.5f, 20f)
                poly(s, color, stroke, false, 7f, 6f, 4f, 6f, 4f, 8f, 7f, 9f)
                poly(s, color, stroke, false, 17f, 6f, 20f, 6f, 20f, 8f, 17f, 9f)
            }
            IconKind.CERT -> {
                box(s, color, stroke, 3f, 4f, 18f, 12f, 2f)
                line(s, color, stroke, 7f, 8f, 17f, 8f)
                line(s, color, stroke, 7f, 11.5f, 12f, 11.5f)
                poly(s, color, stroke, false, 15f, 16f, 15f, 21f, 17f, 19.5f, 19f, 21f, 19f, 16f)
            }
            IconKind.BACK -> {
                poly(s, color, stroke, false, 15f, 5f, 8f, 12f, 15f, 19f)
            }
            IconKind.CHECK -> {
                poly(s, color, stroke, false, 5f, 12.5f, 10f, 17.5f, 19f, 7f)
            }
            IconKind.ARROW_UP_RIGHT -> {
                line(s, color, stroke, 7f, 17f, 17f, 7f)
                poly(s, color, stroke, false, 9f, 7f, 17f, 7f, 17f, 15f)
            }
        }
    }
}

// A line made of connected points (x, y, x, y, ...) on the 24 by 24 grid
private fun DrawScope.poly(
    s: Float, color: Color, stroke: Stroke, close: Boolean, vararg pts: Float
) {
    val path = Path()
    var i = 0
    while (i + 1 < pts.size) {
        val x = pts[i] * s
        val y = pts[i + 1] * s
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        i += 2
    }
    if (close) path.close()
    drawPath(path, color, style = stroke)
}

private fun DrawScope.line(
    s: Float, color: Color, stroke: Stroke, x1: Float, y1: Float, x2: Float, y2: Float
) {
    drawLine(
        color = color,
        start = Offset(x1 * s, y1 * s),
        end = Offset(x2 * s, y2 * s),
        strokeWidth = stroke.width,
        cap = StrokeCap.Round
    )
}

private fun DrawScope.box(
    s: Float, color: Color, stroke: Stroke,
    x: Float, y: Float, w: Float, h: Float, r: Float
) {
    drawRoundRect(
        color = color,
        topLeft = Offset(x * s, y * s),
        size = Size(w * s, h * s),
        cornerRadius = CornerRadius(r * s),
        style = stroke
    )
}

// A big soft circle with an icon in it, used on empty screens
@Composable
fun IconBubble(icon: IconKind, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(72.dp)
            .clip(CircleShape)
            .background(GlassFill)
            .border(1.5.dp, GlassBorder, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        FolioIcon(kind = icon, color = TextSoft, size = 32.dp, strokeWidth = 1.8.dp)
    }
}