package com.cryptorecovery.demo.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cryptorecovery.demo.ui.theme.CardSurface
import com.cryptorecovery.demo.ui.theme.NeonViolet
import com.cryptorecovery.demo.ui.theme.NeonVioletBright
import java.util.Locale

fun formatUsd(value: Double, hide: Boolean = false): String {
    if (hide) return "$••••••"
    return String.format(Locale.US, "$%,.2f", value)
}

@Composable
fun GlowCard(
    modifier: Modifier = Modifier,
    glow: Boolean = false,
    cornerRadius: Dp = 22.dp,
    padding: Dp = 16.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val bg = if (glow) {
        Brush.linearGradient(listOf(Color(0xFF211042), Color(0xFF0C0816), Color(0xFF130A26)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFF130D21), CardSurface))
    }
    val borderColor = if (glow) NeonViolet.copy(alpha = 0.52f) else NeonViolet.copy(alpha = 0.28f)

    Box(
        modifier = modifier
            .clip(shape)
            .background(bg)
            .border(1.dp, borderColor, shape)
            .padding(padding),
        content = content
    )
}

@Composable
fun PrimaryNeonButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(shape)
            .background(
                Brush.horizontalGradient(listOf(Color(0xFF6520EE), NeonVioletBright, NeonViolet))
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun NeonAreaChart(
    points: List<Float>,
    modifier: Modifier = Modifier,
    showNodes: Boolean = false
) {
    Canvas(modifier = modifier) {
        if (points.size < 2) return@Canvas
        val minVal = points.minOrNull() ?: 0f
        val maxVal = points.maxOrNull() ?: 1f
        val span = (maxVal - minVal).takeIf { it > 0f } ?: 1f

        val coords = points.mapIndexed { i, v ->
            val x = (i.toFloat() / (points.size - 1)) * (size.width - 8f) + 4f
            val y = size.height - 8f - ((v - minVal) / span) * (size.height - 16f)
            Offset(x, y)
        }

        val linePath = Path().apply {
            coords.forEachIndexed { i, p -> if (i == 0) moveTo(p.x, p.y) else lineTo(p.x, p.y) }
        }
        val fillPath = Path().apply {
            addPath(linePath)
            lineTo(coords.last().x, size.height)
            lineTo(coords.first().x, size.height)
            close()
        }

        drawPath(
            path = fillPath,
            brush = Brush.verticalGradient(
                listOf(NeonViolet.copy(alpha = 0.58f), Color.Transparent)
            )
        )
        drawPath(
            path = linePath,
            color = NeonVioletBright,
            style = Stroke(width = 5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
        if (showNodes) {
            coords.forEach { pt ->
                drawCircle(color = NeonVioletBright, radius = 6f, center = pt)
            }
        }
        val last = coords.last()
        drawCircle(color = NeonViolet.copy(alpha = 0.4f), radius = 14f, center = last)
        drawCircle(color = Color(0xFFF3EAFF), radius = 6f, center = last)
    }
}
