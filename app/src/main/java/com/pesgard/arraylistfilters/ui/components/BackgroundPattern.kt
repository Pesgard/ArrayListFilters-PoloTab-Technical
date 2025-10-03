package com.pesgard.arraylistfilters.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import com.pesgard.arraylistfilters.ui.theme.gradientBrownEnd
import com.pesgard.arraylistfilters.ui.theme.gradientBrownMiddle
import com.pesgard.arraylistfilters.ui.theme.gradientBrownStart

/**
 * BackgroundPattern
 *
 * Elegant wave pattern background inspired by the mockup design.
 * Creates a smooth, organic liquid-cheese style gradient pattern
 * that adds depth and sophistication to the dark theme.
 */
@Composable
fun BackgroundPattern(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height

        // Layer 1: Darkest wave (bottom)
        val path1 = Path().apply {
            moveTo(0f, height * 0.88f)
            cubicTo(
                width * 0.2f, height * 0.82f,
                width * 0.4f, height * 0.86f,
                width * 0.6f, height * 0.85f
            )
            cubicTo(
                width * 0.8f, height * 0.84f,
                width * 0.9f, height * 0.87f,
                width, height * 0.85f
            )
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }
        drawPath(
            path = path1,
            color = Color(0xFF0c0907),
            alpha = 0.15f,
            style = Fill
        )

        // Layer 2: Second wave
        val path2 = Path().apply {
            moveTo(0f, height * 0.72f)
            cubicTo(
                width * 0.25f, height * 0.68f,
                width * 0.45f, height * 0.73f,
                width * 0.65f, height * 0.71f
            )
            cubicTo(
                width * 0.85f, height * 0.69f,
                width * 0.95f, height * 0.73f,
                width, height * 0.72f
            )
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }
        drawPath(
            path = path2,
            color = Color(0xFF18120e),
            alpha = 0.15f,
            style = Fill
        )

        // Layer 3: Middle wave
        val path3 = Path().apply {
            moveTo(0f, height * 0.58f)
            cubicTo(
                width * 0.2f, height * 0.54f,
                width * 0.4f, height * 0.60f,
                width * 0.6f, height * 0.57f
            )
            cubicTo(
                width * 0.8f, height * 0.54f,
                width * 0.9f, height * 0.59f,
                width, height * 0.58f
            )
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }
        drawPath(
            path = path3,
            color = Color(0xFF231a16),
            alpha = 0.15f,
            style = Fill
        )

        // Layer 4: Upper middle wave
        val path4 = Path().apply {
            moveTo(0f, height * 0.43f)
            cubicTo(
                width * 0.25f, height * 0.40f,
                width * 0.45f, height * 0.45f,
                width * 0.65f, height * 0.42f
            )
            cubicTo(
                width * 0.85f, height * 0.39f,
                width * 0.95f, height * 0.44f,
                width, height * 0.43f
            )
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }
        drawPath(
            path = path4,
            color = Color(0xFF2f231d),
            alpha = 0.15f,
            style = Fill
        )

        // Layer 5: Upper wave with gradient
        val path5 = Path().apply {
            moveTo(0f, height * 0.32f)
            cubicTo(
                width * 0.2f, height * 0.28f,
                width * 0.4f, height * 0.34f,
                width * 0.6f, height * 0.31f
            )
            cubicTo(
                width * 0.8f, height * 0.28f,
                width * 0.9f, height * 0.33f,
                width, height * 0.32f
            )
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }
        drawPath(
            path = path5,
            brush = Brush.verticalGradient(
                colors = listOf(
                    gradientBrownStart.copy(alpha = 0.15f),
                    gradientBrownMiddle.copy(alpha = 0.15f)
                ),
                startY = height * 0.32f,
                endY = height
            ),
            style = Fill
        )

        // Layer 6: Top wave - most visible
        val path6 = Path().apply {
            moveTo(0f, height * 0.17f)
            cubicTo(
                width * 0.25f, height * 0.14f,
                width * 0.45f, height * 0.19f,
                width * 0.65f, height * 0.16f
            )
            cubicTo(
                width * 0.85f, height * 0.13f,
                width * 0.95f, height * 0.18f,
                width, height * 0.17f
            )
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }
        drawPath(
            path = path6,
            brush = Brush.verticalGradient(
                colors = listOf(
                    gradientBrownStart.copy(alpha = 0.2f),
                    gradientBrownEnd.copy(alpha = 0.1f)
                ),
                startY = height * 0.17f,
                endY = height
            ),
            style = Fill
        )

        // Add subtle dots pattern on top
        val dotRadius = 30f
        val spacing = 100f
        val dotColor = Color(0xFF3B2C24)
        
        for (x in 0..width.toInt() step spacing.toInt()) {
            for (y in 0..height.toInt() step spacing.toInt()) {
                if ((x / spacing.toInt() + y / spacing.toInt()) % 2 == 0) {
                    drawCircle(
                        color = dotColor,
                        radius = dotRadius,
                        center = Offset(x.toFloat(), y.toFloat()),
                        alpha = 0.08f
                    )
                }
            }
        }
    }
}

